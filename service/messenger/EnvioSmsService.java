package com.example.app.service.messenger;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.app.auxs.ErroEnvioAux;
import com.example.app.dao.UtilDAO;
import com.example.app.dto.messenger.EnvioDTO;
import com.example.app.dto.messenger.EnvioSmsDTO;
import com.example.app.dto.messenger.RetornoEnvioMsgDTO;
import com.example.app.dto.messenger.SmsEnvioDTO;
import com.example.app.model.manutencao.Lista;
import com.example.app.model.messenger.EnvioMensagemErro;
import com.example.app.model.messenger.EnvioSms;
import com.example.app.model.messenger.ProcessamentoSms;
import com.example.app.repository.messenger.EnvioMensagemErroRepository;
import com.example.app.repository.messenger.EnvioSmsRepository;
import com.example.app.service.manutencao.ListaService;

import java.util.*;

import com.example.app.service.util.UtilService;

@Service
public class EnvioSmsService {
    @Autowired
    private ListaService listaService;

    @Autowired
    public UtilService utilService;

    @Autowired
    private UtilDAO utilDAO;

    private RestTemplate rest = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private EnvioSmsRepository repository;

    @Autowired
    private EnvioMensagemErroRepository envioMsgErroRepository;

    private String username;
    private String password;
    private String endpoint;

    private String codigoCarteira;
    private String codigoFornecedor;

    private String urlCallbackDlr;
    private String urlCallbackMo;
    private String urlCallbackStatus;


    public HttpHeaders headers(String user, String password) {

        String notEncoded = user + ":" + password;
        String encodedAuth = Base64.getEncoder().encodeToString(notEncoded.getBytes());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", "Basic " + encodedAuth);
        return headers;
    }


    public List<RetornoEnvioMsgDTO> enviarSms(EnvioSmsDTO[] envioSmsDTOArray) {

        RetornoEnvioMsgDTO msgErro = new RetornoEnvioMsgDTO();
        List<RetornoEnvioMsgDTO> retornos = new ArrayList<>();

        //Busca e valida os dados de configuração da mnt_lista
        Lista listParam = listaService.findByLabel("api_config_messageiro_sms");
        if (listParam == null) {
            msgErro.setMessage("Configuração não encontrada.");
            msgErro.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            retornos.add(msgErro);
            return retornos;
        }
        //Seta as configurações para envio de sms
        this.setConfiguracoesEnvio(listParam);

        //Valida configuração de envio de sms
        if(!this.validaParametrosConfig()){
            msgErro.setMessage("Configuração incompleta. Por favor, verifique os parâmetros de envio.");
            msgErro.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.toString());
            retornos.add(msgErro);
            return retornos;
        }

        Gson gson = new Gson();
        ObjectMapper objectMapper = new ObjectMapper();
        try {

            List<EnvioSmsDTO> envioSmsDTOList = Arrays.asList(envioSmsDTOArray);
            SmsEnvioDTO envio = new SmsEnvioDTO();

            envio.setCodigoCarteira(this.codigoCarteira);
            envio.setCodigoFornecedor(this.codigoFornecedor);

            envioSmsDTOList.forEach(value -> {

                ErroEnvioAux erroDadosEnviado = this.validaDadosEnviados(value);

                if(!erroDadosEnviado.getErro()) {

                    EnvioDTO envioDTO = new EnvioDTO();
                    envioDTO.setNumero(value.getNumero());
                    envioDTO.setMensagem(value.getMensagem());
                    envioDTO.setCodigoCampanha(value.getCodigoCampanha());
                    envioDTO.setDataEnvio(value.getDataEnvio());
                    envioDTO.setCampoInformado(value.getCampoInformado());
                    envioDTO.setEntidadeOrigem(value.getEntidadeOrigem());
                    envioDTO.setCodigoTemplate(value.getCodigoTemplate());
                    envioDTO.setDadosVariaveis(value.getDadosVariaveis());
                    envioDTO.setUrlCallbackDlr(this.urlCallbackDlr);
                    envioDTO.setUrlCallbackMo(this.urlCallbackMo);
                    envioDTO.setUrlCallbackStatus(this.urlCallbackStatus);

                    EnvioSms envioSms = new EnvioSms();
                    envioSms.setNumero(value.getNumero());
                    envioSms.setMensagem(value.getMensagem());
                    envioSms.setCodigoCampanha(value.getCodigoCampanha());

                    envioSms.setCampoInformado(value.getCampoInformado());
                    envioSms.setEntidadeOrigem(value.getEntidadeOrigem());

                    //sava no banco a mensagem enviada
                    envioSms = repository.save(envioSms);

                    envio.setEnvios(Arrays.asList(envioDTO));

                    //Envio
                    HttpEntity<String> request = new HttpEntity<>(gson.toJson(envio), headers(this.username, this.password));
                    ResponseEntity<String> response = rest.exchange(this.endpoint, HttpMethod.POST, request, String.class);


                    String jsonString = response.getBody();

                    try {
                        JsonNode jsonNode = objectMapper.readTree(jsonString);

                        if (jsonNode.isArray()) {
                            List<EnvioSms> retornoList = objectMapper.readValue(jsonString, new TypeReference<List<EnvioSms>>() {
                            });

                            envioSms.setMessageid(retornoList.get(0).getMessageid());
                            envioSms.setCodigoStatus(retornoList.get(0).getCodigoStatus());
                            envioSms.setStatus(retornoList.get(0).getStatus());
                        } else {
                            JSONObject jsonResponse = new JSONObject(jsonString);

                            envioSms.setStatus(jsonResponse.getString("descricao"));
                            envioSms.setCodigoStatus(jsonResponse.getString("codigo"));
                        }
                        repository.save(envioSms);

                    } catch (Exception e) {
                        e.printStackTrace();
                        throw new RuntimeException("Erro ao processar a resposta do servidor: " + e.getMessage(), e);
                    }
                    RetornoEnvioMsgDTO retornoOK = new RetornoEnvioMsgDTO();
                    retornoOK.setIdEnvio(envioSms.getId());
                    retornoOK.setMessageID(envioSms.getMessageid());
                    retornoOK.setMessage("Enviado com sucesso para :" + value.getNumero());
                    retornoOK.setStatus(String.valueOf(HttpStatus.OK.value()));
                    retornos.add(retornoOK);

                }else{

                    EnvioMensagemErro envioMensagemErro = new EnvioMensagemErro();
                    envioMensagemErro.setIdtipoEnvio(1);
                    envioMensagemErro.setValorErro(erroDadosEnviado.getValorCampo());
                    envioMensagemErro.setDescricao(erroDadosEnviado.getDescricao());
                    envioMensagemErro.setCampanha(erroDadosEnviado.getCampanha());
                    envioMsgErroRepository.save(envioMensagemErro);

                    RetornoEnvioMsgDTO retornoErro = new RetornoEnvioMsgDTO();
                    retornoErro.setMessage("Erro ao enviar sms: " + erroDadosEnviado.getDescricao());
                    retornoErro.setStatus(String.valueOf(HttpStatus.BAD_REQUEST.value()));
                    retornos.add(retornoErro);
                }
            });


        }catch (Exception e) {
            throw new RuntimeException("Erro ao enviar SMS: " + e.getMessage(), e);
        }
        return retornos;

    }

    private void setConfiguracoesEnvio(Lista listParam){
        //seta os valores a serem utilizados na configuração de envio de sms
        this.codigoCarteira     = getValorFromListParam(listParam, "CODIGO_CARTEIRA");
        this.codigoFornecedor   = getValorFromListParam(listParam, "CODIGO_FORNECEDOR");
        this.endpoint           = getValorFromListParam(listParam, "ENDPOINT");
        this.username           = getValorFromListParam(listParam, "AUTH_USERNAME");
        this.password           = getValorFromListParam(listParam, "AUTH_PASSWORD");
        this.urlCallbackDlr     = getValorFromListParam(listParam, "URL_CALLBACK_DLR");
        this.urlCallbackMo      = getValorFromListParam(listParam, "URL_CALLBACK_MO");
        this.urlCallbackStatus  = getValorFromListParam(listParam, "URL_CALLBACK_STATUS");

    }

    private ErroEnvioAux validaDadosEnviados(EnvioSmsDTO dados){

        ErroEnvioAux erroEnvioAux = new ErroEnvioAux();
        erroEnvioAux.setErro(false);

        if(!utilService.validaNumeroTelefone(dados.getNumero())){
            erroEnvioAux.setErro(true);
            erroEnvioAux.setValorCampo(dados.getNumero());
            erroEnvioAux.setDescricao("Números de telefone inválido");
            erroEnvioAux.setCampanha(dados.getCodigoCampanha());
            return erroEnvioAux;
        }

        if ((dados.getMensagem() == null || dados.getMensagem().isEmpty()) && (dados.getDadosVariaveis() == null || dados.getDadosVariaveis().isEmpty())) {
            erroEnvioAux.setErro(true);
            erroEnvioAux.setValorCampo(dados.getMensagem());
            erroEnvioAux.setDescricao("Mensagem inválida.");
            erroEnvioAux.setCampanha(dados.getCodigoCampanha());
            return erroEnvioAux;
        }

        if (dados.getMensagem().length() > 160) {
            erroEnvioAux.setErro(true);
            erroEnvioAux.setValorCampo(dados.getMensagem());
            erroEnvioAux.setDescricao("Tamanho da mensagem ultrapassa os 160 caracteres permitidos.");
            erroEnvioAux.setCampanha(dados.getCodigoCampanha());
            return erroEnvioAux;
        }

        if (dados.getCampoInformado() == null || dados.getCampoInformado().isEmpty()) {
            erroEnvioAux.setErro(true);
            erroEnvioAux.setValorCampo(dados.getMensagem());
            erroEnvioAux.setDescricao("'Campo Informado' não pode ser vazio.");
            erroEnvioAux.setCampanha(dados.getCodigoCampanha());
            return erroEnvioAux;
        }

        if (dados.getEntidadeOrigem() == null || dados.getEntidadeOrigem().isEmpty()) {
            erroEnvioAux.setErro(true);
            erroEnvioAux.setValorCampo(dados.getMensagem());
            erroEnvioAux.setDescricao("Entidade de origem não informada.");
            erroEnvioAux.setCampanha(dados.getCodigoCampanha());
            return erroEnvioAux;
        }

        if(!this.utilDAO.tabelaExiste(dados.getEntidadeOrigem())){
            erroEnvioAux.setErro(true);
            erroEnvioAux.setValorCampo(dados.getMensagem());
            erroEnvioAux.setDescricao("Tabela informada não existe.");
            erroEnvioAux.setCampanha(dados.getCodigoCampanha());
            return erroEnvioAux;
        }
        return erroEnvioAux;
    }


    private String getValorFromListParam(Lista listParam, String valor) {
        return listParam.getItens().stream().filter(l -> l.getValor().equals(valor)).findFirst().get().getItem();
    }

    private boolean validaParametrosConfig() {
        if (isNullOrEmpty(this.endpoint)) {
            System.out.println("Erro: EndPoint não pode ser nulo ou vazio.");
            return false;
        }
        if (isNullOrEmpty(this.codigoCarteira)) {
            System.out.println("Erro: Código da Carteira não pode ser nulo ou vazio.");
            return false;
        }
        if (isNullOrEmpty(this.codigoFornecedor)) {
            System.out.println("Erro: Código do Fornecedor não pode ser nulo ou vazio.");
            return false;
        }
        if (isNullOrEmpty(this.username)) {
            System.out.println("Erro: Username não pode ser nulo ou vazio.");
            return false;
        }
        if (isNullOrEmpty(this.password)) {
            System.out.println("Erro: Password não pode ser nulo ou vazio.");
            return false;
        }
        return true;
    }
    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

}

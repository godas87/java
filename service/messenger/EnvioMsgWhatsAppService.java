package com.example.app.service.messenger;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.app.auxs.ConfiguracaoEnvioWhatsappAux;
import com.example.app.auxs.MapTemplateXEnvioWhatsappAux;
import com.example.app.dao.UtilDAO;
import com.example.app.dto.messenger.RetornoEnvioMsgDTO;
import com.example.app.dto.messenger.whatsapp.componentes.*;
import com.example.app.dto.messenger.whatsapp.envio.TemplateMsgWhatsAppEnvioDTO;
import com.example.app.dto.messenger.whatsapp.envio.EnvioMsgWhatsAppDTO;
import com.example.app.dto.messenger.whatsapp.envio.MensagemEnvioWhatsAppDTO;
import com.example.app.dto.messenger.whatsapp.retorno.RetornoEnvioWhatsAppDTO;
import com.example.app.model.messenger.*;
import com.example.app.repository.messenger.EnvioMensagemErroRepository;
import com.example.app.repository.messenger.whatsapp.EnvioWhatasappRepository;
import com.example.app.repository.messenger.whatsapp.RetornoEnvioWhatsappRepository;
import com.example.app.resource.exception.DataInvalidException;
import com.example.app.service.auxs.ConfiguracaoEnvioWhatsappAuxService;
import com.example.app.service.util.UtilService;


import java.util.ArrayList;
import java.util.List;

@Service
public class EnvioMsgWhatsAppService {

    @Autowired
    private ConfiguracaoEnvioWhatsappAuxService configuracaoEnvioWhatsappAuxService;
    @Autowired
    private EnvioWhatasappRepository envioWhatasappRepository;
    @Autowired
    private RetornoEnvioWhatsappRepository retornoEnvioWhatsappRepository;
    @Autowired
    private UtilDAO utilDAO;
    @Autowired
    private TemplateMsgWhatsappService templateMsgWhatsappService;
    @Autowired
    private EnvioMensagemErroRepository envioMensagemErroRepository;


    public EnvioWhatsApp findByMessageId(String messageId) {
        return this.envioWhatasappRepository.findByMessageId(messageId).orElse(null);
    }

    public List<RetornoEnvioMsgDTO> enviarMsgWhatsApp(EnvioMsgWhatsAppDTO envioMsgPadraoWhatsAppDTO) {
        try {
            this.validaTemplate(envioMsgPadraoWhatsAppDTO);
            ConfiguracaoEnvioWhatsappAux configAux = this.configuracaoEnvioWhatsappAuxService.getConfiguracaoEnvioMsg(envioMsgPadraoWhatsAppDTO.getIdTemplateInterno());
            List<MapTemplateXEnvioWhatsappAux> templates = this.prepararTemplate(envioMsgPadraoWhatsAppDTO, configAux);

            return this.enviarMensagensWhatsapp(configAux, templates, envioMsgPadraoWhatsAppDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private List<MapTemplateXEnvioWhatsappAux> prepararTemplate(EnvioMsgWhatsAppDTO envioMsgPadraoWhatsAppDTO, ConfiguracaoEnvioWhatsappAux configAux) {
       List<MapTemplateXEnvioWhatsappAux> mapsTemplatesXEnvios = new ArrayList<>();

        for (MensagemEnvioWhatsAppDTO mensagem : envioMsgPadraoWhatsAppDTO.getMensagensEnvio()) {

            MapTemplateXEnvioWhatsappAux mapTemplateXEnvioWhatsappAux = new MapTemplateXEnvioWhatsappAux();
            TemplateMsgWhatsAppEnvioDTO template = this.prepararTemplateEnvio(configAux, mensagem);
            EnvioWhatsApp envio = new EnvioWhatsApp();

            envio.setIdTabelaOrigem(mensagem.getIdTabelaOrigem());
            envio.setTabelaOrigem(mensagem.getTabelaOrigem());

            mapTemplateXEnvioWhatsappAux.setEnvio(envio);
            mapTemplateXEnvioWhatsappAux.setTemplate(template);

            mapsTemplatesXEnvios.add(mapTemplateXEnvioWhatsappAux);

        }
        return mapsTemplatesXEnvios;
    }

    private List<RetornoEnvioMsgDTO> enviarMensagensWhatsapp(ConfiguracaoEnvioWhatsappAux configAux, List<MapTemplateXEnvioWhatsappAux> templates, EnvioMsgWhatsAppDTO envioMsgPadraoWhatsAppDTO) {
        Gson gson = new Gson();
        List<RetornoEnvioMsgDTO> retornos = new ArrayList<>();
        List<RetornoEnvioWhatsapp> retornosEnvio = new ArrayList<>();
        List<EnvioWhatsApp>  envios = new ArrayList<>();
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = this.getHeader(configAux);
        String messageID = null;
        try {
            for (MapTemplateXEnvioWhatsappAux template: templates) {
                List<EnvioMensagemErro> enviosMensagensErro = new ArrayList<>();
                String mensagemErro = "";
                EnvioWhatsApp  envio = this.preparaEnvio(template.getEnvio(), configAux, envioMsgPadraoWhatsAppDTO, template.getTemplate());
                try {
                    enviosMensagensErro = this.validarEnvio(template);
                } catch (Exception e) {
                    System.err.println("Erro durante tentativa de validação de template de envio de mensagem whatasapp " + e.getMessage());
                }
                if (!enviosMensagensErro.isEmpty()) {
                    for (EnvioMensagemErro envioErro: enviosMensagensErro) {
                        mensagemErro += envioErro.getDescricao() + ". ";
                    }
                    this.envioMensagemErroRepository.saveAll(enviosMensagensErro);
                    RetornoEnvioMsgDTO retorno = this.preparaRetornoEnvioDTO(envio, mensagemErro);
                    retornos.add(retorno);
                } else {
                    envio = envioWhatasappRepository.save(envio);
                    RetornoEnvioWhatsAppDTO msgRetorno = null;
                    try {
                        msgRetorno = this.requsitarEnvio(gson, template.getTemplate(), configAux, restTemplate, headers);
                    } catch (Exception e){
                        mensagemErro = "Erro de requsição: " + e.getMessage().substring(0, 80);
                        System.err.println("Erro durante requisição de envio de mensagem whatsapp: " + e.getMessage());
                    }
                    if (msgRetorno != null && msgRetorno.getError() != null && msgRetorno.getError().getMessage() != null) {
                        mensagemErro = msgRetorno.getError().getMessage();
                    } else {
                        messageID = msgRetorno.getMessage().getMessageID();
                    }
                    envio = this.processarEnvio(envio, messageID, template.getTemplate());
                    RetornoEnvioMsgDTO retorno = this.preparaRetornoEnvioDTO(envio, mensagemErro);
                    retornos.add(retorno);
                    RetornoEnvioWhatsapp retornoEnvio = this.prepararRetornoEnvio(envio, retorno);
                    envios.add(envio);
                    retornosEnvio.add(retornoEnvio);
                    envioWhatasappRepository.saveAll(envios);
                    retornoEnvioWhatsappRepository.saveAll(retornosEnvio);
                }
            }
            return retornos;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<ParamEnvioWhatsapp> processParams(List<ParamBodyWAppEnvioDTO> paramnsBody, EnvioWhatsApp envio){
        List<ParamEnvioWhatsapp> params = new ArrayList<>();
        for(ParamBodyWAppEnvioDTO paramBody: paramnsBody) {
            ParamEnvioWhatsapp param = new ParamEnvioWhatsapp();
            param.setType(paramBody.getType());
            param.setText(paramBody.getText());
            param.setEnvioWhatsApp(envio);
            params.add(param);
        }
        return params;
    }

    public List<ParamEnvioWhatsapp> processParamsErro(List<ParamBodyWAppEnvioDTO> paramnsBody, EnvioWhatsApp envio){
        List<ParamEnvioWhatsapp> params = new ArrayList<>();
        for(ParamBodyWAppEnvioDTO paramBody: paramnsBody) {
            ParamEnvioWhatsapp param = new ParamEnvioWhatsapp();
            int maxType = Math.min(paramBody.getType().length(), 20);
            int maxText = Math.min(paramBody.getText().length(), 1000);
            param.setType(paramBody.getType().substring(1, maxType));
            param.setText(paramBody.getText().substring(1, maxText));
            param.setEnvioWhatsApp(envio);
            params.add(param);
        }

        return params;
    }

    public EnvioWhatsApp preparaEnvio(EnvioWhatsApp envio, ConfiguracaoEnvioWhatsappAux configAux, EnvioMsgWhatsAppDTO envioMsgPadraoWhatsAppDTO, TemplateMsgWhatsAppEnvioDTO template) {
        envio.setIdTemplateWhatsApp(envioMsgPadraoWhatsAppDTO.getIdTemplateInterno());
        envio.setNumTelefone(template.getWhatsapp().getTo());
        envio.setCampanha(template.getMetadatas().getCAMPANHA());
        envio.setType(template.getWhatsapp().getType());
        envio.setAppId(configAux.getIdAplicativo());
        envio.setAppId(configAux.getIdAplicativo());

        return envio;
    }

    public EnvioWhatsApp processarEnvio(EnvioWhatsApp envio, String messageID, TemplateMsgWhatsAppEnvioDTO template) {
        List<ParamEnvioWhatsapp> params = this.processParams(template.getWhatsapp().getTemplatePayload().getBody().getParams(), envio);
        envio.setParams(params);
        envio.setMessageId(messageID);
        return envio;
    }

    public RetornoEnvioWhatsapp prepararRetornoEnvio(EnvioWhatsApp  envio, RetornoEnvioMsgDTO retorno){
        RetornoEnvioWhatsapp retornoEnvio = new RetornoEnvioWhatsapp();
        retornoEnvio.setStatus("posted");
        retornoEnvio.setMensagem(retorno.getMessage());
        retornoEnvio.setEnvioWhatsApp(envio);
        return  retornoEnvio;
    }

    public RetornoEnvioMsgDTO preparaRetornoEnvioDTO(EnvioWhatsApp  envio, String messagemErro) {
        RetornoEnvioMsgDTO retorno =  new RetornoEnvioMsgDTO();
        retorno.setIdEnvio(envio.getId());
        retorno.setMessageID(envio.getMessageId());
        if (messagemErro != null && !messagemErro.isEmpty()) {
            retorno.setMessage(messagemErro);
            retorno.setStatus(String.valueOf(HttpStatus.BAD_REQUEST.value()));
        } else {
            retorno.setStatus(String.valueOf(HttpStatus.OK.value()));
            retorno.setMessage("Enviado com sucesso para " + envio.getNumTelefone());
            retorno.setIdEnvio(envio.getId());
        }
        return retorno;
    }

    public HttpHeaders getHeader(ConfiguracaoEnvioWhatsappAux configAux) {
        HttpHeaders headers = new HttpHeaders();
        headers.add(configAux.getApiKeyValue(), configAux.getApiKeyKey());
        headers.add("Content-Type","application/json");
        return  headers;
    }

    public RetornoEnvioWhatsAppDTO requsitarEnvio(Gson gson, TemplateMsgWhatsAppEnvioDTO template, ConfiguracaoEnvioWhatsappAux configAux, RestTemplate restTemplate, HttpHeaders headers) {
        HttpEntity<Object> request = new HttpEntity<>(gson.toJson(template), headers);
        ResponseEntity<RetornoEnvioWhatsAppDTO> response = restTemplate.exchange(configAux.getUrlEnvio(), HttpMethod.POST, request, RetornoEnvioWhatsAppDTO.class);

        return response.getBody();
    }

    public EnvioMensagemErro getEnvioMessageErro(MapTemplateXEnvioWhatsappAux template) {
        EnvioMensagemErro envioErro = new EnvioMensagemErro();
        envioErro.setValorErro(template.getEnvio().getNumTelefone());
        envioErro.setCampanha(template.getEnvio().getCampanha());
        envioErro.setIdtipoEnvio(2);
        return envioErro;
    }

    public List<EnvioMensagemErro> validarEnvio(MapTemplateXEnvioWhatsappAux template){
        List<EnvioMensagemErro> enviosMensagensErro = new ArrayList<>();
        boolean tabelaExiste = this.utilDAO.tabelaExiste(template.getEnvio().getTabelaOrigem());

        TemplateMsgWhatsApp configTemplateWhats = this.templateMsgWhatsappService.findById(template.getEnvio().getIdTemplateWhatsApp());
        Integer qtdeParam = configTemplateWhats.getQtdeParam();
        Integer qtdeMidia = configTemplateWhats.getQtdeMidia();
        Integer qtdeButton = configTemplateWhats.getQtdeButton();

        if (!tabelaExiste) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: tabela origem. Erro: tabela informada não existe");
            enviosMensagensErro.add(envioErro);
        }

        boolean registroExiste = this.utilDAO.registroExiste(template.getEnvio().getTabelaOrigem(), template.getEnvio().getIdTabelaOrigem());
        if (!registroExiste) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: id tabela origem. Erro: registro em tabela não existe");
            enviosMensagensErro.add(envioErro);
        }

        if (template.getEnvio().getIdTabelaOrigem() == null || template.getEnvio().getIdTabelaOrigem() <= 0) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: id_tabela_origem. Erro: Id da tabela origem é inválido");
            enviosMensagensErro.add(envioErro);
        }
        if ((qtdeParam == null && !template.getTemplate().getWhatsapp().getTemplatePayload().getBody().getParams().isEmpty())
                || (qtdeParam != null && template.getTemplate().getWhatsapp().getTemplatePayload().getBody().getParams().size() != qtdeParam)) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: parms. Erro: Total de parâmetros enviados não corresponde a configuração");
            enviosMensagensErro.add(envioErro);
        } else {
            for (ParamBodyWAppEnvioDTO parm: template.getTemplate().getWhatsapp().getTemplatePayload().getBody().getParams()) {
                if (parm.getText() == null || parm.getText().isEmpty() || parm.getType() == null || parm.getType().isEmpty() || parm.getText().length() > 1000) {
                    EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
                    envioErro.setDescricao("Campo: param. Erro: Texto ou tipo do parâmetro inválido");
                    enviosMensagensErro.add(envioErro);
                }
            }
        }
        if ((qtdeMidia == null && template.getTemplate().getWhatsapp().getTemplatePayload().getHeader() != null
                && !template.getTemplate().getWhatsapp().getTemplatePayload().getHeader().getParams().isEmpty())
                || (qtdeMidia != null && template.getTemplate().getWhatsapp().getTemplatePayload().getHeader() != null
                && template.getTemplate().getWhatsapp().getTemplatePayload().getHeader().getParams().size() != qtdeMidia)) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: paramsMidia. Erro: Total de parâmetros do tipo mídia enviados não corresponde a configuração");
            enviosMensagensErro.add(envioErro);

        } else if (template.getTemplate().getWhatsapp().getTemplatePayload().getHeader() != null) {
            for (ParamHeaderWhatsappEnvioDTO param: template.getTemplate().getWhatsapp().getTemplatePayload().getHeader().getParams()) {
                if (param.getType().isEmpty() || param.getImage().getLink().isEmpty()) {
                    EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
                    envioErro.setDescricao("Campo: paramMidia. Erro: Imagem ou tipo do parâmetro mídia não foi informado");
                    enviosMensagensErro.add(envioErro);
                }
            }
        }

        if ((qtdeButton == null && !template.getTemplate().getWhatsapp().getTemplatePayload().getButtons().isEmpty())
                || (qtdeButton != null && template.getTemplate().getWhatsapp().getTemplatePayload().getButtons().size() != qtdeButton)) {

            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: Buttons. Erro: Total de botões enviados não corresponde a configuração");
            enviosMensagensErro.add(envioErro);

        } else if (qtdeButton != null && qtdeButton > 0) {
            for (ButtonsWhatsappEnvioDTO param : template.getTemplate().getWhatsapp().getTemplatePayload().getButtons()) {
                if (param == null || param.getSubType() == null || param.getSubType().isEmpty() ||
                        param.getParams() == null || param.getParams().isEmpty()) {

                    EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
                    envioErro.setDescricao("Campo: buttons. Erro: SubType ausente ou parâmetros inválidos.");
                    enviosMensagensErro.add(envioErro);
                    continue;
                }

                for (ParamButtonWAppEnvioDTO p : param.getParams()) {
                    if (p == null || p.getType() == null || p.getType().isEmpty() ||
                            p.getText() == null || p.getText().isEmpty()) {

                        EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
                        envioErro.setDescricao("Campo: params. Erro: Tipo ou texto do parâmetro inválido.");
                        enviosMensagensErro.add(envioErro);
                    }
                }
            }
        }

        try {
            UtilService.validarNumTelefone(template.getEnvio().getNumTelefone());
        } catch (Exception e){
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: numTelefone. Erro: Campo to da mensagemEnvio inválido");
            enviosMensagensErro.add(envioErro);
        }

        if(template.getEnvio().getType() == null || template.getEnvio().getType().isEmpty() || template.getEnvio().getType().length() > 100) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: type. Erro: Campo type inválido");
            enviosMensagensErro.add(envioErro);
        }
        if(template.getEnvio().getIdTabelaOrigem() == null || template.getEnvio().getIdTabelaOrigem() <= 0
            || !UtilService.isNumber(template.getEnvio().getIdTabelaOrigem())) {
            EnvioMensagemErro envioErro = this.getEnvioMessageErro(template);
            envioErro.setDescricao("Campo: id_tabela_origem. Erro: Campo id da tabela envio da mensagemEnvio inválido");
            enviosMensagensErro.add(envioErro);
        }

        return  enviosMensagensErro;
    }

    private TemplateMsgWhatsAppEnvioDTO prepararTemplateEnvio(ConfiguracaoEnvioWhatsappAux configAux, MensagemEnvioWhatsAppDTO mensagem) {


        WhatsAppEnvioDTO whatsapp = new WhatsAppEnvioDTO();
        TemplatePayloadWAppEnvioDTO templatePayload = new TemplatePayloadWAppEnvioDTO();
        BodyWhatsappEnvioDTO body = new BodyWhatsappEnvioDTO();
        List<ButtonsWhatsappEnvioDTO> buttons = new ArrayList<>();
        MetadataWhatsappEnvioDTO metadata = new MetadataWhatsappEnvioDTO();
        List<ParamBodyWAppEnvioDTO> paramsBody = new ArrayList<>();
        TemplateMsgWhatsAppEnvioDTO template = new TemplateMsgWhatsAppEnvioDTO();
        template.setTemplateID(configAux.getIdTemplate());
        template.setAppID(configAux.getIdAplicativo());
        template.setWebhookID(configAux.getWebHookId());
        template.setWhatsapp(whatsapp);
        template.getWhatsapp().setTemplatePayload(templatePayload);
        template.getWhatsapp().getTemplatePayload().setBody(body);
        template.getWhatsapp().getTemplatePayload().setButtons(buttons);
        template.getWhatsapp().setTo(mensagem.getTo());
        template.getWhatsapp().setType(mensagem.getType());
        template.getWhatsapp().getTemplatePayload().getBody().setParams(paramsBody);

        if (!mensagem.getParams().isEmpty()){
            template.getWhatsapp().getTemplatePayload().getBody().setParams(mensagem.getParams());
        }

        if (mensagem.getButtons() != null && !mensagem.getButtons().isEmpty()) {
            template.getWhatsapp().getTemplatePayload().setButtons(mensagem.getButtons());
        }

        if (mensagem.getParamsHeader() != null && !mensagem.getParamsHeader().isEmpty()) {
            HeaderWhatsappEnvioDTO header = new HeaderWhatsappEnvioDTO();
            template.getWhatsapp().getTemplatePayload().setHeader(header);
            template.getWhatsapp().getTemplatePayload().getHeader().setParams(mensagem.getParamsHeader());
        }

        template.setMetadatas(metadata);
        return template;
    }

    public void validaTemplate(EnvioMsgWhatsAppDTO envios) {
        if (!UtilService.isNumber(envios.getIdTemplateInterno())) {
            throw new DataInvalidException("Id do template interno é obrigatório");
        }
    }


}

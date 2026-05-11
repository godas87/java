package com.example.app.service.autenticacao;

import javassist.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.example.app.dto.autenticacao.Auth2faDTO;
import com.example.app.dto.messenger.whatsapp.componentes.ButtonsWhatsappEnvioDTO;
import com.example.app.dto.messenger.whatsapp.componentes.ParamBodyWAppEnvioDTO;
import com.example.app.dto.messenger.whatsapp.componentes.ParamButtonWAppEnvioDTO;
import com.example.app.dto.messenger.whatsapp.envio.EnvioMsgWhatsAppDTO;
import com.example.app.dto.messenger.whatsapp.envio.MensagemEnvioWhatsAppDTO;
import com.example.app.model.autenticacao.CodigoAuth;
import com.example.app.model.inscricao.Profissional;
import com.example.app.model.manutencao.Lista;
import com.example.app.model.manutencao.Usuario;
import com.example.app.repository.autenticacao.CodigoAuthRepository;
import com.example.app.repository.inscricao.ProfissionalRepository;
import com.example.app.service.inscricao.ProfissionalService;
import com.example.app.service.manutencao.ListaService;
import com.example.app.service.manutencao.UsuarioService;
import com.example.app.service.messenger.EnvioMsgWhatsAppService;

import java.util.*;

@Service
public class Auth2faService {

    @Autowired
    private CodigoAuthRepository codigoAuthRepository;

    @Autowired
    private EnvioMsgWhatsAppService envioMsgWhatsAppService;

    @Autowired
    private ListaService listaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProfissionalService profissionalService;

    public ResponseEntity<String> gerarCodigoAuth(Auth2faDTO auth2faDTO) throws NotFoundException {
        if (auth2faDTO.getId() == null || auth2faDTO.getOrigem() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("ID e origem são obrigatórios.");
        }

        if (!auth2faDTO.getOrigem().equalsIgnoreCase("usuario") && !auth2faDTO.getOrigem().equalsIgnoreCase("profissional")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Origem inválida.");
        }


        Lista listaAuthConfig = getListaConfig("mnt_auth.2fa.configuracao");
        Lista lista2faDePara = getListaConfig("mnt_auth.2fa.deParaPublicoAlvo");

        try {
            String numTelefone = getNumTelefone(auth2faDTO);
            String codigoAuth = gerarCodigoAleatorio(listaAuthConfig);
            String tabelaOrigem = listaService.getValorFromListParam(lista2faDePara, auth2faDTO.getOrigem(), true);

            int idTemplate = Integer.parseInt(listaService.getValorFromListParam(listaAuthConfig, "ID_TEMPLATE", true));
            int tempoExpiracao = Integer.parseInt(listaService.getValorFromListParam(listaAuthConfig, "TEMPO_EXPIRACAO", true));

            try {
                saveGeracaoCodigoAuth(auth2faDTO.getId(), tabelaOrigem, numTelefone, codigoAuth, tempoExpiracao);
            } catch (Exception e){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Erro ao salvar dados da geração do código de autenticação.");

            }
            if (listaService.getValorFromListParam(listaAuthConfig, "TIPO_ENVIO", true).toLowerCase().contains("whatsapp")) {
                enviarCodigoWhatsApp(auth2faDTO.getId(), tabelaOrigem, numTelefone, codigoAuth, idTemplate);
            }

            return ResponseEntity.ok("Código de verificação enviado com sucesso!");

        } catch (ResponseStatusException e) {
                        return ResponseEntity.status(e.getStatus()).body(e.getReason());
        } catch (NumberFormatException e) {
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro ao processar os valores dos parâmetros de configuração.");
        }
    }


    private String getNumTelefone(Auth2faDTO auth2faDTO) throws NotFoundException {
        String numTelefone = null;

        if ("usuario".equalsIgnoreCase(auth2faDTO.getOrigem())) {
            Usuario usuario = usuarioService.findById(auth2faDTO.getId());
            numTelefone = usuario.getCelular();
        } else if ("profissional".equalsIgnoreCase(auth2faDTO.getOrigem())) {
            Profissional profissional = profissionalService.findById(auth2faDTO.getId());
            numTelefone = profissional.getTelefoneCelular();
        }

        if (numTelefone == null || numTelefone.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Número de telefone não encontrado para o ID: " + auth2faDTO.getId());
        }

        return numTelefone;
    }



    private Lista getListaConfig(String label) throws NotFoundException {
        Lista lista = listaService.findByLabel(label);
        if (lista == null) {
            throw new NotFoundException("Lista " + label + " não encontrada.");
        }
        return lista;
    }

    private String gerarCodigoAleatorio(Lista listaAuthConfig) {
        int qtdeDigitos = Integer.parseInt(listaService.getValorFromListParam(listaAuthConfig, "QTDE_DIGITOS", true));

        if (qtdeDigitos > 9) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A quantidade de dígitos do código não pode ser maior que 9.");
        }
        int limite = (int) Math.pow(10, qtdeDigitos);
        return String.format("%0" + qtdeDigitos + "d", new Random().nextInt(limite));
    }


    private void saveGeracaoCodigoAuth(Integer idTabelaOrigem, String tabelaOrigem, String numTelefone, String codigoAuth, int tempoExpiracao) {
        Date dataGeracao = new Date();
        Date dataExpiracao = new Date(dataGeracao.getTime() + (tempoExpiracao * 60 * 1000));

        CodigoAuth codigoAutenticacao = new CodigoAuth();
        codigoAutenticacao.setCodigoAuth(codigoAuth);
        codigoAutenticacao.setDtInclusao(dataGeracao);
        codigoAutenticacao.setDtExpiracao(dataExpiracao);
        codigoAutenticacao.setIdTabelaOrigem(idTabelaOrigem);
        codigoAutenticacao.setTabelaOrigem(tabelaOrigem);
        codigoAutenticacao.setNumTelefone(numTelefone);

        codigoAuthRepository.save(codigoAutenticacao);
    }

    private void enviarCodigoWhatsApp(Integer idTabelaOrigem, String tabelaOrigem, String numTelefone, String codigoAuth, Integer idTemplate) throws NotFoundException {
        EnvioMsgWhatsAppDTO envioMsg = new EnvioMsgWhatsAppDTO();
        envioMsg.setIdTemplateInterno(idTemplate);

        MensagemEnvioWhatsAppDTO mensagem = new MensagemEnvioWhatsAppDTO();
        mensagem.setType("template");
        mensagem.setTo(numTelefone);
        mensagem.setTabelaOrigem(tabelaOrigem);
        mensagem.setIdTabelaOrigem(idTabelaOrigem);

        ParamBodyWAppEnvioDTO paramBody = new ParamBodyWAppEnvioDTO();
        paramBody.setType("TEXT");
        paramBody.setText(codigoAuth);

        ParamButtonWAppEnvioDTO paramButton = new ParamButtonWAppEnvioDTO();
        paramButton.setType("TEXT");
        paramButton.setText(codigoAuth);

        ButtonsWhatsappEnvioDTO button = new ButtonsWhatsappEnvioDTO();
        button.setSubType("url");
        button.setParams(Collections.singletonList(paramButton));

        mensagem.setParams(Collections.singletonList(paramBody));
        mensagem.setButtons(Collections.singletonList(button));
        envioMsg.setMensagensEnvio(Collections.singletonList(mensagem));

        envioMsgWhatsAppService.enviarMsgWhatsApp(envioMsg);
    }



    public List<CodigoAuth> obterTodosCodigosPorId(Integer id){
        return codigoAuthRepository.findByIdTabelaOrigemOrderByDtInclusaoDesc(id);
    }
}

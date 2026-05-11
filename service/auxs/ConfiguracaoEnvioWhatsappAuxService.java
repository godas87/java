package com.example.app.service.auxs;

import javassist.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.app.auxs.ConfiguracaoEnvioWhatsappAux;
import com.example.app.model.manutencao.Lista;
import com.example.app.model.messenger.TemplateMsgWhatsApp;
import com.example.app.service.manutencao.ListaService;
import com.example.app.service.messenger.TemplateMsgWhatsappService;

@Service
public class ConfiguracaoEnvioWhatsappAuxService {

    @Autowired
    private ListaService listaService;
    @Autowired
    private TemplateMsgWhatsappService templateMsgWhatsappService;


    public ConfiguracaoEnvioWhatsappAux getConfiguracaoEnvioMsg(Integer idTemplate) throws NotFoundException {
        ConfiguracaoEnvioWhatsappAux config = new ConfiguracaoEnvioWhatsappAux();
        Lista lista = this.getListaConfiguracao();
        TemplateMsgWhatsApp template = templateMsgWhatsappService.findById(idTemplate);
        config.setUrlEnvio(this.listaService.getValorFromListParam(lista, "URL-ENVIO", true));
        config.setApiKeyValue(this.listaService.getValorFromListParam(lista, "API-KEY-VALUE", true));
        config.setApiKeyKey(this.listaService.getValorFromListParam(lista, "API-KEY-KEY", true));
        config.setApiKeyAddTo(this.listaService.getValorFromListParam(lista, "API-KEY-ADD-TO", true));
        config.setWebHookId(this.listaService.getValorFromListParam(lista, "WEBHOOK-ID", true));
        config.setIdAplicativo(template.getIdAplicativoExterno());
        config.setIdTemplate(template.getIdExterno());
        return  config;
    }

    private Lista getListaConfiguracao() throws NotFoundException {
        Lista listParam = listaService.findByLabel("api_config_mensageiro_whatsapp");
        if (listParam == null) {
            throw new NotFoundException("Configuração para envio de mensagens WhatsApp não encontrada");
        }
        return listParam;
    }
}

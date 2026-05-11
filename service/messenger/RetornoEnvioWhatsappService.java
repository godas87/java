package com.example.app.service.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.app.dto.messenger.whatsapp.processamento.ProcessamentoEnvioWhatsappDTO;
import com.example.app.dto.messenger.whatsapp.processamento.StatusesProcessWhatsAppDTO;
import com.example.app.model.messenger.EnvioWhatsApp;
import com.example.app.model.messenger.RetornoEnvioWhatsapp;
import com.example.app.repository.messenger.whatsapp.RetornoEnvioWhatsappRepository;

@Service
public class RetornoEnvioWhatsappService {

    @Autowired
    private RetornoEnvioWhatsappRepository retornoEnvioWhatsappRepository;

    @Autowired
    private EnvioMsgWhatsAppService envioMsgWhatsAppService;


    public void save(ProcessamentoEnvioWhatsappDTO retornoEnvioWhatsapp) {
        EnvioWhatsApp envio = this.envioMsgWhatsAppService.findByMessageId(retornoEnvioWhatsapp.getStatuses().get(0).getId());
        RetornoEnvioWhatsapp retorno = this.prepararRetornoEnvio(envio, retornoEnvioWhatsapp.getStatuses().get(0));
        this.retornoEnvioWhatsappRepository.save(retorno);
    }

    private RetornoEnvioWhatsapp  prepararRetornoEnvio(EnvioWhatsApp envio, StatusesProcessWhatsAppDTO statusesProcessWhatsAppDTO) {
        RetornoEnvioWhatsapp retorno = new RetornoEnvioWhatsapp();
        if (envio == null) {

        } else {
            retorno.setEnvioWhatsApp(envio);
        }
        retorno.setStatus(statusesProcessWhatsAppDTO.getStatus());
        return retorno;
    }

}

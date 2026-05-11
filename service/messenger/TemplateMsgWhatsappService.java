package com.example.app.service.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.app.model.messenger.TemplateMsgWhatsApp;
import com.example.app.repository.messenger.whatsapp.TemplateWhatsappRepository;
import com.example.app.service.exception.ObjectNotFoundException;

@Service
public class TemplateMsgWhatsappService {

    @Autowired
    private TemplateWhatsappRepository templateMsgWhatsappRepository;

    public TemplateMsgWhatsApp findById(Integer id) {
        TemplateMsgWhatsApp template = this.templateMsgWhatsappRepository.findByIdAndAtivoIsTrue(id).orElseThrow(() -> new ObjectNotFoundException("Configuração de template não encontrada."));
        this.validarTemplate(template);
        return template;
    }

    private void validarTemplate(TemplateMsgWhatsApp template) {
        String msgErro = "";
        if (template.getIdExterno() == null || template.getIdExterno().isEmpty()) {
            msgErro = "Cadastro da configuração do id externo do template é obrigatória.";
        }
        if (template.getIdAplicativoExterno() == null || template.getIdAplicativoExterno().isEmpty()) {
            msgErro += " Cadastro da configuração do id do aplicativo é obrigatória.";
        }
        if (!msgErro.isEmpty()) {
            throw new RuntimeException(msgErro);
        }
    }
}

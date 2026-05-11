package com.example.app.resource.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.app.dto.messenger.whatsapp.processamento.ProcessamentoEnvioWhatsappDTO;
import com.example.app.model.messenger.RetornoEnvioWhatsapp;
import com.example.app.service.messenger.RetornoEnvioWhatsappService;
import springfox.documentation.annotations.ApiIgnore;

@RestController
@ApiIgnore
@RequestMapping(value = "/messenger/whatsapp/processamento")
public class RetornoEnvioMsgWhatsAppResource {

    @Autowired
    private RetornoEnvioWhatsappService retornoEnvioWhatsappService;

    @PostMapping
    public ResponseEntity<Boolean> retornoEnvioWhatsApp(@RequestBody ProcessamentoEnvioWhatsappDTO retornoEnvio) {
        this.retornoEnvioWhatsappService.save(retornoEnvio);
        return ResponseEntity.ok().body(true);
    }

}

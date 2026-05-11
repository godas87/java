package com.example.app.resource.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.app.dto.messenger.whatsapp.envio.EnvioMsgWhatsAppDTO;
import com.example.app.dto.messenger.RetornoEnvioMsgDTO;
import com.example.app.service.messenger.EnvioMsgWhatsAppService;
import springfox.documentation.annotations.ApiIgnore;
import java.util.List;

@RestController
@ApiIgnore
@RequestMapping(value = "/messenger/whatsapp/envio")
public class EnvioMsgWhatsAppResource {

    @Autowired
    private EnvioMsgWhatsAppService envioMsgWhatsAppService;

    @PostMapping
    public ResponseEntity<List<RetornoEnvioMsgDTO>> envioMsgWhatsApp(@RequestBody EnvioMsgWhatsAppDTO envioMsgPadraoWhatsAppDTO) {
        return ResponseEntity.ok().body(this.envioMsgWhatsAppService.enviarMsgWhatsApp(envioMsgPadraoWhatsAppDTO));
    }

}

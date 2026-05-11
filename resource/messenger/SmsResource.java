package com.example.app.resource.messenger;

import com.example.app.dto.messenger.EnvioSmsDTO;
import com.example.app.dto.messenger.RetornoEnvioMsgDTO;
import com.example.app.dto.messenger.SmsEnvioDTO;
import com.example.app.service.messenger.EnvioSmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/envio/sms")
public class SmsResource {

    @Autowired
    private EnvioSmsService smsService;

    @PostMapping
    public ResponseEntity<List<RetornoEnvioMsgDTO>> enviarSms(@RequestBody EnvioSmsDTO[] envioSmsDTO) {
        return ResponseEntity.ok().body(smsService.enviarSms(envioSmsDTO));
    }
}


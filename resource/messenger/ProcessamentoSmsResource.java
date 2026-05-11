package com.example.app.resource.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.app.model.messenger.ProcessamentoSms;
import com.example.app.service.messenger.ProcessamentoSmsService;

@RestController
@RequestMapping("/api/processamento/sms")
public class ProcessamentoSmsResource {

    @Autowired
    private ProcessamentoSmsService processamentoSmsService;

    @PostMapping
    public ResponseEntity<String> processarSms(@RequestBody ProcessamentoSms[] processamentoSms) {
        return processamentoSmsService.processarSituacaoSms(processamentoSms);
    }
}

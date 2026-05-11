package com.example.app.dto.messenger.whatsapp.componentes;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WhatsAppEnvioDTO {

    public TemplatePayloadWAppEnvioDTO templatePayload;
    public String type;
    public String to;

}

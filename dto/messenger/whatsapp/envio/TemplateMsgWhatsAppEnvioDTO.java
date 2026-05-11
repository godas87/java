package com.example.app.dto.messenger.whatsapp.envio;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.app.dto.messenger.whatsapp.componentes.TemplateMsgWhatsappEnvioDTO;
import com.example.app.dto.messenger.whatsapp.componentes.WhatsAppEnvioDTO;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateMsgWhatsAppEnvioDTO extends TemplateMsgWhatsappEnvioDTO {

    public WhatsAppEnvioDTO whatsapp;

}

package com.example.app.auxs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.app.dto.messenger.whatsapp.envio.TemplateMsgWhatsAppEnvioDTO;
import com.example.app.model.messenger.EnvioWhatsApp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MapTemplateXEnvioWhatsappAux {

    private EnvioWhatsApp envio;
    private TemplateMsgWhatsAppEnvioDTO template;
}


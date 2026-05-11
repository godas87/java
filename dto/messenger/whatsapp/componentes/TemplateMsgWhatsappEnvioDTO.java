package com.example.app.dto.messenger.whatsapp.componentes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateMsgWhatsappEnvioDTO {

    private String appID;
    private String templateID;
    private String webhookID;
    private MetadataWhatsappEnvioDTO metadatas;

}

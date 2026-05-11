package com.example.app.auxs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracaoEnvioWhatsappAux {

    private String urlEnvio;
    private String apiKeyValue;
    private String apiKeyKey;
    private String apiKeyAddTo;
    private String webHookId;
    private String idAplicativo;
    private String idTemplate;

}

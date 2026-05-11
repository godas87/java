package com.example.app.dto.messenger.whatsapp.retorno;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RetornoEnvioWhatsAppDTO {

    private MessageRetornoEnvioWhatsAppDTO message;
    private ErrorRetornoEnvioWhatsappDTO error;
}

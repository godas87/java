package com.example.app.dto.messenger.whatsapp.retorno;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorRetornoEnvioWhatsappDTO {

    private Integer code;
    private String message;

}

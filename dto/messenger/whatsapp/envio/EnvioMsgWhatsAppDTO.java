package com.example.app.dto.messenger.whatsapp.envio;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EnvioMsgWhatsAppDTO {

    @NotNull(message = "Id do template interno não pode ser nulo")
    private Integer idTemplateInterno;
    private List<MensagemEnvioWhatsAppDTO> mensagensEnvio;

}

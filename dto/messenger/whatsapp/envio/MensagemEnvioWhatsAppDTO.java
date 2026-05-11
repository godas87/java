package com.example.app.dto.messenger.whatsapp.envio;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import com.example.app.dto.messenger.whatsapp.componentes.BodyWhatsappEnvioDTO;
import com.example.app.dto.messenger.whatsapp.componentes.ButtonsWhatsappEnvioDTO;
import com.example.app.dto.messenger.whatsapp.componentes.ParamHeaderWhatsappEnvioDTO;

import java.util.List;


@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MensagemEnvioWhatsAppDTO extends BodyWhatsappEnvioDTO {

    private String type;
    private String to;
    private String tabelaOrigem;
    private Integer idTabelaOrigem;
    private List<ParamHeaderWhatsappEnvioDTO> paramsHeader;
    private List<ButtonsWhatsappEnvioDTO> buttons;

}

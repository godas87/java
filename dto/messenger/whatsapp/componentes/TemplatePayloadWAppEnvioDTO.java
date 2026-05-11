package com.example.app.dto.messenger.whatsapp.componentes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplatePayloadWAppEnvioDTO {

    public HeaderWhatsappEnvioDTO header;
    public BodyWhatsappEnvioDTO body;
    public List<ButtonsWhatsappEnvioDTO> buttons;

}

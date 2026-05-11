package com.example.app.dto.messenger.whatsapp.componentes;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParamHeaderWhatsappEnvioDTO {

    public String type;
    public ImagemWhatsappEnvioDTO image;

}

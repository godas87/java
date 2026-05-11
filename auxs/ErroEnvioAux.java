package com.example.app.auxs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErroEnvioAux {

    private Boolean erro;
    private String valorCampo;
    private String descricao;
    private String campanha;

}

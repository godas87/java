package com.example.app.dto.messenger;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RetornoEnvioSmsDTO {

    @JsonProperty("campo_informado")
    private String campoInformado;
    private String status;
    private String descricao;
    private String messageid;
    @JsonProperty("codigo_status")
    private String codigoStatus;
    @JsonProperty("codigo_campanha")
    private String codigoCampanha;
    private String numero;

}

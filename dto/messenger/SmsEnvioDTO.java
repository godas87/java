package com.example.app.dto.messenger;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SmsEnvioDTO {

    @JsonProperty("codigo_carteira")
    @SerializedName("codigo_carteira")
    private String codigoCarteira;

    @JsonProperty("codigo_fornecedor")
    @SerializedName("codigo_fornecedor")
    private String codigoFornecedor;

    private List<EnvioDTO> envios;
}

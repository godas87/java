package com.example.app.dto.messenger;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EnvioSmsDTO {

    private String numero;
    private String mensagem;

    @JsonProperty("codigo_template")
    @SerializedName("codigo_template")
    private String codigoTemplate;

    @JsonProperty("data_envio")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @SerializedName("data_envio")
    private String dataEnvio;

    @JsonProperty("codigo_campanha")
    @SerializedName("codigo_campanha")
    private String codigoCampanha;

    @JsonProperty("campo_informado")
    @SerializedName("campo_informado")
    private String campoInformado;

    @JsonProperty("dados_variaveis")
    @SerializedName("dados_variaveis")
    private List<Map<String, String>> dadosVariaveis;

    @JsonProperty("entidade_origem")
    @SerializedName("entidade_origem")
    private String entidadeOrigem;


}

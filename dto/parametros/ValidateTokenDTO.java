package com.example.app.dto.parametros;

public class ValidateTokenDTO {
    private String apiname;
    private String token;

    public ValidateTokenDTO() {
    }

    public ValidateTokenDTO(String apiname, String token) {
        this.apiname = apiname;
        this.token = token;
    }

    public String getApiname() {
        return apiname;
    }

    public void setApiname(String apiname) {
        this.apiname = apiname;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

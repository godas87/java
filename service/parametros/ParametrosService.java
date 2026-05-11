package com.example.app.service.parametros;

import org.apache.catalina.connector.Request;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import com.example.app.dto.inscricao.RegistroDTO;
import com.example.app.dto.parametros.ValidateTokenDTO;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;

import static java.util.Objects.nonNull;

@Service
public class ParametrosService {
    @Value("${url.api-parameter}")
    private String urlParametros;

    @Value("${token.servicos-parametros}")
    private String tokenParametros;

    private ResponseEntity<?> getRequest (
            String uri,
            HttpMethod method,
            Object body,
            Class<?> type
    ){
        try{
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(tokenParametros);
            HttpEntity<Object> request = new HttpEntity<>(body, headers);
            ResponseEntity<?> response = restTemplate.exchange(
                    new URI(uri),
                    method,
                    request,
                    type);
            if (response.hasBody() && response.getStatusCode() == HttpStatus.OK){
                return response;
            }
        }catch (HttpClientErrorException e){
            if (e.getStatusCode() == HttpStatus.NOT_FOUND){
                System.err.println("Token não encontrado.");
                return ResponseEntity.ok().body(false);
            }
            throw new HttpClientErrorException(e.getStatusCode());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public Boolean isAPIClientTokenValid(String token, String apiname) {
        String urlCompleted = urlParametros + "apiclient/validate-token";
        ResponseEntity<?> response =  getRequest(urlCompleted, HttpMethod.POST, new ValidateTokenDTO(apiname, token), Boolean.class);
        if (nonNull(response) && nonNull(response.getBody()) && response.getStatusCode() == HttpStatus.OK){
            return (Boolean) response.getBody();
        }else{
            return null;
        }
    }
}

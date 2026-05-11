package com.example.app.settings;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;

import com.example.app.resource.exception.AccessDeniedException;

public class AccessTokenValid implements ConstraintValidator<SpringContextConfig, HttpHeaders> {

	@Value("${api.token-access-sig}")
	private String accessToken;	
	
	@Override
	public void initialize(SpringContextConfig ann) {
		System.out.println(ann);
	}

	@Override
	public boolean isValid(HttpHeaders value, ConstraintValidatorContext context) {	
		
		if(!value.get("Authorization").toString().equals(accessToken)) {
			throw new AccessDeniedException("Permissão negada, Token não reconhecido.");
		}		
		return true;
	}


}

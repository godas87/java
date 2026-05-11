package com.example.app.settings;

import java.util.*;

import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import com.example.app.service.parametros.ParametrosService;

import static java.util.Objects.nonNull;

@Component
public class JWTUtil {

	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private Long expiration;

	@Autowired
	private ParametrosService parametrosService;
	
	public String generateToken(String id) {
		return Jwts.builder()
				.setSubject(id)
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(SignatureAlgorithm.HS512, secret.getBytes())
				.compact();
	}

	public boolean validateToken(String token) {
		Claims claims = getClaims(token);
		if(claims != null) {
			String id = claims.getSubject();
			Date expirationDate = claims.getExpiration();
			Date now = new Date(System.currentTimeMillis());
			return id != null && expirationDate != null && now.before(expirationDate);
		}
		return false;
	}

	public Boolean verifyTokenActive(String token, String apiname){
		return parametrosService.isAPIClientTokenValid(token, apiname);
	}


	public String getId(String token) {
		Claims claims = getClaims(token);
		if(claims != null) {
			return claims.getSubject();
		}
		return null;
	}

	public String getOrigin(String token){
		Claims claims = getClaims(token);
		if(claims != null && claims.size() > 2) {
			return claims.get("origin").toString();
		}
		return null;
	}
	
	private Claims getClaims(String token) {
		try {
			return Jwts.parser().setSigningKey(secret.getBytes()).parseClaimsJws(token).getBody();
		} catch (Exception e) {
			return null;
		}
	}
	
}

package com.example.app.settings;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.example.app.dto.logs.AcessoProfissionalDTO;
import com.example.app.dto.profissional.CredenciaisDTO;
import com.example.app.model.inscricao.Profissional;
import com.example.app.security.ProfissionalSS;
import com.example.app.service.inscricao.ProfissionalService;
import com.example.app.service.logs.LogsService;

public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
	
	private AuthenticationManager auth;
	
	private JWTUtil jwtUtil;
	
	private ProfissionalService service;
	
	private LogsService logService;
	
	public JWTAuthenticationFilter(AuthenticationManager authManager, JWTUtil jwtUtil,  ProfissionalService service, LogsService logService) {
		setAuthenticationFailureHandler(new JWTAuthenticationFailureHandler());
		this.auth = authManager;
		this.jwtUtil = jwtUtil;
		this.service = service;
		this.logService = logService;
	}
	
	@Override
	public Authentication attemptAuthentication(HttpServletRequest req,
            HttpServletResponse res) throws AuthenticationException {
		try {
			CredenciaisDTO creds = new ObjectMapper()
					.readValue(req.getInputStream(), CredenciaisDTO.class);
			
			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(creds.getId(), creds.getPassword(), new ArrayList<>());
			
			Authentication authentication = auth.authenticate(authToken);
			Integer id = Integer.parseInt(((ProfissionalSS) authentication.getPrincipal()).getUsername());
			
			if(authentication.isAuthenticated()) {
				Profissional p = service.findById(id);
				AcessoProfissionalDTO log = new AcessoProfissionalDTO(
					null, 
					p.getId(), 
					p.getCpf(), 
					2
				);
				logService.acessoProfissional(log);				
			}

			return authentication;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
	
	@Override
    protected void successfulAuthentication(HttpServletRequest req,
                                            HttpServletResponse res,
                                            FilterChain chain,
                                            Authentication auth) throws IOException, ServletException {
		String id = ((ProfissionalSS) auth.getPrincipal()).getUsername();
        String token = jwtUtil.generateToken(id);
        res.addHeader("Authorization", "Bearer " + token);
        res.addHeader("access-control-expose-headers", "Authorization");
	}
	
	private class JWTAuthenticationFailureHandler implements AuthenticationFailureHandler {
		 
        @Override
        public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception)
                throws IOException, ServletException {
            response.setStatus(401);
            response.setContentType("application/json"); 
            response.getWriter().append(json());
        }
        
        private String json() {
            long date = new Date().getTime();
            return "{\"timestamp\": " + date + ", "
                + "\"status\": 403, "
                + "\"error\": \"Não autorizado\", "
                + "\"message\": \"Senha inválida\", "
                + "\"path\": \"/login\"}";
        }
    }
}

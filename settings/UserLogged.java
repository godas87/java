package com.example.app.settings;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.app.security.ProfissionalSS;

public class UserLogged {
	
	public static String getUserLogged() {
		
		String username = null;
		
		SecurityContext context = SecurityContextHolder.getContext();
        if (context instanceof SecurityContext){
            Authentication authentication = context.getAuthentication();
            if (authentication instanceof Authentication){
            	username = (((ProfissionalSS)authentication.getPrincipal()).getUsername());
            }
        }
        
		return username;
	}

}

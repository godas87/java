package com.example.app.security;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.app.model.enumerator.Profile;

public class ProfissionalSS implements UserDetails {
	
	private static final long serialVersionUID = 1L;
	
	private Integer id;
	@SuppressWarnings("unused")
	private String cpf;
	private String senha;
	Collection<? extends GrantedAuthority> authorities;

	public ProfissionalSS() {}
	
	public ProfissionalSS(Integer id, String cpf, String senha, Set<Profile> profiles) {
		this.id = id;
		this.cpf = cpf;
		this.senha = senha;
		this.authorities = profiles.stream().map(x -> new SimpleGrantedAuthority(x.getProfile())).collect(Collectors.toList());
	}
	
	public Integer getId() {
		return id;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getPassword() {
		return senha;
	}

	@Override
	public String getUsername() {
		return id.toString();
	}

	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return true;
	}

	public boolean hasRole(Profile profile) {
		return getAuthorities().contains(new SimpleGrantedAuthority(profile.getProfile()));
	}
}

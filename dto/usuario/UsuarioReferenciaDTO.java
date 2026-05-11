package com.example.app.dto.usuario;

import java.util.Date;

import com.example.app.model.manutencao.Usuario;

public class UsuarioReferenciaDTO {
	
	private Integer id;
	private String login;
	private String nome;
	private String cargo;
	private String numeroRegistroProfissional;
	private String telefone;
	private String celular;
	private String email;
	private String ramal;
	private String cpf;
	private Date dataAdmissao;
	private Date dataDesligamento;
	
	public UsuarioReferenciaDTO() {
		// TODO Auto-generated constructor stub
	}
	
	public UsuarioReferenciaDTO(Usuario u) {
		this.id = u.getId();
		this.login = u.getLogin();
		this.nome = u.getNome();
		this.cargo = u.getCargo();
		this.numeroRegistroProfissional = u.getNumeroRegistroProfissional();
		this.telefone = u.getTel01();
		this.celular = u.getCelular();
		this.email = u.getEmail();
		this.ramal = u.getRamal();
		this.cpf = u.getCpf();
		this.dataAdmissao = u.getDataAdmissao();
		this.dataDesligamento = u.getDataDesligamento();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public String getNumeroRegistroProfissional() {
		return numeroRegistroProfissional;
	}

	public void setNumeroRegistroProfissional(String numeroRegistroProfissional) {
		this.numeroRegistroProfissional = numeroRegistroProfissional;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRamal() {
		return ramal;
	}

	public void setRamal(String ramal) {
		this.ramal = ramal;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Date getDataAdmissao() {
		return dataAdmissao;
	}

	public void setDataAdmissao(Date dataAdmissao) {
		this.dataAdmissao = dataAdmissao;
	}

	public Date getDataDesligamento() {
		return dataDesligamento;
	}

	public void setDataDesligamento(Date dataDesligamento) {
		this.dataDesligamento = dataDesligamento;
	}
		
}

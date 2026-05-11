package com.example.app.dto.usuario;

import java.util.Date;

import com.example.app.model.manutencao.Usuario;

public class UsuarioDTO {
	
	private Integer id;
	private String ativo;
	private String login;
	private String nome;
	private String cargo;
	private String numeroRegistroProfissional;
	private String endereco;
	private String numero;
	private String complemento;
	private String bairro;
	private String cidade;
	private String cep;
	private String tel01;
	private String tel02;
	private String celular;
	private String email;
	private String emailCoorp;
	private String skype;
	private String ramal;
	private String corpCel;
	private String criarConta;
	private String cpf;
	private String rg;
	private Date dataNasc;
	private Date dataAdmissao;
	private Date dataDesligamento;
	private Integer idunidade;
	private Integer idUsuarioCoord;
	private Integer idSubsecao;
	private Integer registro;
	private String obs;
	private String acessoExterno;
	private String sexo;
	private String banco;
	private String agencia;
	private String conta;
	private String empresa;
	private String assinaTexto;
	private String assinaArquivo;
	private String filiacaoPai;
	private String filiacaoMae;
	private String rgEmissao;
	private String rgExpedidor;
	private String carteiraProfissional;
	private String paisNatural;
	private String estadoNatural;
	private String cidadeNatural;
	private byte[] fotoSocial;
	
	public UsuarioDTO() {
		// TODO Auto-generated constructor stub
	}
	
	public UsuarioDTO(Usuario u) {
		this.id = u.getId();
		this.ativo = u.getAtivo();
		this.login = u.getLogin();
		this.nome = u.getNome();
		this.cargo = u.getCargo();
		this.numeroRegistroProfissional = u.getNumeroRegistroProfissional();
		this.endereco = u.getEndereco();
		this.numero = u.getNumero();
		this.complemento = u.getComplemento();
		this.bairro = u.getBairro();
		this.cidade = u.getCidade();
		this.cep = u.getCep();
		this.tel01 = u.getTel01();
		this.tel02 = u.getTel02();
		this.celular = u.getCelular();
		this.email = u.getEmail();
		this.emailCoorp = u.getEmailCoorp();
		this.skype = u.getSkype();
		this.ramal = u.getRamal();
		this.corpCel = u.getCorpCel();
		this.criarConta = u.getCriarConta();
		this.cpf = u.getCpf();
		this.rg = u.getRg();
		this.dataNasc = u.getDataNasc();
		this.dataAdmissao = u.getDataAdmissao();
		this.dataDesligamento = u.getDataDesligamento();
		this.idunidade = u.getIdunidade();
		this.idUsuarioCoord = u.getIdUsuarioCoord();
		this.idSubsecao = u.getIdSubsecao();
		this.registro = u.getRegistro();
		this.obs = u.getObs();
		this.acessoExterno = u.getAcessoExterno();
		this.sexo = u.getSexo();
		this.banco = u.getBanco();
		this.agencia = u.getAgencia();
		this.conta = u.getConta();
		this.empresa = u.getEmpresa();
		this.assinaTexto = u.getAssinaTexto();
		this.assinaArquivo = u.getAssinaArquivo();
		this.filiacaoPai = u.getFiliacaoPai();
		this.filiacaoMae = u.getFiliacaoMae();
		this.rgEmissao = u.getRgEmissao();
		this.rgExpedidor = u.getRgExpedidor();
		this.carteiraProfissional = u.getCarteiraProfissional();
		this.paisNatural = u.getPaisNatural();
		this.estadoNatural = u.getEstadoNatural();
		this.cidadeNatural = u.getCidadeNatural();
		this.fotoSocial = u.getFotoSocial();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getAtivo() {
		return ativo;
	}

	public void setAtivo(String ativo) {
		this.ativo = ativo;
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

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getTel01() {
		return tel01;
	}

	public void setTel01(String tel01) {
		this.tel01 = tel01;
	}

	public String getTel02() {
		return tel02;
	}

	public void setTel02(String tel02) {
		this.tel02 = tel02;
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

	public String getEmailCoorp() {
		return emailCoorp;
	}

	public void setEmailCoorp(String emailCoorp) {
		this.emailCoorp = emailCoorp;
	}

	public String getSkype() {
		return skype;
	}

	public void setSkype(String skype) {
		this.skype = skype;
	}

	public String getRamal() {
		return ramal;
	}

	public void setRamal(String ramal) {
		this.ramal = ramal;
	}

	public String getCorpCel() {
		return corpCel;
	}

	public void setCorpCel(String corpCel) {
		this.corpCel = corpCel;
	}

	public String getCriarConta() {
		return criarConta;
	}

	public void setCriarConta(String criarConta) {
		this.criarConta = criarConta;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getRg() {
		return rg;
	}

	public void setRg(String rg) {
		this.rg = rg;
	}

	public Date getDataNasc() {
		return dataNasc;
	}

	public void setDataNasc(Date dataNasc) {
		this.dataNasc = dataNasc;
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

	public Integer getIdunidade() {
		return idunidade;
	}

	public void setIdunidade(Integer idunidade) {
		this.idunidade = idunidade;
	}

	public Integer getIdUsuarioCoord() {
		return idUsuarioCoord;
	}

	public void setIdUsuarioCoord(Integer idUsuarioCoord) {
		this.idUsuarioCoord = idUsuarioCoord;
	}

	public Integer getIdSubsecao() {
		return idSubsecao;
	}

	public void setIdSubsecao(Integer idSubsecao) {
		this.idSubsecao = idSubsecao;
	}

	public Integer getRegistro() {
		return registro;
	}

	public void setRegistro(Integer registro) {
		this.registro = registro;
	}

	public String getObs() {
		return obs;
	}

	public void setObs(String obs) {
		this.obs = obs;
	}

	public String getAcessoExterno() {
		return acessoExterno;
	}

	public void setAcessoExterno(String acessoExterno) {
		this.acessoExterno = acessoExterno;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getConta() {
		return conta;
	}

	public void setConta(String conta) {
		this.conta = conta;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getAssinaTexto() {
		return assinaTexto;
	}

	public void setAssinaTexto(String assinaTexto) {
		this.assinaTexto = assinaTexto;
	}

	public String getAssinaArquivo() {
		return assinaArquivo;
	}

	public void setAssinaArquivo(String assinaArquivo) {
		this.assinaArquivo = assinaArquivo;
	}

	public String getFiliacaoPai() {
		return filiacaoPai;
	}

	public void setFiliacaoPai(String filiacaoPai) {
		this.filiacaoPai = filiacaoPai;
	}

	public String getFiliacaoMae() {
		return filiacaoMae;
	}

	public void setFiliacaoMae(String filiacaoMae) {
		this.filiacaoMae = filiacaoMae;
	}

	public String getRgEmissao() {
		return rgEmissao;
	}

	public void setRgEmissao(String rgEmissao) {
		this.rgEmissao = rgEmissao;
	}

	public String getRgExpedidor() {
		return rgExpedidor;
	}

	public void setRgExpedidor(String rgExpedidor) {
		this.rgExpedidor = rgExpedidor;
	}

	public String getCarteiraProfissional() {
		return carteiraProfissional;
	}

	public void setCarteiraProfissional(String carteiraProfissional) {
		this.carteiraProfissional = carteiraProfissional;
	}

	public String getPaisNatural() {
		return paisNatural;
	}

	public void setPaisNatural(String paisNatural) {
		this.paisNatural = paisNatural;
	}

	public String getEstadoNatural() {
		return estadoNatural;
	}

	public void setEstadoNatural(String estadoNatural) {
		this.estadoNatural = estadoNatural;
	}

	public String getCidadeNatural() {
		return cidadeNatural;
	}

	public void setCidadeNatural(String cidadeNatural) {
		this.cidadeNatural = cidadeNatural;
	}

	public byte[] getFotoSocial() {
		return fotoSocial;
	}

	public void setFotoSocial(byte[] fotoSocial) {
		this.fotoSocial = fotoSocial;
	}

}

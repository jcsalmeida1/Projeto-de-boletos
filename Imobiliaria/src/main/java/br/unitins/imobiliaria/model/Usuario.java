package br.unitins.imobiliaria.model;

import java.util.Objects;



public class Usuario {
	
	
	
	private Integer id;
	private String email;
	private String senha;
	private Perfil perfil;
	private String cpf;
	private String nome;
	

	public Usuario() {
		
	}
	
	
	public Usuario(String email, String senha, String cpf) {
		super();
		this.email = email;
		this.senha = senha;
		this.cpf = cpf;
	}







	public final String getNome() {
		return nome;
	}


	public final void setNome(String nome) {
		this.nome = nome;
	}


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(id, other.id);
	}


	public Perfil getPerfil() {
		return perfil;
	}


	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}


	

	
	

}

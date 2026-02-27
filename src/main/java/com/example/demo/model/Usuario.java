package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //Informa para o Sring que isso é uma Entidade
public class Usuario {

	@Id //Informa para o Spring que esse atributo é o identificador
	@GeneratedValue(strategy = GenerationType.IDENTITY) //id = 1; id = 2; id = 3
	private Long id;
	private String nome;
	private String senha;
	private String email;
	
	//Construtores
	public Usuario() {}
	
	public Usuario(Long id, String nome, String senha, String email) {
		this.id = id;
		this.nome = nome;
		this.senha = senha;
		this.email = email;
	}

	//Getters e Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
}

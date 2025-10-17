package com.exercicio.cartorio_app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "situacoes_cartorio")
@ToString
@Getter
@Setter
public class SituacaoCartorio{

	@Id
	@Column(length = 20)
	private String id;
	
	@Column(nullable = false, length = 50)
	private String nome;
}
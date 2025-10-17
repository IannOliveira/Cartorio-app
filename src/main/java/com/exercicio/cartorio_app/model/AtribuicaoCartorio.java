package com.exercicio.cartorio_app.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "atribuicoes_cartorio")
@Getter
@Setter
public class AtribuicaoCartorio{
	
	@Id
	@Column(length = 20)
	private String id;
	
	@Column(nullable = false, length = 50)
	private String nome;
	
	@Column(nullable = false)
	private Boolean situacao;
	
	@ManyToMany(mappedBy = "atribuicaoCartorios", fetch = FetchType.LAZY)
	private Set<Cartorio> cartorios = new HashSet<>();
	
}
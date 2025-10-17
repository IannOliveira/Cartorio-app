package com.exercicio.cartorio_app.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "cartorios")
@ToString
@JsonIgnoreProperties({"atribuicaoCartorios", "situacao", "observacao"})
@Getter
@Setter
public class Cartorio {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false, length = 150)
	private String nome;
	
	@Column(length = 250)
	private String observacao;
	
	@ManyToOne
	@JoinColumn(name = "situacao_id")
	private SituacaoCartorio situacao;
	
	@ManyToMany
	@JoinTable(name = "cartorio_atribuicao", joinColumns = @JoinColumn(name = "cartorio_id"), inverseJoinColumns = @JoinColumn(name = "atribuicao_id"))
	private List<AtribuicaoCartorio> atribuicaoCartorios;
	
}
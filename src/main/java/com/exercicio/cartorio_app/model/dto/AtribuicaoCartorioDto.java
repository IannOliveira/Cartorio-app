package com.exercicio.cartorio_app.model.dto;

import java.io.Serializable;

import org.springframework.beans.BeanUtils;

import com.exercicio.cartorio_app.model.AtribuicaoCartorio;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AtribuicaoCartorioDto implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String id;
	
	private String nome;
	
	public AtribuicaoCartorioDto toDto(AtribuicaoCartorio entity){
		AtribuicaoCartorioDto dto = new AtribuicaoCartorioDto();
		BeanUtils.copyProperties(entity, dto);
		return dto;
	}
}
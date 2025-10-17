package com.exercicio.cartorio_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.exercicio.cartorio_app.model.AtribuicaoCartorio;

@Repository
public interface AtribuicaoCartorioRepository extends JpaRepository<AtribuicaoCartorio, String>, JpaSpecificationExecutor<AtribuicaoCartorio>{
	AtribuicaoCartorio findByNome(String nome);
}
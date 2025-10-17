package com.exercicio.cartorio_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.exercicio.cartorio_app.model.Cartorio;

@Repository
public interface CartorioRepository extends JpaRepository<Cartorio, Integer>, JpaSpecificationExecutor<Cartorio> {
	boolean existsByNome(String nome);
	
	Cartorio findByNome(String nome);
}
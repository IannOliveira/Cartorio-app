package com.exercicio.cartorio_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exercicio.cartorio_app.model.SituacaoCartorio;
import com.exercicio.cartorio_app.service.SituacaoCartorioService;


@RestController
@RequestMapping("/situacao")
public class SituacaoController{

	@Autowired
	private SituacaoCartorioService situacaoCartorioService;
	
	@GetMapping
	public Page<?> listar(@PageableDefault(size = 10) Pageable pageable){
		return situacaoCartorioService.listarTodos(pageable);
	}
	
	@GetMapping("/{id}")
	public SituacaoCartorio listarPorId(@PathVariable String id){
		return situacaoCartorioService.listarPorId(id);
	}
	
	@PostMapping
	public SituacaoCartorio cadastrar(@RequestBody SituacaoCartorio situacaoCartorio) {
		return situacaoCartorioService.cadastrar(situacaoCartorio);
	}
	
	@PutMapping
	public SituacaoCartorio editar(@RequestBody SituacaoCartorio situacaoCartorio) {
		return situacaoCartorioService.editar(situacaoCartorio);
	}
	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable String id) {
		situacaoCartorioService.deletar(id);
	}
	
}


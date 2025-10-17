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

import com.exercicio.cartorio_app.model.AtribuicaoCartorio;
import com.exercicio.cartorio_app.model.dto.AtribuicaoCartorioDto;
import com.exercicio.cartorio_app.service.AtribuicaoCartorioService;


@RestController
@RequestMapping("/atribuicao")
public class AtribuicaoController{

	@Autowired
	private AtribuicaoCartorioService atribuicaoCartorioService;

	
	@GetMapping
	public Page<?> listar(@PageableDefault(size = 10) Pageable pageable){
		return atribuicaoCartorioService.listarTodos(pageable).map(new AtribuicaoCartorioDto()::toDto);
	}
	
	@GetMapping("/{id}")
	public AtribuicaoCartorio listarPorId(@PathVariable String id){
		return atribuicaoCartorioService.listarPorId(id);
	}
	
	@PostMapping
	public AtribuicaoCartorio cadastrar(@RequestBody AtribuicaoCartorio atribuicaoCartorio) {
		return atribuicaoCartorioService.cadastrar(atribuicaoCartorio);
	}
	
	@PutMapping
	public AtribuicaoCartorio editar(@RequestBody AtribuicaoCartorio atribuicaoCartorio) {
		return atribuicaoCartorioService.editar(atribuicaoCartorio);
	}
	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable String id) {
		atribuicaoCartorioService.deletar(id);
	}
	

	

	
	
	
	
}


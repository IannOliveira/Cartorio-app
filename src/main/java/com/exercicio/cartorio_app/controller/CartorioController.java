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

import com.exercicio.cartorio_app.model.Cartorio;
import com.exercicio.cartorio_app.service.CartorioService;


@RestController
@RequestMapping("/cartorio")
public class CartorioController{

	@Autowired
	private CartorioService cartorioService;
	
	@GetMapping
	public Page<?> listar(@PageableDefault(size = 10) Pageable pageable){
		return cartorioService.listarTodos(pageable);
	}
	
	@GetMapping("/{id}")
	public Cartorio listarPorId(@PathVariable Integer id){
		return cartorioService.listarPorId(id);
	}
	
	@PostMapping
	public Cartorio cadastrar(@RequestBody Cartorio cartorio) {
		return cartorioService.cadastrar(cartorio);
	}
	
	@PutMapping
	public Cartorio editar(@RequestBody Cartorio cartorio) {
		return cartorioService.editar(cartorio);
	}
	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Integer id) {
		cartorioService.deletar(id);
	}
	
}


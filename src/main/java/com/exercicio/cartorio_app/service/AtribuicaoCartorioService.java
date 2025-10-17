package com.exercicio.cartorio_app.service;

import java.util.Objects;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.exercicio.cartorio_app.model.AtribuicaoCartorio;
import com.exercicio.cartorio_app.repository.AtribuicaoCartorioRepository;

@Service
public class AtribuicaoCartorioService{
	
	@Autowired
	private AtribuicaoCartorioRepository repository;
	
	public Page<AtribuicaoCartorio> listarTodos(Pageable pageable){
		return repository.findAll(pageable);
	}
	
	public AtribuicaoCartorio listarPorId(String id){
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados."));
	}
	
	@Transactional
	public AtribuicaoCartorio cadastrar(AtribuicaoCartorio atribuicaoCartorio) {
		if(Objects.isNull(atribuicaoCartorio) ||  Objects.isNull(atribuicaoCartorio.getNome()) ) {
			throw new NullPointerException("Favor, preencher os dados.");
		}
		
		AtribuicaoCartorio atribuicaoCartorioRecuperado = repository.findByNome(atribuicaoCartorio.getNome());
		
		if(Objects.nonNull(atribuicaoCartorioRecuperado)) {
			throw new IllegalArgumentException("“Nome já informado no registro com código " + atribuicaoCartorioRecuperado.getId());
		}
		
		return repository.save(atribuicaoCartorio);
	}
	
	@Transactional
	public AtribuicaoCartorio editar(AtribuicaoCartorio atribuicaoCartorio) {
		AtribuicaoCartorio atribuicaoCartorioEditar = repository.findById(atribuicaoCartorio.getId()).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados."));
		
		atribuicaoCartorioEditar.setNome(atribuicaoCartorio.getNome());
		atribuicaoCartorioEditar.setSituacao(atribuicaoCartorio.getSituacao());
		
		return repository.save(atribuicaoCartorioEditar);
	}
	
	public void deletar(String id) {
		try {
			repository.deleteById(id);
		} catch (DataIntegrityViolationException e) {
			throw new RuntimeException("Registro utilizado em outro cadastro.");
		} catch (Exception e) {
			throw new RuntimeException("Não foi possível excluir a situacao.");
		}
	}
	
	
	
	
	
}
package com.exercicio.cartorio_app.service;

import java.util.Objects;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.exercicio.cartorio_app.model.SituacaoCartorio;
import com.exercicio.cartorio_app.repository.SituacaoCartorioRepository;

@Service
public class SituacaoCartorioService{
	
	@Autowired
	private SituacaoCartorioRepository repository;
	
	public Page<SituacaoCartorio> listarTodos(Pageable pageable){
		return repository.findAll(pageable);
	}
	
	public SituacaoCartorio listarPorId(String id){
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados."));
	}
	
	public SituacaoCartorio cadastrar(SituacaoCartorio situacaoCartorio) {
		if(Objects.isNull(situacaoCartorio) ||  Objects.isNull(situacaoCartorio.getNome()) ) {
			throw new NullPointerException("Favor, preencher os dados.");
		}
		
		SituacaoCartorio situacaoCartorioRecuperado = repository.findByNome(situacaoCartorio.getNome());
		
		if(Objects.nonNull(situacaoCartorioRecuperado)) {
			throw new IllegalArgumentException("“Nome já informado no registro com código " + situacaoCartorioRecuperado.getId());
		}
		
		return repository.save(situacaoCartorio);
	}
	
	public SituacaoCartorio recuperaPorId(String id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados.")) ;
	}
	
	@Transactional
	public SituacaoCartorio editar(SituacaoCartorio situacaoCartorio) {
		SituacaoCartorio situacaoCartorioEditar = repository.findById(situacaoCartorio.getId()).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados."));
		
		situacaoCartorioEditar.setNome(situacaoCartorio.getNome());
		
		return repository.save(situacaoCartorioEditar);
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
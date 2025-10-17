package com.exercicio.cartorio_app.service;

import java.util.Objects;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.exercicio.cartorio_app.model.Cartorio;
import com.exercicio.cartorio_app.model.SituacaoCartorio;
import com.exercicio.cartorio_app.repository.CartorioRepository;

@Service
public class CartorioService {
	
	@Autowired
	private CartorioRepository repository;
	
	@Autowired
	private SituacaoCartorioService situacaoCartorioService;
	
	public Page<Cartorio> listarTodos(Pageable pageable){
		return repository.findAll(pageable);
	}
	
	public Cartorio listarPorId(Integer id){
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados."));
	}
	
	@Transactional
	public Cartorio cadastrar(Cartorio cartorio) {
		
		if(Objects.isNull(cartorio) || Objects.isNull(cartorio.getSituacao()) || Objects.isNull(cartorio.getNome()) ) {
			throw new NullPointerException("Favor, preencher os dados.");
		}
		
		Cartorio cartorioRecuperado = repository.findByNome(cartorio.getNome());
		
		if(Objects.nonNull(cartorioRecuperado)) {
			throw new IllegalArgumentException("“Nome já informado no registro com código " + cartorioRecuperado.getId());
		}
		
		SituacaoCartorio situacaoCartorio = situacaoCartorioService.recuperaPorId(cartorio.getSituacao().getId());
		cartorio.setSituacao(situacaoCartorio);
		
		return repository.save(cartorio);
	}
	
	@Transactional
	public Cartorio editar(Cartorio cartorio) {
		
		if(Objects.isNull(cartorio) || Objects.isNull(cartorio.getId()) ) {
			throw new NullPointerException("Favor, preencher os dados.");
		}
		
		Cartorio cartorioEditar = repository.findById(cartorio.getId()).orElseThrow(() -> new RuntimeException("Id não encontrado no banco de dados."));	
		
		cartorioEditar.setNome(cartorio.getNome());
		cartorioEditar.setObservacao(cartorio.getObservacao());
		cartorioEditar.setSituacao(cartorio.getSituacao());
		cartorioEditar.setAtribuicaoCartorios(cartorio.getAtribuicaoCartorios());
		
		return repository.save(cartorioEditar);
	}
	
	
	public void deletar(Integer id) {
		try {
			repository.deleteById(id);
		} catch (DataIntegrityViolationException e) {
			throw new RuntimeException("Registro utilizado em outro cadastro.");
		} catch (Exception e) {
			throw new RuntimeException("Não foi possível excluir a situacao.");
		}
	}
	
	
	
	
}
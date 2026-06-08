package com.api.agendaveicular.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.agendaveicular.domain.entity.Interesse;
import com.api.agendaveicular.domain.enums.StatusInteresse;
import com.api.agendaveicular.dto.IdParser;
import com.api.agendaveicular.dto.interesse.InteresseRequest;
import com.api.agendaveicular.dto.interesse.InteresseResponse;
import com.api.agendaveicular.exception.ResourceNotFoundException;
import com.api.agendaveicular.repository.InteresseRepository;

@Service
@Transactional
public class InteresseService {

	private final InteresseRepository interesseRepository;
	private final ClienteService clienteService;

	public InteresseService(InteresseRepository interesseRepository, ClienteService clienteService) {
		this.interesseRepository = interesseRepository;
		this.clienteService = clienteService;
	}

	@Transactional(readOnly = true)
	public List<InteresseResponse> listar() {
		return interesseRepository.findAll().stream()
				.map(InteresseResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public InteresseResponse buscarPorId(String id) {
		return InteresseResponse.from(getEntity(id));
	}

	public InteresseResponse criar(InteresseRequest request) {
		Interesse interesse = new Interesse();
		aplicarDados(interesse, request);
		interesse.setDataCadastro(LocalDate.now());
		if (interesse.getStatus() == null) {
			interesse.setStatus(StatusInteresse.PENDENTE);
		}

		return InteresseResponse.from(interesseRepository.save(interesse));
	}

	public InteresseResponse atualizar(String id, InteresseRequest request) {
		Interesse interesse = getEntity(id);
		aplicarDados(interesse, request);
		if (interesse.getStatus() == null) {
			interesse.setStatus(StatusInteresse.PENDENTE);
		}

		return InteresseResponse.from(interesseRepository.save(interesse));
	}

	public Interesse getEntity(String id) {
		return interesseRepository.findById(IdParser.parse(id))
				.orElseThrow(() -> new ResourceNotFoundException("Interesse não encontrado"));
	}

	private void aplicarDados(Interesse interesse, InteresseRequest request) {
		interesse.setCliente(clienteService.getEntity(request.clienteId()));
		interesse.setMarca(request.marca());
		interesse.setModelo(request.modelo());
		interesse.setAno(request.ano());
		interesse.setCor(defaultString(request.cor()));
		interesse.setValorMaximo(defaultString(request.valorMaximo()));
		interesse.setObservacoes(defaultString(request.observacoes()));
		if (request.status() != null) {
			interesse.setStatus(request.status());
		}
	}

	private String defaultString(String value) {
		return value != null ? value : "";
	}
}

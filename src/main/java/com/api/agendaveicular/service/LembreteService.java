package com.api.agendaveicular.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.agendaveicular.domain.entity.Lembrete;
import com.api.agendaveicular.domain.entity.Veiculo;
import com.api.agendaveicular.domain.enums.PrioridadeLembrete;
import com.api.agendaveicular.domain.enums.TipoLembrete;
import com.api.agendaveicular.dto.IdParser;
import com.api.agendaveicular.dto.lembrete.LembreteRequest;
import com.api.agendaveicular.dto.lembrete.LembreteResponse;
import com.api.agendaveicular.exception.ResourceNotFoundException;
import com.api.agendaveicular.repository.LembreteRepository;

@Service
@Transactional
public class LembreteService {

	private final LembreteRepository lembreteRepository;
	private final ClienteService clienteService;
	private final VeiculoService veiculoService;

	public LembreteService(
			LembreteRepository lembreteRepository,
			ClienteService clienteService,
			VeiculoService veiculoService) {
		this.lembreteRepository = lembreteRepository;
		this.clienteService = clienteService;
		this.veiculoService = veiculoService;
	}

	@Transactional(readOnly = true)
	public List<LembreteResponse> listar() {
		return lembreteRepository.findAll().stream()
				.map(LembreteResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public LembreteResponse buscarPorId(String id) {
		return LembreteResponse.from(getEntity(id));
	}

	public LembreteResponse criar(LembreteRequest request) {
		Lembrete lembrete = new Lembrete();
		aplicarDados(lembrete, request);
		lembrete.setConcluido(Boolean.TRUE.equals(request.concluido()));
		lembrete.setDataCriacao(LocalDate.now());

		return LembreteResponse.from(lembreteRepository.save(lembrete));
	}

	public LembreteResponse atualizar(String id, LembreteRequest request) {
		Lembrete lembrete = getEntity(id);
		aplicarDados(lembrete, request);
		if (request.concluido() != null) {
			lembrete.setConcluido(request.concluido());
		}

		return LembreteResponse.from(lembreteRepository.save(lembrete));
	}

	public LembreteResponse marcarConcluido(String id, boolean concluido) {
		Lembrete lembrete = getEntity(id);
		lembrete.setConcluido(concluido);
		return LembreteResponse.from(lembreteRepository.save(lembrete));
	}

	public void excluir(String id) {
		Lembrete lembrete = getEntity(id);
		lembreteRepository.delete(lembrete);
	}

	public Lembrete getEntity(String id) {
		return lembreteRepository.findById(IdParser.parse(id))
				.orElseThrow(() -> new ResourceNotFoundException("Lembrete não encontrado"));
	}

	private void aplicarDados(Lembrete lembrete, LembreteRequest request) {
		lembrete.setCliente(clienteService.getEntity(request.clienteId()));
		lembrete.setTitulo(request.titulo());
		lembrete.setDescricao(defaultString(request.descricao()));
		lembrete.setData(request.data());
		lembrete.setTipo(request.tipo() != null ? request.tipo() : TipoLembrete.CONTATO);
		lembrete.setPrioridade(request.prioridade() != null ? request.prioridade() : PrioridadeLembrete.MEDIA);
		lembrete.setVeiculo(resolverVeiculo(request.veiculoId()));
	}

	private Veiculo resolverVeiculo(String veiculoId) {
		if (veiculoId == null || veiculoId.isBlank()) {
			return null;
		}
		return veiculoService.getEntity(veiculoId);
	}

	private String defaultString(String value) {
		return value != null ? value : "";
	}
}

package com.api.agendaveicular.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.api.agendaveicular.domain.enums.StatusProposta;
import com.api.agendaveicular.dto.proposta.PropostaRequest;
import com.api.agendaveicular.dto.proposta.PropostaResponse;
import com.api.agendaveicular.service.PropostaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/propostas")
public class PropostaController {

	private final PropostaService propostaService;

	public PropostaController(PropostaService propostaService) {
		this.propostaService = propostaService;
	}

	@GetMapping
	public List<PropostaResponse> listar() {
		return propostaService.listar();
	}

	@GetMapping("/{id}")
	public PropostaResponse buscar(@PathVariable String id) {
		return propostaService.buscarPorId(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public PropostaResponse criar(@Valid @RequestBody PropostaRequest request) {
		return propostaService.criar(request);
	}

	@PutMapping("/{id}")
	public PropostaResponse atualizar(@PathVariable String id, @Valid @RequestBody PropostaRequest request) {
		return propostaService.atualizar(id, request);
	}

	@PatchMapping("/{id}/status")
	public PropostaResponse atualizarStatus(@PathVariable String id, @RequestBody StatusRequest request) {
		return propostaService.atualizarStatus(id, request.status());
	}

	public record StatusRequest(StatusProposta status) {
	}
}

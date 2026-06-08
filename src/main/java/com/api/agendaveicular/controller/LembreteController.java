package com.api.agendaveicular.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.api.agendaveicular.dto.lembrete.LembreteRequest;
import com.api.agendaveicular.dto.lembrete.LembreteResponse;
import com.api.agendaveicular.service.LembreteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/lembretes")
public class LembreteController {

	private final LembreteService lembreteService;

	public LembreteController(LembreteService lembreteService) {
		this.lembreteService = lembreteService;
	}

	@GetMapping
	public List<LembreteResponse> listar() {
		return lembreteService.listar();
	}

	@GetMapping("/{id}")
	public LembreteResponse buscar(@PathVariable String id) {
		return lembreteService.buscarPorId(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public LembreteResponse criar(@Valid @RequestBody LembreteRequest request) {
		return lembreteService.criar(request);
	}

	@PutMapping("/{id}")
	public LembreteResponse atualizar(@PathVariable String id, @Valid @RequestBody LembreteRequest request) {
		return lembreteService.atualizar(id, request);
	}

	@PatchMapping("/{id}/concluir")
	public LembreteResponse marcarConcluido(@PathVariable String id, @RequestBody ConcluirRequest request) {
		return lembreteService.marcarConcluido(id, request.concluido());
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void excluir(@PathVariable String id) {
		lembreteService.excluir(id);
	}

	public record ConcluirRequest(boolean concluido) {
	}
}

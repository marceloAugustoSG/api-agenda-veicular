package com.api.agendaveicular.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.api.agendaveicular.dto.interesse.InteresseRequest;
import com.api.agendaveicular.dto.interesse.InteresseResponse;
import com.api.agendaveicular.service.InteresseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/interesses")
public class InteresseController {

	private final InteresseService interesseService;

	public InteresseController(InteresseService interesseService) {
		this.interesseService = interesseService;
	}

	@GetMapping
	public List<InteresseResponse> listar() {
		return interesseService.listar();
	}

	@GetMapping("/{id}")
	public InteresseResponse buscar(@PathVariable String id) {
		return interesseService.buscarPorId(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public InteresseResponse criar(@Valid @RequestBody InteresseRequest request) {
		return interesseService.criar(request);
	}

	@PutMapping("/{id}")
	public InteresseResponse atualizar(@PathVariable String id, @Valid @RequestBody InteresseRequest request) {
		return interesseService.atualizar(id, request);
	}
}

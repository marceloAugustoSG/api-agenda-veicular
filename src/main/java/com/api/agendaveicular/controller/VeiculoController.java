package com.api.agendaveicular.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.api.agendaveicular.dto.veiculo.VeiculoRequest;
import com.api.agendaveicular.dto.veiculo.VeiculoResponse;
import com.api.agendaveicular.service.VeiculoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {

	private final VeiculoService veiculoService;

	public VeiculoController(VeiculoService veiculoService) {
		this.veiculoService = veiculoService;
	}

	@GetMapping
	public List<VeiculoResponse> listar() {
		return veiculoService.listar();
	}

	@GetMapping("/{id}")
	public VeiculoResponse buscar(@PathVariable String id) {
		return veiculoService.buscarPorId(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public VeiculoResponse criar(@Valid @RequestBody VeiculoRequest request) {
		return veiculoService.criar(request);
	}

	@PutMapping("/{id}")
	public VeiculoResponse atualizar(@PathVariable String id, @Valid @RequestBody VeiculoRequest request) {
		return veiculoService.atualizar(id, request);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void excluir(@PathVariable String id) {
		veiculoService.excluir(id);
	}
}

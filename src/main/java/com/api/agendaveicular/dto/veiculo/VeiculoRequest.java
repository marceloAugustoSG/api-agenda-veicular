package com.api.agendaveicular.dto.veiculo;

import com.api.agendaveicular.domain.enums.StatusVeiculo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VeiculoRequest(
		@NotBlank String marca,
		@NotBlank String modelo,
		@NotBlank String ano,
		@NotBlank String placa,
		String cor,
		String chassi,
		String valor,
		String combustivel,
		String quilometragem,
		@NotNull StatusVeiculo status) {
}

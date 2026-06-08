package com.api.agendaveicular.dto.interesse;

import com.api.agendaveicular.domain.enums.StatusInteresse;

import jakarta.validation.constraints.NotBlank;

public record InteresseRequest(
		@NotBlank String clienteId,
		@NotBlank String marca,
		@NotBlank String modelo,
		@NotBlank String ano,
		String cor,
		String valorMaximo,
		String observacoes,
		StatusInteresse status) {
}

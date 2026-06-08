package com.api.agendaveicular.dto.cliente;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequest(
		@NotBlank String nome,
		@NotBlank String telefone,
		String email,
		String cpf,
		String endereco,
		String observacoes,
		LocalDate dataCadastro) {
}

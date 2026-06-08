package com.api.agendaveicular.dto.proposta;

import java.time.LocalDate;

import com.api.agendaveicular.domain.enums.StatusProposta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PropostaRequest(
		@NotBlank String clienteId,
		@NotBlank String veiculoId,
		@NotBlank String valorVeiculo,
		String desconto,
		@NotBlank String formaPagamento,
		String entrada,
		String numeroParcelas,
		String valorParcela,
		@NotNull LocalDate validade,
		String observacoes,
		StatusProposta status) {
}

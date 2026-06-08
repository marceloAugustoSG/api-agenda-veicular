package com.api.agendaveicular.dto.lembrete;

import java.time.LocalDate;

import com.api.agendaveicular.domain.enums.PrioridadeLembrete;
import com.api.agendaveicular.domain.enums.TipoLembrete;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LembreteRequest(
		@NotBlank String clienteId,
		@NotBlank String titulo,
		String descricao,
		@NotNull LocalDate data,
		@NotNull TipoLembrete tipo,
		@NotNull PrioridadeLembrete prioridade,
		String veiculoId,
		String veiculoDescricao,
		Boolean concluido) {
}

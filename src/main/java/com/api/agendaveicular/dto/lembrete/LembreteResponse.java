package com.api.agendaveicular.dto.lembrete;

import com.api.agendaveicular.domain.entity.Lembrete;

public record LembreteResponse(
		String id,
		String clienteId,
		String clienteNome,
		String titulo,
		String descricao,
		String data,
		String tipo,
		String prioridade,
		String veiculoId,
		String veiculoDescricao,
		boolean concluido,
		String dataCriacao) {

	public static LembreteResponse from(Lembrete lembrete) {
		return new LembreteResponse(
				lembrete.getId().toString(),
				lembrete.getCliente().getId().toString(),
				lembrete.getCliente().getNome(),
				lembrete.getTitulo(),
				lembrete.getDescricao(),
				lembrete.getData().toString(),
				lembrete.getTipo().getValue(),
				lembrete.getPrioridade().getValue(),
				lembrete.getVeiculo() != null ? lembrete.getVeiculo().getId().toString() : null,
				lembrete.getVeiculo() != null ? lembrete.getVeiculo().getDescricao() : null,
				lembrete.isConcluido(),
				lembrete.getDataCriacao().toString());
	}
}

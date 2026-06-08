package com.api.agendaveicular.dto.interesse;

import com.api.agendaveicular.domain.entity.Interesse;

public record InteresseResponse(
		String id,
		String clienteId,
		String clienteNome,
		String clienteTelefone,
		String marca,
		String modelo,
		String ano,
		String cor,
		String valorMaximo,
		String observacoes,
		String dataCadastro,
		String status) {

	public static InteresseResponse from(Interesse interesse) {
		return new InteresseResponse(
				interesse.getId().toString(),
				interesse.getCliente().getId().toString(),
				interesse.getCliente().getNome(),
				interesse.getCliente().getTelefone(),
				interesse.getMarca(),
				interesse.getModelo(),
				interesse.getAno(),
				interesse.getCor(),
				interesse.getValorMaximo(),
				interesse.getObservacoes(),
				interesse.getDataCadastro().toString(),
				interesse.getStatus().getValue());
	}
}

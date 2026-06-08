package com.api.agendaveicular.dto.veiculo;

import com.api.agendaveicular.domain.entity.Veiculo;

public record VeiculoResponse(
		String id,
		String marca,
		String modelo,
		String ano,
		String placa,
		String cor,
		String chassi,
		String valor,
		String combustivel,
		String quilometragem,
		String status) {

	public static VeiculoResponse from(Veiculo veiculo) {
		return new VeiculoResponse(
				veiculo.getId().toString(),
				veiculo.getMarca(),
				veiculo.getModelo(),
				veiculo.getAno(),
				veiculo.getPlaca(),
				veiculo.getCor(),
				veiculo.getChassi(),
				veiculo.getValor(),
				veiculo.getCombustivel(),
				veiculo.getQuilometragem(),
				veiculo.getStatus().getValue());
	}
}

package com.api.agendaveicular.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusVeiculo {
	DISPONIVEL("disponivel"),
	RESERVADO("reservado"),
	VENDIDO("vendido"),
	MANUTENCAO("manutencao");

	private final String value;

	StatusVeiculo(String value) {
		this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}

	@JsonCreator
	public static StatusVeiculo fromValue(String value) {
		for (StatusVeiculo status : values()) {
			if (status.value.equalsIgnoreCase(value)) {
				return status;
			}
		}
		throw new IllegalArgumentException("Status de veículo inválido: " + value);
	}
}

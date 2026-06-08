package com.api.agendaveicular.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PrioridadeLembrete {
	BAIXA("baixa"),
	MEDIA("media"),
	ALTA("alta");

	private final String value;

	PrioridadeLembrete(String value) {
		this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}

	@JsonCreator
	public static PrioridadeLembrete fromValue(String value) {
		for (PrioridadeLembrete prioridade : values()) {
			if (prioridade.value.equalsIgnoreCase(value)) {
				return prioridade;
			}
		}
		throw new IllegalArgumentException("Prioridade de lembrete inválida: " + value);
	}
}

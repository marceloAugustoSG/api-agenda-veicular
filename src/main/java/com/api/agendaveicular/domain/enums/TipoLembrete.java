package com.api.agendaveicular.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoLembrete {
	CONTATO("contato"),
	FOLLOWUP("followup"),
	REUNIAO("reuniao"),
	OUTRO("outro");

	private final String value;

	TipoLembrete(String value) {
		this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}

	@JsonCreator
	public static TipoLembrete fromValue(String value) {
		for (TipoLembrete tipo : values()) {
			if (tipo.value.equalsIgnoreCase(value)) {
				return tipo;
			}
		}
		throw new IllegalArgumentException("Tipo de lembrete inválido: " + value);
	}
}

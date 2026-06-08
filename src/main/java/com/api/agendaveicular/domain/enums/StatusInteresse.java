package com.api.agendaveicular.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusInteresse {
	PENDENTE("pendente"),
	ATENDIDO("atendido"),
	CANCELADO("cancelado");

	private final String value;

	StatusInteresse(String value) {
		this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}

	@JsonCreator
	public static StatusInteresse fromValue(String value) {
		for (StatusInteresse status : values()) {
			if (status.value.equalsIgnoreCase(value)) {
				return status;
			}
		}
		throw new IllegalArgumentException("Status de interesse inválido: " + value);
	}
}

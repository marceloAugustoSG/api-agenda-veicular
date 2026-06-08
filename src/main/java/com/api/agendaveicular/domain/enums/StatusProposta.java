package com.api.agendaveicular.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum StatusProposta {
	PENDENTE("pendente"),
	ACEITA("aceita"),
	RECUSADA("recusada");

	private final String value;

	StatusProposta(String value) {
		this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}

	@JsonCreator
	public static StatusProposta fromValue(String value) {
		for (StatusProposta status : values()) {
			if (status.value.equalsIgnoreCase(value)) {
				return status;
			}
		}
		throw new IllegalArgumentException("Status de proposta inválido: " + value);
	}
}

package com.api.agendaveicular.dto;

import java.util.UUID;

public final class IdParser {

	private IdParser() {
	}

	public static UUID parse(String id) {
		try {
			return UUID.fromString(id);
		}
		catch (IllegalArgumentException ex) {
			throw new IllegalArgumentException("ID inválido: " + id);
		}
	}
}

package com.api.agendaveicular.dto.cliente;

import com.api.agendaveicular.domain.entity.Cliente;

public record ClienteResponse(
		String id,
		String nome,
		String telefone,
		String email,
		String cpf,
		String endereco,
		String observacoes,
		String dataCadastro) {

	public static ClienteResponse from(Cliente cliente) {
		return new ClienteResponse(
				cliente.getId().toString(),
				cliente.getNome(),
				cliente.getTelefone(),
				cliente.getEmail(),
				cliente.getCpf(),
				cliente.getEndereco(),
				cliente.getObservacoes(),
				cliente.getDataCadastro().toString());
	}
}

package com.api.agendaveicular.dto.proposta;

import com.api.agendaveicular.domain.entity.Proposta;

public record PropostaResponse(
		String id,
		String numero,
		String clienteId,
		String clienteNome,
		String clienteTelefone,
		String veiculoId,
		String veiculoDescricao,
		String valorVeiculo,
		String desconto,
		String valorFinal,
		String formaPagamento,
		String entrada,
		String numeroParcelas,
		String valorParcela,
		String parcelas,
		String validade,
		String observacoes,
		String status,
		String dataCriacao) {

	public static PropostaResponse from(Proposta proposta) {
		return new PropostaResponse(
				proposta.getId().toString(),
				proposta.getNumero(),
				proposta.getCliente().getId().toString(),
				proposta.getCliente().getNome(),
				proposta.getCliente().getTelefone(),
				proposta.getVeiculo().getId().toString(),
				proposta.getVeiculo().getDescricao(),
				proposta.getValorVeiculo(),
				proposta.getDesconto(),
				proposta.getValorFinal(),
				proposta.getFormaPagamento(),
				proposta.getEntrada(),
				proposta.getNumeroParcelas(),
				proposta.getValorParcela(),
				proposta.getParcelas(),
				proposta.getValidade().toString(),
				proposta.getObservacoes(),
				proposta.getStatus().getValue(),
				proposta.getDataCriacao().toString());
	}
}

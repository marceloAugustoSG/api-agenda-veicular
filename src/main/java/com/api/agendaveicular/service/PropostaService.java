package com.api.agendaveicular.service;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.agendaveicular.domain.entity.Proposta;
import com.api.agendaveicular.domain.enums.StatusProposta;
import com.api.agendaveicular.dto.IdParser;
import com.api.agendaveicular.dto.proposta.PropostaRequest;
import com.api.agendaveicular.dto.proposta.PropostaResponse;
import com.api.agendaveicular.exception.ResourceNotFoundException;
import com.api.agendaveicular.repository.PropostaRepository;

@Service
@Transactional
public class PropostaService {

	private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

	private final PropostaRepository propostaRepository;
	private final ClienteService clienteService;
	private final VeiculoService veiculoService;

	public PropostaService(
			PropostaRepository propostaRepository,
			ClienteService clienteService,
			VeiculoService veiculoService) {
		this.propostaRepository = propostaRepository;
		this.clienteService = clienteService;
		this.veiculoService = veiculoService;
	}

	@Transactional(readOnly = true)
	public List<PropostaResponse> listar() {
		return propostaRepository.findAll().stream()
				.map(PropostaResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public PropostaResponse buscarPorId(String id) {
		return PropostaResponse.from(getEntity(id));
	}

	public PropostaResponse criar(PropostaRequest request) {
		Proposta proposta = new Proposta();
		proposta.setNumero(gerarNumeroProposta());
		aplicarDados(proposta, request);
		proposta.setStatus(StatusProposta.PENDENTE);
		proposta.setDataCriacao(LocalDate.now());

		return PropostaResponse.from(propostaRepository.save(proposta));
	}

	public PropostaResponse atualizar(String id, PropostaRequest request) {
		Proposta proposta = getEntity(id);
		aplicarDados(proposta, request);
		if (request.status() != null) {
			proposta.setStatus(request.status());
		}

		return PropostaResponse.from(propostaRepository.save(proposta));
	}

	public PropostaResponse atualizarStatus(String id, StatusProposta status) {
		Proposta proposta = getEntity(id);
		proposta.setStatus(status);
		return PropostaResponse.from(propostaRepository.save(proposta));
	}

	public Proposta getEntity(String id) {
		return propostaRepository.findById(IdParser.parse(id))
				.orElseThrow(() -> new ResourceNotFoundException("Proposta não encontrada"));
	}

	private void aplicarDados(Proposta proposta, PropostaRequest request) {
		proposta.setCliente(clienteService.getEntity(request.clienteId()));
		proposta.setVeiculo(veiculoService.getEntity(request.veiculoId()));
		proposta.setValorVeiculo(request.valorVeiculo());
		proposta.setDesconto(defaultString(request.desconto(), "0"));
		proposta.setValorFinal(calcularValorFinal(request.valorVeiculo(), proposta.getDesconto()));
		proposta.setFormaPagamento(request.formaPagamento());
		proposta.setEntrada(defaultString(request.entrada(), "0"));
		proposta.setNumeroParcelas(defaultString(request.numeroParcelas(), ""));
		proposta.setValorParcela(defaultString(request.valorParcela(), ""));
		proposta.setParcelas(montarParcelas(
				request.formaPagamento(),
				proposta.getNumeroParcelas(),
				proposta.getValorParcela()));
		proposta.setValidade(request.validade());
		proposta.setObservacoes(defaultString(request.observacoes(), ""));
	}

	private String gerarNumeroProposta() {
		long total = propostaRepository.count() + 1;
		return "PROP-" + String.format("%03d", total);
	}

	private String calcularValorFinal(String valorVeiculo, String desconto) {
		double valor = parseDouble(valorVeiculo);
		double descontoValor = parseDouble(desconto);
		return String.valueOf(Math.max(0, valor - descontoValor));
	}

	private String montarParcelas(String formaPagamento, String numeroParcelas, String valorParcela) {
		if ("Financiamento".equalsIgnoreCase(formaPagamento)
				&& !numeroParcelas.isBlank()
				&& !valorParcela.isBlank()) {
			NumberFormat currency = NumberFormat.getCurrencyInstance(LOCALE_BR);
			return numeroParcelas + "x " + currency.format(parseDouble(valorParcela));
		}
		return "-";
	}

	private double parseDouble(String value) {
		if (value == null || value.isBlank()) {
			return 0;
		}
		return Double.parseDouble(value.replace(",", "."));
	}

	private String defaultString(String value, String fallback) {
		if (value == null || value.isBlank()) {
			return fallback;
		}
		return value;
	}
}

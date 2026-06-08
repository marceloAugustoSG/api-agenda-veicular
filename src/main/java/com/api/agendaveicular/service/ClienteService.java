package com.api.agendaveicular.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.agendaveicular.domain.entity.Cliente;
import com.api.agendaveicular.dto.IdParser;
import com.api.agendaveicular.dto.cliente.ClienteRequest;
import com.api.agendaveicular.dto.cliente.ClienteResponse;
import com.api.agendaveicular.exception.BusinessException;
import com.api.agendaveicular.exception.ResourceNotFoundException;
import com.api.agendaveicular.repository.ClienteRepository;

@Service
@Transactional
public class ClienteService {

	private final ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	@Transactional(readOnly = true)
	public List<ClienteResponse> listar() {
		return clienteRepository.findAll().stream()
				.map(ClienteResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public ClienteResponse buscarPorId(String id) {
		return ClienteResponse.from(getEntity(id));
	}

	public ClienteResponse criar(ClienteRequest request) {
		validarCpfUnico(request.cpf(), null);

		Cliente cliente = new Cliente();
		aplicarDados(cliente, request);
		if (cliente.getDataCadastro() == null) {
			cliente.setDataCadastro(LocalDate.now());
		}

		return ClienteResponse.from(clienteRepository.save(cliente));
	}

	public ClienteResponse atualizar(String id, ClienteRequest request) {
		Cliente cliente = getEntity(id);
		validarCpfUnico(request.cpf(), cliente.getId());

		aplicarDados(cliente, request);
		if (cliente.getDataCadastro() == null) {
			cliente.setDataCadastro(LocalDate.now());
		}

		return ClienteResponse.from(clienteRepository.save(cliente));
	}

	public void excluir(String id) {
		Cliente cliente = getEntity(id);
		clienteRepository.delete(cliente);
	}

	public Cliente getEntity(String id) {
		return clienteRepository.findById(IdParser.parse(id))
				.orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
	}

	private void aplicarDados(Cliente cliente, ClienteRequest request) {
		cliente.setNome(request.nome());
		cliente.setTelefone(request.telefone());
		cliente.setEmail(defaultString(request.email()));
		cliente.setCpf(blankToNull(request.cpf()));
		cliente.setEndereco(defaultString(request.endereco()));
		cliente.setObservacoes(defaultString(request.observacoes()));
		if (request.dataCadastro() != null) {
			cliente.setDataCadastro(request.dataCadastro());
		}
	}

	private void validarCpfUnico(String cpf, java.util.UUID idAtual) {
		if (cpf == null || cpf.isBlank()) {
			return;
		}
		if (idAtual == null) {
			clienteRepository.findByCpf(cpf).ifPresent(c -> {
				throw new BusinessException("Já existe um cliente cadastrado com este CPF");
			});
			return;
		}
		if (clienteRepository.existsByCpfAndIdNot(cpf, idAtual)) {
			throw new BusinessException("Já existe um cliente cadastrado com este CPF");
		}
	}

	private String defaultString(String value) {
		return value != null ? value : "";
	}

	private String blankToNull(String value) {
		return value == null || value.isBlank() ? null : value;
	}
}

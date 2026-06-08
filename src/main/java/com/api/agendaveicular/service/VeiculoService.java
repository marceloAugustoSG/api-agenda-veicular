package com.api.agendaveicular.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.agendaveicular.domain.entity.Veiculo;
import com.api.agendaveicular.domain.enums.StatusVeiculo;
import com.api.agendaveicular.dto.IdParser;
import com.api.agendaveicular.dto.veiculo.VeiculoRequest;
import com.api.agendaveicular.dto.veiculo.VeiculoResponse;
import com.api.agendaveicular.exception.BusinessException;
import com.api.agendaveicular.exception.ResourceNotFoundException;
import com.api.agendaveicular.repository.VeiculoRepository;

@Service
@Transactional
public class VeiculoService {

	private final VeiculoRepository veiculoRepository;

	public VeiculoService(VeiculoRepository veiculoRepository) {
		this.veiculoRepository = veiculoRepository;
	}

	@Transactional(readOnly = true)
	public List<VeiculoResponse> listar() {
		return veiculoRepository.findAll().stream()
				.map(VeiculoResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public VeiculoResponse buscarPorId(String id) {
		return VeiculoResponse.from(getEntity(id));
	}

	public VeiculoResponse criar(VeiculoRequest request) {
		validarPlacaUnica(request.placa(), null);

		Veiculo veiculo = new Veiculo();
		aplicarDados(veiculo, request);

		return VeiculoResponse.from(veiculoRepository.save(veiculo));
	}

	public VeiculoResponse atualizar(String id, VeiculoRequest request) {
		Veiculo veiculo = getEntity(id);
		validarPlacaUnica(request.placa(), veiculo.getId());

		aplicarDados(veiculo, request);

		return VeiculoResponse.from(veiculoRepository.save(veiculo));
	}

	public void excluir(String id) {
		Veiculo veiculo = getEntity(id);
		veiculoRepository.delete(veiculo);
	}

	public Veiculo getEntity(String id) {
		return veiculoRepository.findById(IdParser.parse(id))
				.orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado"));
	}

	private void aplicarDados(Veiculo veiculo, VeiculoRequest request) {
		veiculo.setMarca(request.marca());
		veiculo.setModelo(request.modelo());
		veiculo.setAno(request.ano());
		veiculo.setPlaca(request.placa());
		veiculo.setCor(defaultString(request.cor()));
		veiculo.setChassi(defaultString(request.chassi()));
		veiculo.setValor(defaultString(request.valor()));
		veiculo.setCombustivel(defaultString(request.combustivel()));
		veiculo.setQuilometragem(defaultString(request.quilometragem()));
		veiculo.setStatus(request.status() != null ? request.status() : StatusVeiculo.DISPONIVEL);
	}

	private void validarPlacaUnica(String placa, java.util.UUID idAtual) {
		if (idAtual == null) {
			veiculoRepository.findByPlacaIgnoreCase(placa).ifPresent(v -> {
				throw new BusinessException("Já existe um veículo cadastrado com esta placa");
			});
			return;
		}
		if (veiculoRepository.existsByPlacaIgnoreCaseAndIdNot(placa, idAtual)) {
			throw new BusinessException("Já existe um veículo cadastrado com esta placa");
		}
	}

	private String defaultString(String value) {
		return value != null ? value : "";
	}
}

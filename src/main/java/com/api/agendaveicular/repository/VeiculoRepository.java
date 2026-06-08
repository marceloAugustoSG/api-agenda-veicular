package com.api.agendaveicular.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.agendaveicular.domain.entity.Veiculo;
import com.api.agendaveicular.domain.enums.StatusVeiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, UUID> {

	Optional<Veiculo> findByPlacaIgnoreCase(String placa);

	boolean existsByPlacaIgnoreCaseAndIdNot(String placa, UUID id);

	long countByStatus(StatusVeiculo status);
}

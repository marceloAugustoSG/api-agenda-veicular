package com.api.agendaveicular.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.agendaveicular.domain.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, UUID> {

	Optional<Cliente> findByCpf(String cpf);

	boolean existsByCpfAndIdNot(String cpf, UUID id);
}

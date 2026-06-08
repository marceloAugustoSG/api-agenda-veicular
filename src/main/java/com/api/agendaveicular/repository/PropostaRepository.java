package com.api.agendaveicular.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.agendaveicular.domain.entity.Proposta;

public interface PropostaRepository extends JpaRepository<Proposta, UUID> {

	long count();
}

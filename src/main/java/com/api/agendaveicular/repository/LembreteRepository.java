package com.api.agendaveicular.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.agendaveicular.domain.entity.Lembrete;

public interface LembreteRepository extends JpaRepository<Lembrete, UUID> {
}

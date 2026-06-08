package com.api.agendaveicular.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.agendaveicular.domain.entity.Interesse;

public interface InteresseRepository extends JpaRepository<Interesse, UUID> {
}

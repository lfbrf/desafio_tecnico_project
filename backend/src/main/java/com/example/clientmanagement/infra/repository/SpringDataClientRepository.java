package com.example.clientmanagement.infra.repository;

import com.example.clientmanagement.infra.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataClientRepository extends JpaRepository<ClientEntity, UUID> {
    boolean existsByEmail(String email);
}

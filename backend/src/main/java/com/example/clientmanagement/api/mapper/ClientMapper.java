package com.example.clientmanagement.api.mapper;

import com.example.clientmanagement.api.dto.ClientDto;
import com.example.clientmanagement.api.dto.CreateClientDto;
import com.example.clientmanagement.domain.Client;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ClientMapper {
    public Client toDomain(CreateClientDto dto) {
        return new Client(null, dto.getName(), dto.getEmail(), dto.getBirthDate(), dto.getDocument());
    }

    public ClientDto toDto(Client c) {
        ClientDto dto = new ClientDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setEmail(c.getEmail());
        dto.setBirthDate(c.getBirthDate());
        dto.setDocument(c.getDocument());
        return dto;
    }
}

package com.example.clientmanagement.api;

import com.example.clientmanagement.api.dto.ClientDto;
import com.example.clientmanagement.api.dto.CreateClientDto;
import com.example.clientmanagement.api.mapper.ClientMapper;
import com.example.clientmanagement.application.ClientService;
import com.example.clientmanagement.domain.Client;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "clients")
public class ClientController {
    private final ClientService service;
    private final ClientMapper mapper;

    public ClientController(ClientService service, ClientMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    @Operation(summary = "Criar cliente")
    public ResponseEntity<ClientDto> create(@Valid @RequestBody CreateClientDto dto) {
        Client domain = mapper.toDomain(dto);
        Client saved = service.createClient(domain);
        return ResponseEntity.status(201).body(mapper.toDto(saved));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cliente")
    public ResponseEntity<ClientDto> update(@PathVariable UUID id, @Valid @RequestBody CreateClientDto dto) {
        Client domain = mapper.toDomain(dto);
        Client updated = service.updateClient(id, domain);
        return ResponseEntity.ok(mapper.toDto(updated));
    }

    @GetMapping
    @Operation(summary = "Listar clientes")
    public List<ClientDto> list() {
        return service.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cliente por id")
    public ResponseEntity<ClientDto> get(@PathVariable UUID id) {
        return service.findById(id).map(c -> ResponseEntity.ok(mapper.toDto(c)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover cliente")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

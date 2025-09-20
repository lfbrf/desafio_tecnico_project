package com.example.clientmanagement.infra.adapter;

import com.example.clientmanagement.domain.Client;
import com.example.clientmanagement.domain.ClientRepository;
import com.example.clientmanagement.infra.entity.ClientEntity;
import com.example.clientmanagement.infra.repository.SpringDataClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class ClientRepositoryAdapter implements ClientRepository {
    private final SpringDataClientRepository repo;

    public ClientRepositoryAdapter(SpringDataClientRepository repo) { this.repo = repo; }

    @Override
    public Client save(Client client) {
        ClientEntity e = toEntity(client);
        if (e.getId() == null) e.setId(UUID.randomUUID());
        ClientEntity saved = repo.save(e);
        return toDomain(saved);
    }

    @Override
    public Optional<Client> findById(UUID id) {
        return repo.findById(id).map(this::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return repo.findAll().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public void deleteById(UUID id) { repo.deleteById(id); }

    @Override
    public boolean existsByEmail(String email) { return repo.existsByEmail(email); }

    private Client toDomain(ClientEntity e) {
        return new Client(e.getId(), e.getName(), e.getEmail(), e.getBirthDate(), e.getDocument());
    }

    private ClientEntity toEntity(Client c) {
        ClientEntity e = new ClientEntity();
        e.setId(c.getId());
        e.setName(c.getName());
        e.setEmail(c.getEmail());
        e.setBirthDate(c.getBirthDate());
        e.setDocument(c.getDocument());
        return e;
    }
}

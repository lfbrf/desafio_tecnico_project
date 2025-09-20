package com.example.clientmanagement.application;

import com.example.clientmanagement.domain.Client;
import com.example.clientmanagement.domain.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {
    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    public Client createClient(Client client) {
        if (repository.existsByEmail(client.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        return repository.save(client);
    }

    public Optional<Client> findById(UUID id) { return repository.findById(id); }
    public List<Client> findAll() { return repository.findAll(); }
    public void delete(UUID id) { repository.deleteById(id); }

    public Client updateClient(UUID id, Client client) {
        // ensure exists
        if (repository.findById(id).isEmpty()) {
            throw new java.util.NoSuchElementException("Cliente nao encontrado");
        }
        // create a new client with the provided id to update
        Client toSave = new Client(id, client.getName(), client.getEmail(), client.getBirthDate(), client.getDocument());
        return repository.save(toSave);
    }
}


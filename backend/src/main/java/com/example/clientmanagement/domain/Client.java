package com.example.clientmanagement.domain;

import java.time.LocalDate;
import java.util.UUID;

public final class Client {
    private final UUID id;
    private final String name;
    private final String email;
    private final LocalDate birthDate;
    private final String document;

    public Client(UUID id, String name, String email, LocalDate birthDate, String document) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.document = document;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getDocument() { return document; }
}

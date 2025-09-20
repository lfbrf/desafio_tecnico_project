package com.example.clientmanagement.api.dto;

import java.time.LocalDate;
import java.util.UUID;

public class ClientDto {
    private UUID id;
    private String name;
    private String email;
    private LocalDate birthDate;
    private String document;

    public ClientDto() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
}

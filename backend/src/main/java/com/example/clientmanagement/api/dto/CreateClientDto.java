package com.example.clientmanagement.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class CreateClientDto {
    @NotBlank
    private String name;
    @Email @NotBlank
    private String email;
    @NotNull
    private LocalDate birthDate;
    @NotBlank
    private String document;

    public CreateClientDto() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
}

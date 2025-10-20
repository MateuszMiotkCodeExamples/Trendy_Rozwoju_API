package com.example.common.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Klasa domenowa reprezentująca użytkownika.
 * Jest to prosty POJO (Plain Old Java Object) używany we wszystkich modułach.
 */
public class User {

    @JsonProperty("id")
    private Long id;

    @NotBlank(message = "Nazwa użytkownika nie może być pusta")
    @Size(min = 2, max = 50, message = "Nazwa użytkownika musi mieć od 2 do 50 znaków")
    @JsonProperty("name")
    private String name;

    @NotBlank(message = "Email nie może być pusty")
    @Email(message = "Email musi być poprawny")
    @JsonProperty("email")
    private String email;

    @JsonProperty("role")
    private String role;

    // Konstruktor domyślny wymagany przez Spring i Jackson
    public User() {
    }

    // Konstruktor z parametrami dla wygody
    public User(Long id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Gettery i settery

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}


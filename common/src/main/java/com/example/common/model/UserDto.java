package com.example.common.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object dla tworzenia nowego użytkownika.
 * Używany w requestach POST do API.
 */
public class UserDto {

    @NotBlank(message = "Nazwa użytkownika nie może być pusta")
    private String name;

    @NotBlank(message = "Email nie może być pusty")
    @Email(message = "Email musi być poprawny")
    private String email;

    private String role;

    public UserDto() {
    }

    public UserDto(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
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
}


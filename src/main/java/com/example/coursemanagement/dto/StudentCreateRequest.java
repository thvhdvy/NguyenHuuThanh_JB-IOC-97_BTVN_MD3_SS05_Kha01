package com.example.coursemanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class StudentCreateRequest {
    @NotNull
    private String name;

    @NotNull
    @Email
    private String email;

    public StudentCreateRequest() {
    }

    public StudentCreateRequest(String name, String email) {
        this.name = name;
        this.email = email;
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
}

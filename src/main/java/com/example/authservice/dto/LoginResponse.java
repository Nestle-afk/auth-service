package com.example.authservice.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class LoginResponse {
    private final String token;

    public LoginResponse(String token) {
        this.token = token;
    }
}

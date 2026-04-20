package com.group11.edu.controller.auth.dto;

public record LoginResponse(String token, String username, String role) {
}

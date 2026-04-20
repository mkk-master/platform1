package com.group11.edu.entity;

public record User(Long id, String username, String passwordHash, String role) {
}

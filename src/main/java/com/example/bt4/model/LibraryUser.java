package com.example.bt4.model;

import java.util.Set;

public record LibraryUser(String username, String passwordHash, Set<String> roles) {
}

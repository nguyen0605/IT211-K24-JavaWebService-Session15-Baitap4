package com.example.bt4.repository;

import com.example.bt4.model.LibraryUser;
import java.util.Optional;

public interface LibraryUserRepository {
    Optional<LibraryUser> findByUsername(String username);
}

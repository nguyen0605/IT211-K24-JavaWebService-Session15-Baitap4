package com.example.bt4.repository;

import com.example.bt4.model.LibraryUser;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryLibraryUserRepository implements LibraryUserRepository {

    private final Map<String, LibraryUser> users = Map.of(
            "reader", new LibraryUser(
                    "reader",
                    "$2a$10$u0A1n4wvsv2Y7gToYtL6i.7VcRbP5t6dv3Vv4Y20N6l0e6QF6UV8e",
                    Set.of("USER")
            ),
            "librarian", new LibraryUser(
                    "librarian",
                    "$2a$10$M4mUq4Qy6w0l5DOBW6TS9Om0tqA0RduCMsZ/HXXIQK5vCk1vZ1tcW",
                    Set.of("LIBRARIAN", "USER")
            )
    );

    @Override
    public Optional<LibraryUser> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}

package mx.edu.tecdesoftware.GastroLink.domain.repository;

import mx.edu.tecdesoftware.GastroLink.domain.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> getByEmail(String email);
}

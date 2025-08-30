package co.com.prueba.model.user.gateways;

import co.com.prueba.model.user.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByEmail(String email);

    User save(User user);
}

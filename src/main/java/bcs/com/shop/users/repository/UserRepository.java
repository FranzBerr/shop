package bcs.com.shop.users.repository;

import bcs.com.shop.users.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // Optional: später erweiterbar
    // Optional<User> findByEmail(String email);
    // boolean existsByEmail(String email);
}

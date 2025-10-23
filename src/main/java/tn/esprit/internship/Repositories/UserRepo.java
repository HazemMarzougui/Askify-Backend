package tn.esprit.internship.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.internship.Entities.User;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByEmail(String email);
    boolean existsByEmail(String email);
}

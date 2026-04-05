package com.example.task_manager;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // <--- ADD THIS IMPORT

public interface UserRepository extends JpaRepository<User, Long> {
    // Change "User" to "Optional<User>"
    Optional<User> findByUsername(String username);
}
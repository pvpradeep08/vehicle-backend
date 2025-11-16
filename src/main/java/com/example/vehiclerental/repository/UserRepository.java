package com.example.vehiclerental.repository;

import com.example.vehiclerental.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 🔹 Check if a user already exists by email (for signup validation)
    boolean existsByEmail(String email);

    // 🔹 Check if a phone number is already registered
    boolean existsByPhone(String phone);

    // 🔹 Find user by email (for login or profile fetch)
    Optional<User> findByEmail(String email);

    // 🔹 Optional: find user by phone number
    Optional<User> findByPhone(String phone);
}

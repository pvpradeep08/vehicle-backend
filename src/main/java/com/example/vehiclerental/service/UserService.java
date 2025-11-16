package com.example.vehiclerental.service;

import com.example.vehiclerental.model.User;
import com.example.vehiclerental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 🔹 Register a new user
    public String registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered!";
        }

        if (user.getPhone().trim().length() < 10) {
            return "Phone number must be 10 digits";
        }

        if (userRepository.existsByPhone(user.getPhone())) {
            return "Phone number already registered!";
        }

        // In real apps: hash password before saving
        userRepository.save(user);
        return "User registered successfully!";
    }

    // 🔹 Login (validate email and password)
    public User loginUser(String email, String password) {
        // Trim inputs to remove accidental spaces
        String trimmedEmail = email.trim();
        String trimmedPassword = password.trim();

        Optional<User> optionalUser = userRepository.findByEmail(trimmedEmail);

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found!");
        }

        User user = optionalUser.get();

        // Compare passwords after trimming
        if (!user.getPassword().trim().equals(trimmedPassword)) {
            throw new RuntimeException("Invalid password!");
        }

        return user;
    }


    // 🔹 Get user by email
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // 🔹 Get user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // 🔹 Update user details
    public String updateUser(Long id, User updatedUser) {
        Optional<User> existingUserOpt = userRepository.findById(id);

        if (existingUserOpt.isEmpty()) {
            return "User not found!";
        }

        User existingUser = existingUserOpt.get();
        existingUser.setName(updatedUser.getName());
        existingUser.setPhone(updatedUser.getPhone());
        existingUser.setPassword(updatedUser.getPassword());
        userRepository.save(existingUser);

        return "User details updated successfully!";
    }
}

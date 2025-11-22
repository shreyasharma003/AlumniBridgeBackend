package com.alumnibridge.service;

import com.alumnibridge.entity.User;
import com.alumnibridge.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 🔹 Get all users (admin / testing)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 🔹 SIGNUP — Encrypt password and save
    public User addUser(User user) {
        List<User> existingUsers = userRepository.findByEmail(user.getEmail());
        if (!existingUsers.isEmpty()) {
            throw new RuntimeException("Email already exists!");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // 🔹 LOGIN — check email + encrypted password
    public User loginUser(String email, String password) {
        List<User> users = userRepository.findByEmail(email);

        if (!users.isEmpty()) {
            User user = users.get(0);
            if (passwordEncoder.matches(password, user.getPassword())) {
                return user;
            }
        }
        return null;
    }

    // 🔹 Get single user by id (for profile)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // 🔹 Update profile (except password & email)
    public User updateUserProfile(Long id, User updated) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        // Basic
        existing.setName(updated.getName());
        // email & role generally fix hote hain, isliye change nahi kar rahe
        // existing.setEmail(updated.getEmail());
        // existing.setRole(updated.getRole());

        // Alumni fields
        existing.setBatchYear(updated.getBatchYear());
        existing.setCourse(updated.getCourse());
        existing.setCompany(updated.getCompany());
        existing.setJobTitle(updated.getJobTitle());
        existing.setSkills(updated.getSkills());
        existing.setLinkedinUrl(updated.getLinkedinUrl());
        existing.setBio(updated.getBio());
        existing.setLocation(updated.getLocation());
        existing.setProfileImageUrl(updated.getProfileImageUrl());
        existing.setResumeUrl(updated.getResumeUrl());

        return userRepository.save(existing);
    }

    // 🔹 Change password (with current password check)
    public void changePassword(Long id, String currentPassword, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}

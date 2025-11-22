package com.alumnibridge.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Role is required")
    private String role;   // e.g. "student", "alumni"

    // 🔹 Alumni profile details
    private Integer batchYear;
    private String course;
    private String company;
    private String jobTitle;
    private String skills;          // e.g. "Java, Spring, SQL"
    private String linkedinUrl;

    @Column(length = 1000)
    private String bio;

    private String location;
    private String profileImageUrl; // (future: URL to stored image)
    private String resumeUrl;       // (future: URL to resume file)
}

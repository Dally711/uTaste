package com.example.uTaste.model;

import com.example.uTaste.util.Role;
import java.time.LocalDateTime;

public class User {
    private String firstName;  // optionnel, modifiable
    private String lastName;   // optionnel, modifiable
    private String email;      // obligatoire, modifiable, unique ; sert également d’identifiant d’authentification
    private String password;   // obligatoire, modifiable
    private Role role;         // désigne le rôle
    private LocalDateTime creationDate;     // non modifiable et mise à jour automatiquement
    private LocalDateTime modificationDate; // non modifiable et mise à jour automatiquement

    public User(String firstName, String lastName, String email, String password, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.creationDate = LocalDateTime.now();
        this.modificationDate = LocalDateTime.now();
    }

    // --- Getters ---
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    public LocalDateTime getCreationDate() { return creationDate; }
    public LocalDateTime getModificationDate() { return modificationDate; }

    // --- Setters ---
    public void setPassword(String newPassword) {
        this.password = newPassword;
        this.modificationDate = LocalDateTime.now();
    }

    public void setEmail(String email) {
        this.email = email;
        this.modificationDate = LocalDateTime.now();
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
        this.modificationDate = LocalDateTime.now();
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
        this.modificationDate = LocalDateTime.now();
    }

    // Explicit setter for modification date (to be used in UserManager if needed)
    public void setModificationDate(LocalDateTime modificationDate) {
        this.modificationDate = modificationDate;
    }

    public String getFullName() {
        return (firstName + " " + lastName).trim();
    }
}

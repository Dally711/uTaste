
package com.example.uTaste.model;

import com.uottawa.utaste.util.Role;
import java.time.LocalDateTime;

public class User {
    private String firstName;  //optionnel, modifiable
    private String lastName;  //optionnel, modifiable
    private String email;  //obligatoire, modifiable, unique ; sert également d’identifiant d’authentification
    private String password;  //obligatoire, modifiable
    private Role role; //designe le role
    private LocalDateTime creationDate;  //non modifiable et mise à jour automatiquement
    private LocalDateTime modificationDate;  //non modifiable et mise à jour automatiquement

    public User(String firstName, String lastName, String email, String password, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.creationDate = LocalDateTime.now();
        this.modificationDate = LocalDateTime.now();
    }

    //Getters
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    public void setPassword(String newPassword) {
        this.password = newPassword;
        this.modificationDate = LocalDateTime.now();
    }

    public String getFullName() {
        return (firstName + " " + lastName).trim();
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}

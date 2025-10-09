
package com.example.uTaste;

import java.text.SimpleDataFormat;
import java.util.Date;
import java.util.Locale;

public class User{
    private String firstName;  //optionnel, modifiable
    private String lastName;  //optionnel, modifiable
    private String email;  //obligatoire, modifiable, unique ; sert également d’identifiant d’authentification
    private String password; //obligatoire, modifiable
    private String role; //

    private final String createdAt; //non modifiable et mise à jour automatiquement
    private String modifiedAt;  //non modifiable et mise à jour automatiquement

    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyy-MM-dd HH:mm:ss", Locale.getDefault());

    public User(String email, String password, String role){
        this.email = email;
        this.password = password;
        this.role = role;
        this.firstName = "";
        this.lastName = "";
        String now = SDF.format(new Date());
        this.createdAt = now;
        this.modifiedAt = now;
    }

    //Getters
    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName}
    public String getEmail(){return email}
    public String getPassword(){return password}
    public String getRole(){return role}
    public String getCreatedAt(){return createdAt}
    public String getModifiedAt(){return modifiedAt}

    //Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
        touchModified();
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
        touchModified();
    }

    //Le changement d'email est effectué par UserManager (because key changes)
    void setEmailInternal(String email) {
        this.email = email;
        touchModified();
    }

    public void setPassword(String password) {
        this.password = password;
        touchModified();
    }

    public void setRole(String role) {
        this.role = role;
        touchModified();
    }

    private void touchModified() {
        this.modifiedAt = SDF.format(new Date());

}
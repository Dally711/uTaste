
package com.example.uTaste;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Keys: email --> User


public class UserManager{
    private final Map<String, User> users = new HashMap<>();
    //Génération de comptes par défaut
    public Useranager(){
        registerUser("admin@utaste.ca", "admin123", "Administrator");  //Pour le "administrator"
        registerUser("chef@utaste.ca", "chef123", "Chef");  //Pour le chef
    }
}
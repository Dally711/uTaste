
package com.example.uTaste.model;

import com.example.uTaste.util.Role;
import java.util.ArrayList;

public class UserManager {
    private static ArrayList<User> users = new ArrayList<>();

    static {
        users.add(new User("Admin", "", "admin@utaste.com", "admin-pwd", Role.ADMINISTRATOR));
        users.add(new User("Chef", "", "chef@utaste.com", "chef-pwd", Role.CHEF));
    }

    public static User authenticate(String email, String password) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password))
                return u;
        }
        return null;
    }

    public static boolean addUser(User user) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(user.getEmail())) return false;
        }
        users.add(user);
        return true;
    }

    public static boolean addWaiter(String firstName, String lastName, String email, String password) {
        return addUser(new User(firstName, lastName, email, password, Role.WAITER));
    }

    public static boolean removeUser(String email) {
        return users.removeIf(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public static boolean updateUser(String oldEmail, String newFirstName, String newLastName, String newEmail, String newPassword) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(oldEmail)) {
                // Vérifie si le nouvel email existe déjà pour un autre utilisateur
                for (User other : users) {
                    if (!other.getEmail().equalsIgnoreCase(oldEmail) && other.getEmail().equalsIgnoreCase(newEmail)) {
                        return false; // email déjà utilisé par un autre
                    }
                }

                // Mise à jour des infos
                u.setFirstName(newFirstName);
                u.setLastName(newLastName);
                u.setEmail(newEmail);
                u.setPassword(newPassword);
                u.setModificationDate(java.time.LocalDateTime.now());
                return true;
            }
        }
        return false; // utilisateur non trouvé
    }

    public static boolean changePassword(String email, String newPassword) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                u.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }
}

package com.example.uTaste.model;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.uTaste.util.DatabaseHelper;
import com.example.uTaste.util.Role;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class UserManager {

    // Liste en mémoire utilisée au lancement de l'application
    private static ArrayList<User> users = new ArrayList<>();

    // Default Users (Admin and Chef for first launch)
    static {
        users.add(new User("Admin", "", "admin@utaste.com", "admin-pwd", Role.ADMINISTRATOR));
        users.add(new User("Chef", "", "chef@utaste.com", "chef-pwd", Role.CHEF));
    }

    // Authenticate user (now checks both database and local list)
    public static User authenticate(Context context, String email, String password) {
        // Try from database first
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT firstName, lastName, email, password, role FROM users WHERE email = ? AND password = ?",
                new String[]{email, password}
        );

        User user = null;

        if (cursor.moveToFirst()) {
            String firstName = cursor.getString(cursor.getColumnIndexOrThrow("firstName"));
            String lastName = cursor.getString(cursor.getColumnIndexOrThrow("lastName"));
            String role = cursor.getString(cursor.getColumnIndexOrThrow("role"));

            Role userRole;
            try {
                userRole = Role.valueOf(role.toUpperCase());
            } catch (IllegalArgumentException e) {
                userRole = Role.WAITER;
            }

            user = new User(firstName, lastName, email, password, userRole);
        }

        cursor.close();
        db.close();

        // If not found in DB, check the local static list
        if (user == null) {
            for (User u : users) {
                if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                    user = u;
                    break;
                }
            }
        }

        return user;
    }

    //Email refusé s'il ne contient pas "@utaste.com"
    public static boolean isValidEmail(String email) {
        return email != null &&
                email.toLowerCase().endsWith("@utaste.com");
    }

    //Mot de passe doit être 8 digits minimum
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 8;
    }


    // Add new user to the local list
    public static boolean addUser(User user) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(user.getEmail())) return false;
        }
        users.add(user);
        return true;
    }

    // Add a waiter
    public static boolean addWaiter(String firstName, String lastName, String email, String password) {
        return addUser(new User(firstName, lastName, email, password, Role.WAITER));
    }

    // Remove a user locally
    public static boolean removeUser(String email) {
        return users.removeIf(u -> u.getEmail().equalsIgnoreCase(email));
    }

    // Update a user's information locally
    public static boolean updateUser(String oldEmail, String newFirstName, String newLastName, String newEmail, String newPassword) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(oldEmail)) {
                // Check if new email already exists for another user
                for (User other : users) {
                    if (!other.getEmail().equalsIgnoreCase(oldEmail) && other.getEmail().equalsIgnoreCase(newEmail)) {
                        return false;
                    }
                }

                // Apply modifications
                u.setFirstName(newFirstName);
                u.setLastName(newLastName);
                u.setEmail(newEmail);
                u.setPassword(newPassword);
                u.setModificationDate(LocalDateTime.now());
                return true;
            }
        }
        return false;
    }

    // Change a user's password locally
    public static boolean changePassword(String email, String newPassword) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                u.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }

    // Return in-memory users
    public static ArrayList<User> getUsers() {
        return users;
    }

    // Retrieve all users from SQLite Database
    public static ArrayList<User> getAllUsersFromDB(Context context) {
        ArrayList<User> dbUsers = new ArrayList<>();
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT firstName, lastName, email, password, role FROM users", null);
            if (cursor.moveToFirst()) {
                do {
                    String firstName = cursor.getString(cursor.getColumnIndexOrThrow("firstName"));
                    String lastName = cursor.getString(cursor.getColumnIndexOrThrow("lastName"));
                    String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
                    String password = cursor.getString(cursor.getColumnIndexOrThrow("password"));
                    String role = cursor.getString(cursor.getColumnIndexOrThrow("role"));

                    // Convert role text to enum safely
                    Role userRole;
                    try {
                        userRole = Role.valueOf(role.toUpperCase());
                    } catch (IllegalArgumentException e) {
                        userRole = Role.WAITER; // Default fallback
                    }

                    dbUsers.add(new User(firstName, lastName, email, password, userRole));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return dbUsers;
    }
}

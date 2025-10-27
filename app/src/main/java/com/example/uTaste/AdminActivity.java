package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import android.widget.LinearLayout;

import com.example.uTaste.model.User;
import com.example.uTaste.model.UserManager;
import com.example.uTaste.util.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class AdminActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        dbHelper = new DatabaseHelper(this);

        // Logout
        Button logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        // Add waiter
        Button addWaiterButton = findViewById(R.id.addWaiterButton);
        addWaiterButton.setOnClickListener(v -> startActivity(new Intent(this, AddWaiterActivity.class)));

        // Update waiter
        Button updateWaiterButton = findViewById(R.id.updateWaiterButton);
        updateWaiterButton.setOnClickListener(v -> startActivity(new Intent(this, UpdateWaiterActivity.class)));

        // Remove waiter
        Button removeWaiterButton = findViewById(R.id.removeWaiterButton);
        removeWaiterButton.setOnClickListener(v -> startActivity(new Intent(this, RemoveWaiterActivity.class)));

        // Reset Database
        Button resetDbButton = findViewById(R.id.resetDbButton);
        resetDbButton.setOnClickListener(v -> showResetDatabaseDialog());

        // Reset Password (default123)
        Button resetPwdButton = findViewById(R.id.resetPwdButton);
        resetPwdButton.setOnClickListener(v -> showResetPasswordDialog());

        // Manage Users
        Button manageUsersButton = findViewById(R.id.manageUsersButton);
        manageUsersButton.setOnClickListener(v -> showUserListDialog());
    }

    // Reset database confirmation
    private void showResetDatabaseDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Reset Database")
                .setMessage("Are you sure you want to reset all recipes, ingredients, and non-admin users?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    SQLiteDatabase db = dbHelper.getWritableDatabase();
                    dbHelper.partialReset(db);
                    Toast.makeText(this, "Database reset successfully!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Password reset (enter email only and sets to default123)
    private void showResetPasswordDialog() {
        final String DEFAULT_PASSWORD = "default123";

        // Create input field programmatically
        EditText emailInput = new EditText(this);
        emailInput.setHint("Enter user email");

        LinearLayout layout = new LinearLayout(this);
        layout.setPadding(50, 40, 50, 10);
        layout.addView(emailInput);

        new AlertDialog.Builder(this)
                .setTitle("Reset Password")
                .setMessage("The password will be reset to '" + DEFAULT_PASSWORD + "'.")
                .setView(layout)
                .setPositiveButton("Reset", (dialog, which) -> {
                    String email = emailInput.getText().toString().trim();

                    if (email.isEmpty()) {
                        Toast.makeText(this, "Please enter an email address", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Update Database
                    dbHelper.resetPassword(email);

                    // Update en mémoire (for admin/chef)
                    UserManager.changePassword(email, DEFAULT_PASSWORD);

                    Toast.makeText(this, "Password reset to 'default123' for " + email, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Show options: Reset password or modify role
    private void showUserOptionsDialog(User user) {
        String[] options = {"Reset Password", "Modify Role"};

        new AlertDialog.Builder(this)
                .setTitle("Manage: " + user.getEmail())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        dbHelper.resetPassword(user.getEmail());
                        Toast.makeText(this, "Password reset to default123 for " + user.getEmail(), Toast.LENGTH_SHORT).show();
                    } else if (which == 1) {
                        showRoleChangeDialog(user);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Show dialog to change user role
    private void showRoleChangeDialog(User user) {
        String[] roles = {"Administrator", "Chef", "Waiter"};

        new AlertDialog.Builder(this)
                .setTitle("Change role for " + user.getEmail())
                .setItems(roles, (dialog, which) -> {
                    String selectedRole = roles[which];
                    dbHelper.updateUserRole(user.getEmail(), selectedRole);
                    Toast.makeText(this, "Role updated to " + selectedRole, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Show list of users from DB
    private void showUserListDialog() {
        ArrayList<User> users = UserManager.getAllUsersFromDB(this);

        if (users.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("Gérer les Utilisateurs")
                    .setMessage("Aucun utilisateur trouvé dans la base de données.")
                    .setPositiveButton("Fermer", null)
                    .show();
            return;
        }

        List<String> displayList = new ArrayList<>();
        for (User u : users) {
            displayList.add(u.getEmail() + " (" + u.getRole().toString().toLowerCase() + ")");
        }

        String[] userArray = displayList.toArray(new String[0]);

        new AlertDialog.Builder(this)
                .setTitle("Gérer les Utilisateurs")
                .setItems(userArray, (dialog, which) -> {
                    User selectedUser = users.get(which);
                    showUserOptionsDialog(selectedUser);
                })
                .setNegativeButton("Fermer", null)
                .show();
    }
}

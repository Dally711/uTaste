package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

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

        // Logout button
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

        // Reset Password
        Button resetPwdButton = findViewById(R.id.resetPwdButton);
        resetPwdButton.setOnClickListener(v -> showResetPasswordDialog());

        // Manage Users
        Button manageUsersButton = findViewById(R.id.manageUsersButton);
        manageUsersButton.setOnClickListener(v -> showUserListDialog());
    }

    // Show confirmation to reset database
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

    // Show dialog for password reset
    private void showResetPasswordDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_reset_password, null);
        EditText emailInput = dialogView.findViewById(R.id.emailInput);
        EditText newPasswordInput = dialogView.findViewById(R.id.newPasswordInput);

        new AlertDialog.Builder(this)
                .setTitle("Reset User Password")
                .setView(dialogView)
                .setPositiveButton("Reset", (dialog, which) -> {
                    String email = emailInput.getText().toString().trim();
                    String newPwd = newPasswordInput.getText().toString().trim();

                    if (email.isEmpty() || newPwd.isEmpty()) {
                        Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    SQLiteDatabase db = dbHelper.getWritableDatabase();
                    db.execSQL("UPDATE users SET password=? WHERE email=?", new Object[]{newPwd, email});
                    Toast.makeText(this, "Password reset for " + email, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Show all users in a dialog list
    private void showUserListDialog() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id, email, role FROM users", null);

        List<String> users = new ArrayList<>();
        while (cursor.moveToNext()) {
            users.add(cursor.getString(1) + " (" + cursor.getString(2) + ")");
        }
        cursor.close();

        new AlertDialog.Builder(this)
                .setTitle("Manage Users")
                .setItems(users.toArray(new String[0]), (dialog, which) -> {
                    // Later: open edit user details dialog
                    Toast.makeText(this, "Edit feature coming soon!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Close", null)
                .show();
    }
}

package com.example.uTaste;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;

import com.example.uTaste.util.DatabaseHelper;
import com.example.uTaste.model.UserManager;

public class UpdateWaiterActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_waiter);

        dbHelper = new DatabaseHelper(this);

        EditText oldEmailInput = findViewById(R.id.oldEmailInput);
        EditText newFirstNameInput = findViewById(R.id.newFirstNameInput);
        EditText newLastNameInput = findViewById(R.id.newLastNameInput);
        EditText newEmailInput = findViewById(R.id.newEmailInput);
        EditText newPasswordInput = findViewById(R.id.newPasswordInput);
        Button updateButton = findViewById(R.id.updateWaiterButton);

        updateButton.setOnClickListener(v -> {
            String oldEmail = oldEmailInput.getText().toString().trim();
            String newFirstName = newFirstNameInput.getText().toString().trim();
            String newLastName = newLastNameInput.getText().toString().trim();
            String newEmail = newEmailInput.getText().toString().trim();
            String newPassword = newPasswordInput.getText().toString().trim();

            if (oldEmail.isEmpty() || newEmail.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // --- Validation EMAIL ---
            if (!UserManager.isValidEmail(newEmail)) {
                newEmailInput.setError("Email must end with @utaste.com");
                newEmailInput.requestFocus();
                return;
            }

            // --- Validation PASSWORD ---
            if (!UserManager.isValidPassword(newPassword)) {
                newPasswordInput.setError("Password must be at least 8 characters");
                newPasswordInput.requestFocus();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put("firstName", newFirstName);
            values.put("lastName", newLastName);
            values.put("email", newEmail);
            values.put("password", newPassword);

            int rowsUpdated = db.update("users", values, "email=? AND role='Waiter'", new String[]{oldEmail});
            db.close();

            if (rowsUpdated > 0) {
                Toast.makeText(this, "Waiter updated successfully", Toast.LENGTH_SHORT).show();
                finish(); // retour à AdminActivity
            } else {
                Toast.makeText(this, "Update failed (check email)", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

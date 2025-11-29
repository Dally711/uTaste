package com.example.uTaste;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.uTaste.util.DatabaseHelper;
import com.example.uTaste.model.UserManager;

public class AddWaiterActivity extends AppCompatActivity {

    private EditText firstNameInput, lastNameInput, emailInput, passwordInput;
    private Button addButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_waiter);

        dbHelper = new DatabaseHelper(this);

        firstNameInput = findViewById(R.id.firstNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        addButton = findViewById(R.id.addWaiterConfirmButton);

        addButton.setOnClickListener(v -> {
            String firstName = firstNameInput.getText().toString().trim();
            String lastName = lastNameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Email doit contenir @utaste.com
            if (!UserManager.isValidEmail(email)) {
                emailInput.setError("Email must end with @utaste.com");
                emailInput.requestFocus();
                return;
            }

            // Email doit contenir 8 digits minimum
            if (!UserManager.isValidPassword(password)) {
                passwordInput.setError("Password must be at least 8 characters");
                passwordInput.requestFocus();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            try {
                db.execSQL(
                        "INSERT INTO users (firstName, lastName, email, password, role) VALUES (?, ?, ?, ?, ?)",
                        new Object[]{firstName, lastName, email, password, "Waiter"}
                );
                Toast.makeText(this, "Waiter added successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } catch (Exception e) {
                Log.e("DB_ERROR", "Error inserting waiter", e);
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            } finally {
                db.close();
            }
        });
    }
}

package com.example.uTaste;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uTaste.model.UserManager;
import com.example.uTaste.util.Role;
import com.example.uTaste.model.User;

public class AddWaiterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_waiter);

        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button addButton = findViewById(R.id.addWaiterButton);

        addButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer un email et un mot de passe", Toast.LENGTH_SHORT).show();
                return;
            }

            // Utilise addUser existant
            boolean success = UserManager.addUser(new User("", "", email, password, Role.WAITER));

            if (success) {
                Toast.makeText(this, "Waiter ajouté avec succès", Toast.LENGTH_SHORT).show();
                finish(); // revient à AdminActivity
            } else {
                Toast.makeText(this, "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

package com.example.uTaste;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uTaste.model.UserManager;

public class RemoveWaiterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remove_waiter);

        EditText emailInput = findViewById(R.id.emailInput);
        Button removeButton = findViewById(R.id.removeWaiterButton);

        removeButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer l'email du Waiter à supprimer", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean success = UserManager.removeUser(email);

            if (success) {
                Toast.makeText(this, "Waiter supprimé avec succès", Toast.LENGTH_SHORT).show();
                finish(); // retour à AdminActivity
            } else {
                Toast.makeText(this, "Aucun utilisateur trouvé avec cet email", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

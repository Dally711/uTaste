package com.example.uTaste;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteDatabase;
import com.example.uTaste.util.DatabaseHelper;

public class RemoveWaiterActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remove_waiter);

        dbHelper = new DatabaseHelper(this);

        EditText emailInput = findViewById(R.id.emailInput);
        Button removeButton = findViewById(R.id.removeWaiterButton);

        removeButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer l'email du Waiter à supprimer", Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            int rowsAffected = db.delete("users", "email=? AND role='Waiter'", new String[]{email});
            db.close();

            if (rowsAffected > 0) {
                Toast.makeText(this, "Waiter supprimé avec succès de la base de données", Toast.LENGTH_SHORT).show();
                finish(); // Retour à AdminActivity
            } else {
                Toast.makeText(this, "Aucun Waiter trouvé avec cet email", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

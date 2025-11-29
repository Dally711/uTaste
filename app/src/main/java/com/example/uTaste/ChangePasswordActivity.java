package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.database.sqlite.SQLiteDatabase;
import android.database.Cursor;

import com.example.uTaste.util.DatabaseHelper;
import com.example.uTaste.model.UserManager;

public class ChangePasswordActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        dbHelper = new DatabaseHelper(this);

        EditText email = findViewById(R.id.email);
        EditText newPwd = findViewById(R.id.newPwd);
        Button changeBtn = findViewById(R.id.changeBtn);
        TextView message = findViewById(R.id.message);

        changeBtn.setOnClickListener(v -> {
            String emailText = email.getText().toString().trim();
            String newPassword = newPwd.getText().toString().trim();

            if (emailText.isEmpty() || newPassword.isEmpty()) {
                message.setText("Please fill in both fields.");
                return;
            }

            // Email doit finir par @utaste.com
            if (!UserManager.isValidEmail(emailText)) {
                message.setText("Email must end with @utaste.com");
                return;
            }

            // Mot de passe min 8 chars
            if (!UserManager.isValidPassword(newPassword)) {
                message.setText("Password must be at least 8 characters.");
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();

            // Vérifier que l’utilisateur existe
            Cursor cursor = db.rawQuery(
                    "SELECT email FROM users WHERE email=?",
                    new String[]{emailText}
            );

            if (!cursor.moveToFirst()) {
                cursor.close();
                db.close();
                message.setText("No user found with this email.");
                return;
            }
            cursor.close();

            //Mise à jour du mot de passe
            db.execSQL("UPDATE users SET password=? WHERE email=?", new Object[]{newPassword, emailText});
            db.close();

            message.setText("Password updated successfully for: " + emailText);
        });
    }
}

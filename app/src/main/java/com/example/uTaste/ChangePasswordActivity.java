package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.database.sqlite.SQLiteDatabase;
import com.example.uTaste.util.DatabaseHelper;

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

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            db.execSQL("UPDATE users SET password=? WHERE email=?", new Object[]{newPassword, emailText});
            db.close();

            message.setText("Password updated successfully for: " + emailText);
        });
    }
}

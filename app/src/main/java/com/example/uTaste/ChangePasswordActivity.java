
package com.uottawa.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import com.uottawa.utaste.model.UserManager;

public class ChangePasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        EditText email = findViewById(R.id.email);
        EditText newPwd = findViewById(R.id.newPwd);
        Button changeBtn = findViewById(R.id.changeBtn);
        TextView message = findViewById(R.id.message);

        changeBtn.setOnClickListener(v -> {
            boolean success = UserManager.changePassword(
                    email.getText().toString(),
                    newPwd.getText().toString()
            );
            if (success) message.setText("Password updated successfully!");
            else message.setText("User not found.");
        });
    }
}

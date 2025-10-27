
package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import com.example.uTaste.model.*;
import com.example.uTaste.util.Role;

public class MainActivity extends AppCompatActivity{

    private EditText emailInput, passwordInput;
    private TextView errorMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        errorMessage = findViewById(R.id.errorMessage);

        Button loginButton = findViewById(R.id.loginButton);
        Button changePasswordButton = findViewById(R.id.changePwdButton);

        loginButton.setOnClickListener(v -> login());
        changePasswordButton.setOnClickListener (v ->
                startActivity(new Intent(this, ChangePasswordActivity.class)));
    }

    private void login() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            errorMessage.setText("Please enter email and password");
            errorMessage.setVisibility(View.VISIBLE);
            return;
        }

        User user = UserManager.authenticate(MainActivity.this, email, password);

        if (user == null) {
            errorMessage.setText("Invalid credentials");
            errorMessage.setVisibility(View.VISIBLE);
        } else {
            errorMessage.setVisibility(View.GONE);
            Intent intent;
            if (user.getRole() == Role.ADMINISTRATOR) {
                intent = new Intent(this, AdminActivity.class);
            } else if (user.getRole() == Role.CHEF) {
                intent = new Intent(this, ChefActivity.class);
            } else {
                intent = new Intent(this, WaiterActivity.class);
            }

            startActivity(intent);
        }
    }
}
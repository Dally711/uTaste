package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class AdminActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // Logout button
        Button logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish(); // close AdminActivity
        });

        // Add waiter
        Button addWaiterButton = findViewById(R.id.addWaiterButton);
        addWaiterButton.setOnClickListener(v -> {
            startActivity(new Intent(this, AddWaiterActivity.class));
        });

        // Update waiter
        Button updateWaiterButton = findViewById(R.id.updateWaiterButton);
        updateWaiterButton.setOnClickListener(v -> {
            startActivity(new Intent(this, UpdateWaiterActivity.class));
        });

        // Remove waiter
        Button removeWaiterButton = findViewById(R.id.removeWaiterButton);
        removeWaiterButton.setOnClickListener(v -> {
            startActivity(new Intent(this, RemoveWaiterActivity.class));
        });
    }
}

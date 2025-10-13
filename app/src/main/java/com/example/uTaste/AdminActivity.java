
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
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish(); // close AdminActivity
        });

        // Add waiter
        Button addWaiterButton = findViewById(R.id.addWaiterButton);
        addWaiterButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddWaiterActivity.class);
            startActivity(intent);
        });

<<<<<<< HEAD
        // Modifier waiter
        Button updateWaiterButton = findViewById(R.id.updateWaiterButton);
        updateWaiterButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, UpdateWaiterActivity.class);
=======
        // Remove waiter
        Button removeWaiterButton = findViewById(R.id.removeWaiterButton);
        removeWaiterButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, RemoveWaiterActivity.class);
>>>>>>> 75346a5d91bf8e144ab073be19c7bf5d209401d0
            startActivity(intent);
        });
    }
}

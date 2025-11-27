
package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Button;

public class WaiterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_waiter);

        // Récupérer le TextView
        TextView waiterText = findViewById(R.id.waiterText);
        waiterText.setText("Welcome, Waiter!");

        // Bouton Liste des recettes
        Button listRecipesButton = findViewById(R.id.buttonSellerRecipeList);
        listRecipesButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, SellerRecipeListActivity.class);
            startActivity(intent);
        });
        
        // Bouton Enregistrer une vente
        Button addSaleButton = findViewById(R.id.buttonAddSale);
        addSaleButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddSaleActivity.class);
            startActivity(intent);
        });

        // Bouton Bilan des ventes
        Button salesSummaryButton = findViewById(R.id.buttonSalesSummary);
        salesSummaryButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, SalesSummaryActivity.class);
            startActivity(intent);
        });

        // Bouton Logout
        Button logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}

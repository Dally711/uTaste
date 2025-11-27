package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.example.uTaste.managers.SaleManager;
import com.example.uTaste.model.RecipeSalesSummary;

import java.util.List;

public class SalesSummaryActivity extends AppCompatActivity {

    private SaleManager saleManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sales_summary);

        saleManager = new SaleManager(this);

        ListView listView = findViewById(R.id.listViewSalesSummary);
        Button backButton = findViewById(R.id.buttonBackSalesSummary);

        List<RecipeSalesSummary> summaries = saleManager.getSalesSummary();

        if (summaries == null || summaries.isEmpty()) {
            Toast.makeText(this, "Aucune donnée de vente disponible.", Toast.LENGTH_SHORT).show();
        }

        SalesSummaryAdapter adapter = new SalesSummaryAdapter(this, summaries);
        listView.setAdapter(adapter);

        backButton.setOnClickListener(v -> finish());
    }
}

package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.RatingBar;
import android.widget.Toast;
import android.content.Intent;

import com.example.uTaste.managers.RecipeManager;
import com.example.uTaste.managers.SaleManager;
import com.example.uTaste.model.Recipe;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddSaleActivity extends AppCompatActivity {

    private Spinner spinnerRecipes;
    private RatingBar ratingBar;
    private EditText editTextComment;
    private EditText editTextQuantity;

    private RecipeManager recipeManager;
    private SaleManager saleManager;

    // Garder la liste des recettes
    private List<Recipe> recipeList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_sale);

        spinnerRecipes = findViewById(R.id.spinnerRecipes);
        editTextRating = findViewById(R.id.editTextRating);
        editTextComment = findViewById(R.id.editTextComment);
        editTextQuantity = findViewById(R.id.editTextQuantity);
        Button buttonSaveSale = findViewById(R.id.buttonSaveSale);
        Button buttonCancelSale = findViewById(R.id.buttonCancelSale);

        recipeManager = new RecipeManager(this);
        saleManager = new SaleManager(this);

        loadRecipesIntoSpinner();

        buttonSaveSale.setOnClickListener(v -> saveSale());

        buttonCancelSale.setOnClickListener(v -> finish());
    }

    private void loadRecipesIntoSpinner() {
        recipeList = recipeManager.getAllRecipes();
        if (recipeList == null || recipeList.isEmpty()) {
            Toast.makeText(this, "Aucune recette disponible.", Toast.LENGTH_LONG).show();
            return;
        }

        List<String> recipeNames = new ArrayList<>();
        for (Recipe r : recipeList) {
            recipeNames.add(r.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                recipeNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRecipes.setAdapter(adapter);
    }

    private void saveSale() {
        if (recipeList == null || recipeList.isEmpty()) {
            Toast.makeText(this, "Impossible d'enregistrer : aucune recette.", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedPosition = spinnerRecipes.getSelectedItemPosition();
        if (selectedPosition < 0 || selectedPosition >= recipeList.size()) {
            Toast.makeText(this, "Veuillez sélectionner une recette.", Toast.LENGTH_SHORT).show();
            return;
        }

        Recipe selectedRecipe = recipeList.get(selectedPosition);
        int recipeId = selectedRecipe.getId();

        String ratingStr = editTextRating.getText().toString().trim();
        String comment = editTextComment.getText().toString().trim();
        String quantityStr = editTextQuantity.getText().toString().trim();

        // Validation des champs
        if (TextUtils.isEmpty(ratingStr)) {
            editTextRating.setError("La note est obligatoire");
            editTextRating.requestFocus();
            return;
        }

        int rating;
        try {
            rating = Integer.parseInt(ratingStr);
        } catch (NumberFormatException e) {
            editTextRating.setError("La note doit être un nombre");
            editTextRating.requestFocus();
            return;
        }

        if (rating < 1 || rating > 5) {
            editTextRating.setError("La note doit être entre 1 et 5");
            editTextRating.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(comment)) {
            editTextComment.setError("L'appréciation est obligatoire");
            editTextComment.requestFocus();
            return;
        }

        int quantity = 1;
        if (!TextUtils.isEmpty(quantityStr)) {
            try {
                quantity = Integer.parseInt(quantityStr);
            } catch (NumberFormatException e) {
                editTextQuantity.setError("La quantité doit être un nombre");
                editTextQuantity.requestFocus();
                return;
            }
            if (quantity <= 0) {
                editTextQuantity.setError("La quantité doit être positive");
                editTextQuantity.requestFocus();
                return;
            }
        }

        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());

        long id = saleManager.addSale(recipeId, date, rating, comment, quantity);

        if (id != -1) {
            Toast.makeText(this, "Vente enregistrée avec succès.", Toast.LENGTH_SHORT).show();
            finish();  
        } else {
            Toast.makeText(this, "Erreur lors de l'enregistrement de la vente.", Toast.LENGTH_SHORT).show();
        }
    }
}

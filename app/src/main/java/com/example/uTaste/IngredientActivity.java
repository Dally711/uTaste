package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import com.example.uTaste.managers.IngredientManager;
import com.example.uTaste.model.Ingredient;

import java.util.List;

public class IngredientActivity extends AppCompatActivity {

    private IngredientManager ingredientManager;
    private ListView ingredientListView;
    private List<Ingredient> ingredientList;
    private ArrayAdapter<String> adapter;
    private int recipeId; // id de la recette reçue depuis ChefActivity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredient);

        ingredientManager = new IngredientManager(this);
        ingredientListView = findViewById(R.id.ingredientListView);
        Button addButton = findViewById(R.id.addIngredientButton);

        // Récupération de l’id de la recette sélectionnée
        recipeId = getIntent().getIntExtra("recipeId", -1);

        loadIngredients();

        addButton.setOnClickListener(v -> showAddIngredientDialog());
        ingredientListView.setOnItemClickListener((parent, view, position, id) -> {
            Ingredient ing = ingredientList.get(position);
            showEditOrDeleteDialog(ing);
        });
    }

    private void loadIngredients() {
        ingredientList = ingredientManager.getIngredientsForRecipe(recipeId);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                ingredientList.stream()
                        .map(i -> i.getTitle() + " (" + i.getQuantity() + "%)")
                        .toArray(String[]::new));
        ingredientListView.setAdapter(adapter);
    }

    private void showAddIngredientDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_ingredient, null);
        EditText titleInput = dialogView.findViewById(R.id.ingredientTitleInput);
        EditText qrInput = dialogView.findViewById(R.id.ingredientQrInput);
        EditText quantityInput = dialogView.findViewById(R.id.ingredientQuantityInput);

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Add Ingredient")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String title = titleInput.getText().toString();
                    String qr = qrInput.getText().toString();
                    double qty = Double.parseDouble(quantityInput.getText().toString());

                    ingredientManager.addIngredient(title, qr, qty, recipeId);
                    loadIngredients();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditOrDeleteDialog(Ingredient ingredient) {
        String[] options = {"Edit quantity", "Delete"};
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(ingredient.getTitle())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) showEditQuantityDialog(ingredient);
                    else if (which == 1) {
                        ingredientManager.deleteIngredient(ingredient.getId());
                        loadIngredients();
                    }
                })
                .show();
    }

    private void showEditQuantityDialog(Ingredient ingredient) {
        EditText input = new EditText(this);
        input.setHint("New quantity (%)");

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Edit Quantity")
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {
                    double newQty = Double.parseDouble(input.getText().toString());
                    ingredientManager.updateIngredientQuantity(ingredient.getId(), newQty);
                    loadIngredients();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

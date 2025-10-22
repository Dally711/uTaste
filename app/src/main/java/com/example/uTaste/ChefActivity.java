package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;

import com.example.uTaste.managers.RecipeManager;
import com.example.uTaste.model.Recipe;

import java.util.List;

public class ChefActivity extends AppCompatActivity {

    private RecipeManager recipeManager;
    private ListView recipeListView;
    private List<Recipe> recipeList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef);

        recipeManager = new RecipeManager(this);
        recipeListView = findViewById(R.id.recipeListView);
        Button addRecipeButton = findViewById(R.id.addRecipeButton);
        Button logoutButton = findViewById(R.id.logoutButton);

        // Charger la liste au démarrage
        loadRecipes();

        // Ajouter une recette
        addRecipeButton.setOnClickListener(v -> showAddRecipeDialog());

        // Cliquer sur une recette → afficher les options
        recipeListView.setOnItemClickListener((parent, view, position, id) -> {
            Recipe recipe = recipeList.get(position);
            showRecipeOptions(recipe);
        });

        // Bouton Logout
        logoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadRecipes() {
        recipeList = recipeManager.getAllRecipes();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                recipeList.stream().map(Recipe::getName).toArray(String[]::new));
        recipeListView.setAdapter(adapter);
    }

    private void showAddRecipeDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_recipe, null);
        EditText nameInput = dialogView.findViewById(R.id.recipeNameInput);
        EditText descriptionInput = dialogView.findViewById(R.id.recipeDescriptionInput);
        EditText imageInput = dialogView.findViewById(R.id.recipeImageInput);

        new AlertDialog.Builder(this)
                .setTitle("Add Recipe")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    String desc = descriptionInput.getText().toString().trim();
                    String image = imageInput.getText().toString().trim();

                    if (name.isEmpty() || desc.isEmpty()) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    recipeManager.addRecipe(name, desc, image);
                    loadRecipes();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Nouvelle version avec "Manage ingredients"
    private void showRecipeOptions(Recipe recipe) {
        String[] options = {"Edit", "Delete", "Manage ingredients"};
        new AlertDialog.Builder(this)
                .setTitle(recipe.getName())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        // Modifier la recette
                        showEditRecipeDialog(recipe);
                    } else if (which == 1) {
                        // Supprimer la recette
                        recipeManager.deleteRecipe(recipe.getId());
                        loadRecipes();
                    } else if (which == 2) {
                        // Ouvrir IngredientActivity pour cette recette
                        Intent intent = new Intent(this, IngredientActivity.class);
                        intent.putExtra("recipeId", recipe.getId());
                        startActivity(intent);
                    }
                })
                .show();
    }

    private void showEditRecipeDialog(Recipe recipe) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_recipe, null);
        EditText nameInput = dialogView.findViewById(R.id.recipeNameInput);
        EditText descriptionInput = dialogView.findViewById(R.id.recipeDescriptionInput);
        EditText imageInput = dialogView.findViewById(R.id.recipeImageInput);

        nameInput.setText(recipe.getName());
        descriptionInput.setText(recipe.getDescription());
        imageInput.setText(recipe.getImagePath());

        new AlertDialog.Builder(this)
                .setTitle("Edit Recipe")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    recipeManager.updateRecipe(
                            recipe.getId(),
                            nameInput.getText().toString().trim(),
                            descriptionInput.getText().toString().trim(),
                            imageInput.getText().toString().trim()
                    );
                    loadRecipes();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

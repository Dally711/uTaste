package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;

import com.example.uTaste.managers.RecipeManager;
import com.example.uTaste.model.Recipe;

import com.example.uTaste.api.OpenFoodFactsApi;
import com.example.uTaste.api.NutritionParser;

import org.json.JSONObject;
import java.util.List;
import java.util.Map;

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

        RecipeListAdapter adapter = new RecipeListAdapter(this, recipeList);
        recipeListView.setAdapter(adapter);
    }

    private void showAddRecipeDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_recipe, null);
        EditText nameInput = dialogView.findViewById(R.id.recipeNameInput);
        EditText descriptionInput = dialogView.findViewById(R.id.recipeDescriptionInput);
        Button selectImageButton = dialogView.findViewById(R.id.selectImageButton);
        TextView selectedImageText = dialogView.findViewById(R.id.selectedImageText);

        final String[] selectedImage = {null};

        // List of drawable images (add or change names as needed)
        String[] imageOptions = {"pizza", "burger", "pasta", "salad", "wellington"};

        selectImageButton.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Choose Image")
                    .setItems(imageOptions, (dialog, which) -> {
                        selectedImage[0] = imageOptions[which];
                        selectedImageText.setText("Selected: " + imageOptions[which]);
                    })
                    .show();
        });

        new AlertDialog.Builder(this)
                .setTitle("Add Recipe")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    String desc = descriptionInput.getText().toString().trim();

                    if (name.isEmpty() || desc.isEmpty() || selectedImage[0] == null) {
                        Toast.makeText(this, "Please fill all fields and select an image", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    recipeManager.addRecipe(name, desc, selectedImage[0]);
                    loadRecipes();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showRecipeOptions(Recipe recipe) {
        String[] options = {"Edit", "Delete", "Manage ingredients", "View nutrition info"};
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
                    } else if (which == 3) {
                        Intent intent = new Intent(ChefActivity.this, RecipeActivity.class);
                        intent.putExtra("recipeId", recipe.getId());
                        startActivity(intent);                    }
                })
                .show();
    }

    private void showNutritionInfoDialog(String barcode) {
        new Thread(() -> {
            try {
                JSONObject json = OpenFoodFactsApi.getNutritionInfo(barcode);
                Map<String, String> nutrition = NutritionParser.extractNutrition(json);

                StringBuilder info = new StringBuilder();
                for (Map.Entry<String, String> entry : nutrition.entrySet()) {
                    info.append(entry.getKey())
                            .append(": ")
                            .append(entry.getValue())
                            .append("g\n");
                }

                runOnUiThread(() ->
                        new AlertDialog.Builder(this)
                                .setTitle("Nutrition Information")
                                .setMessage(info.toString())
                                .setPositiveButton("OK", null)
                                .show()
                );

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() ->
                        new AlertDialog.Builder(this)
                                .setTitle("Error")
                                .setMessage("Unable to load nutrition data.")
                                .setPositiveButton("OK", null)
                                .show()
                );
            }
        }).start();
    }

    private void showEditRecipeDialog(Recipe recipe) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_recipe, null);
        EditText nameInput = dialogView.findViewById(R.id.recipeNameInput);
        EditText descriptionInput = dialogView.findViewById(R.id.recipeDescriptionInput);
        Button selectImageButton = dialogView.findViewById(R.id.selectImageButton);
        TextView selectedImageText = dialogView.findViewById(R.id.selectedImageText);

        nameInput.setText(recipe.getName());
        descriptionInput.setText(recipe.getDescription());
        selectedImageText.setText("Current image: " + recipe.getImagePath());

        final String[] selectedImage = {recipe.getImagePath()};

        String[] imageOptions = {"pizza", "burger", "pasta", "salad"};

        selectImageButton.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Choose Image")
                    .setItems(imageOptions, (dialog, which) -> {
                        selectedImage[0] = imageOptions[which];
                        selectedImageText.setText("Selected: " + imageOptions[which]);
                    })
                    .show();
        });

        new AlertDialog.Builder(this)
                .setTitle("Edit Recipe")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    recipeManager.updateRecipe(
                            recipe.getId(),
                            nameInput.getText().toString().trim(),
                            descriptionInput.getText().toString().trim(),
                            selectedImage[0]
                    );
                    loadRecipes();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

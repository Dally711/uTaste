package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.example.uTaste.managers.IngredientManager;
import com.example.uTaste.managers.RecipeManager;
import com.example.uTaste.model.Ingredient;
import com.example.uTaste.model.Recipe;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SellerRecipeListActivity extends AppCompatActivity {

    private RecipeManager recipeManager;
    private IngredientManager ingredientManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seller_recipe_list);

        recipeManager = new RecipeManager(this);
        ingredientManager = new IngredientManager(this);

        ListView listView = findViewById(R.id.listViewSellerRecipes);
        Button backButton = findViewById(R.id.buttonBackSeller);

        List<Recipe> recipes = recipeManager.getAllRecipes();
        if (recipes == null || recipes.isEmpty()) {
            Toast.makeText(this, "Aucune recette trouvée.", Toast.LENGTH_SHORT).show();
        }

        Map<Integer, Double> caloriesByRecipeId = new HashMap<>();

        if (recipes != null) {
            for (Recipe recipe : recipes) {
                double totalEnergy = 0.0;

                List<Ingredient> ingredients =
                        ingredientManager.getIngredientsForRecipe(recipe.getId());

                if (ingredients != null) {
                    for (Ingredient ing : ingredients) {
                        double quantity =
                                ingredientManager.extractQuantityInGrams(ing.getQuantity());
                        Map<String, Double> nutri =
                                ingredientManager.parseNutritionInfo(ing.getNutritionInfo());

                        if (nutri == null) continue;

                        double energyPer100g = nutri.getOrDefault("energy", 0.0);
                        totalEnergy += quantity / 100.0 * energyPer100g;
                    }
                }

                caloriesByRecipeId.put(recipe.getId(), totalEnergy);
            }
        }

        SellerRecipeListAdapter adapter =
                new SellerRecipeListAdapter(this, recipes, caloriesByRecipeId);
        listView.setAdapter(adapter);

        backButton.setOnClickListener(v -> finish());
    }
}

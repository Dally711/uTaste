package com.example.uTaste;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Toast;

import com.example.uTaste.managers.IngredientManager;
import com.example.uTaste.model.Ingredient;

import java.util.List;
import java.util.Map;

public class RecipeActivity extends AppCompatActivity {

    private IngredientManager ingredientManager;
    private int recipeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ingredientManager = new IngredientManager(this);
        recipeId = getIntent().getIntExtra("recipeId", -1);

        if (recipeId == -1) {
            Toast.makeText(this, "Recipe not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        //Load all ingredients and display total nutrition
        List<Ingredient> ingredients = ingredientManager.getIngredientsForRecipe(recipeId);

        if (ingredients == null || ingredients.isEmpty()) {
            Toast.makeText(this, "No ingredients found for this recipe.", Toast.LENGTH_SHORT).show();
            return;
        }

        showTotalNutritionInfo(ingredients);
    }

    private void showTotalNutritionInfo(List<Ingredient> ingredients) {
        double totalEnergy = 0, totalCarbs = 0, totalProteins = 0, totalFat = 0;

        for (Ingredient ing : ingredients) {
            double quantity = extractQuantityInGrams(ing.getQuantity());
            Map<String, Double> nutri = ingredientManager.parseNutritionInfo(ing.getNutritionInfo());

            if (nutri == null) continue;

            //Compute weighted totals based on ingredient quantity
            totalEnergy += quantity / 100 * nutri.getOrDefault("energy", 0.0);
            totalCarbs += quantity / 100 * nutri.getOrDefault("carbs", 0.0);
            totalProteins += quantity / 100 * nutri.getOrDefault("proteins", 0.0);
            totalFat += quantity / 100 * nutri.getOrDefault("fat", 0.0);
        }

        String summary = String.format(
                "Total Recipe Nutrition:\n\n" +
                        "• Energy: %.1f kcal\n" +
                        "• Carbohydrates: %.1f g\n" +
                        "• Proteins: %.1f g\n" +
                        "• Lipids: %.1f g",
                totalEnergy, totalCarbs, totalProteins, totalFat
        );

        new AlertDialog.Builder(this)
                .setTitle("Recipe Nutrition Summary")
                .setMessage(summary)
                .setPositiveButton("OK", (dialog, which) ->{
                    dialog.dismiss();
                    finish();
                })
                .show();
    }

    private double extractQuantityInGrams(String quantityStr) {
        if (quantityStr == null || quantityStr.isEmpty()) return 100;
        try {
            String num = quantityStr.replaceAll("[^0-9.,]", "").replace(",", ".");
            double value = Double.parseDouble(num);
            String lower = quantityStr.toLowerCase();

            //Convert common units to grams (approximation)
            if (lower.contains("kg")) value *= 1000;          // 1 kg = 1000 g
            else if (lower.contains("g")) value *= 1;         // already grams
            else if (lower.contains("ml")) value *= 1;        // assume 1 mL ≈ 1 g
            else if (lower.contains("unit") || lower.contains("piece")) value *= 100; // rough estimate
            else value *= 100;

            return value;

        } catch (Exception e) {
            return 100;
        }

    }
}

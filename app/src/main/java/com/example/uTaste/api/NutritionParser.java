package com.example.uTaste.api;

import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class NutritionParser {

    public static Map<String, String> extractNutrition(JSONObject json) {
        Map<String, String> nutritionMap = new HashMap<>();

        try {
            // Sécurise l'accès à "product"
            JSONObject product = json.optJSONObject("product");
            if (product == null) {
                nutritionMap.put("error", "No product field found in JSON");
                return nutritionMap;
            }

            JSONObject nutriments = product.optJSONObject("nutriments");
            if (nutriments == null) {
                nutritionMap.put("error", "No nutriments data found");
                return nutritionMap;
            }

            // Récupère les valeurs nutritionnelles correctes
            nutritionMap.put("Energy (kcal/100g)", nutriments.optString("energy-kcal_100g", "N/A"));
            nutritionMap.put("Fat (g/100g)", nutriments.optString("fat_100g", "N/A"));
            nutritionMap.put("Carbohydrates (g/100g)", nutriments.optString("carbohydrates_100g", "N/A"));
            nutritionMap.put("Proteins (g/100g)", nutriments.optString("proteins_100g", "N/A"));
            nutritionMap.put("Salt (g/100g)", nutriments.optString("salt_100g", "N/A"));

            // Indique l’unité (certains produits utilisent 100mL)
            String perUnit = product.optString("nutrition_data_per", "100g");
            nutritionMap.put("per_unit", perUnit);

        } catch (Exception e) {
            e.printStackTrace();
            nutritionMap.put("error", "Parsing error: " + e.getMessage());
        }

        return nutritionMap;
    }
}

package com.example.uTaste;

import com.example.uTaste.managers.IngredientManager;
import com.example.uTaste.model.Ingredient;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class IngredientManagerTest {

    // :)
    @Test
    void testParseNutritionInfoNormal() {
        IngredientManager manager = new IngredientManager(null);

        String nutrition =
                "Energy: 64 kcal\n" +
                        "Carbohydrates: 7.6 g\n" +
                        "Proteins: 1.6 g\n" +
                        "Fat: 0.9 g";

        Map<String, Double> result = manager.parseNutritionInfo(nutrition);

        assertEquals(64.0, result.get("energy"));
        assertEquals(7.6, result.get("carbs"));
        assertEquals(1.6, result.get("proteins"));
        assertEquals(0.9, result.get("fat"));
    }

    @Test
    void testParseNutritionInfoMissingValues() {
        IngredientManager manager = new IngredientManager(null);

        String nutrition = "Energy: \nCarbohydrates:\n"; // volontairement vide

        Map<String, Double> result = manager.parseNutritionInfo(nutrition);

        assertEquals(0.0, result.getOrDefault("energy", 0.0));
        assertEquals(0.0, result.getOrDefault("carbs", 0.0));
    }

    @Test
    void testParsingHandlesDifferentFormats() {
        IngredientManager manager = new IngredientManager(null);

        String nutrition =
                "Energy : 150 kcal\n" +
                        "Carbohydrates: 20,5 g\n" +       // virgule → point
                        "Proteins: 3g\n" +
                        "Fat : 0.75 g";

        Map<String, Double> result = manager.parseNutritionInfo(nutrition);

        assertEquals(150.0, result.get("energy"));
        assertEquals(20.5, result.get("carbs"));  // conversion virgule → point ok
        assertEquals(3.0, result.get("proteins"));
        assertEquals(0.75, result.get("fat"));
    }


    @Test
    void testExtractQuantityInGrams() {
        IngredientManager manager = new IngredientManager(null);

        assertEquals(500.0, manager.extractQuantityInGrams("500 g"));
        assertEquals(1000.0, manager.extractQuantityInGrams("1 kg"));
        assertEquals(250.0, manager.extractQuantityInGrams("250ml"));
        assertEquals(100.0, manager.extractQuantityInGrams("1 unit"));
        assertEquals(100.0, manager.extractQuantityInGrams("unknown"));  // par défaut
    }

    @Test
    void testExtractQuantityWeirdSpacing() {
        IngredientManager manager = new IngredientManager(null);
        assertEquals(300.0, manager.extractQuantityInGrams("  300   g  "));
    }

    @Test
    void testExtractQuantityUnknownUnit() {
        IngredientManager manager = new IngredientManager(null);
        assertEquals(500.0, manager.extractQuantityInGrams("5 xyz"));
    }

    
    @Test
    void testParseNutritionDoubleSpaces() {
        IngredientManager manager = new IngredientManager(null);

        String info =
                "Energy: 100   kcal\n" +
                        "Carbohydrates:   10 g\n" +
                        "Proteins: 2   g\n" +
                        "Fat:    1 g";

        Map<String, Double> r = manager.parseNutritionInfo(info);

        assertEquals(100.0, r.get("energy"));
        assertEquals(10.0, r.get("carbs"));
        assertEquals(2.0, r.get("proteins"));
        assertEquals(1.0, r.get("fat"));
    }


    @Test
    void testParseNutritionPartial() {
        IngredientManager manager = new IngredientManager(null);

        String info = "Energy: 50 kcal\nProteins: 3 g";
        Map<String, Double> r = manager.parseNutritionInfo(info);

        assertEquals(50.0, r.get("energy"));
        assertEquals(3.0, r.get("proteins"));
        assertFalse(r.containsKey("carbs"));
        assertFalse(r.containsKey("fat"));
    }

    @Test
    void testExtractQuantityCommaFormat() {
        IngredientManager manager = new IngredientManager(null);
        assertEquals(1500.0, manager.extractQuantityInGrams("1,5 kg"));
    }

    //Test pour le bilan nutritionnel
    @Test
    void testNutritionCalculationTotal() {
        IngredientManager manager = new IngredientManager(null);

        Ingredient ing = new Ingredient();
        ing.setQuantity("200 g");
        ing.setNutritionInfo(
                "Energy: 64 kcal\n" +
                        "Carbohydrates: 7.6 g\n" +
                        "Proteins: 1.6 g\n" +
                        "Fat: 0.9 g"
        );

        double qty = manager.extractQuantityInGrams(ing.getQuantity());
        Map<String, Double> n = manager.parseNutritionInfo(ing.getNutritionInfo());

        //Total = (quantité / 100) * valeur_par_100g
        double totalEnergy = qty / 100 * n.get("energy");
        double totalCarbs = qty / 100 * n.get("carbs");
        double totalProteins = qty / 100 * n.get("proteins");
        double totalFat = qty / 100 * n.get("fat");

        assertEquals(128.0, totalEnergy);
        assertEquals(15.2, totalCarbs);
        assertEquals(3.2, totalProteins);
        assertEquals(1.8, totalFat);
    }
}

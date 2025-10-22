package com.example.uTaste.model;

import java.util.ArrayList;
import java.util.List;

public class Recipe {

    private int id;
    private String name;
    private String description;
    private String imagePath;
    private List<Ingredient> ingredients;  // facultatif, utile pour charger les ingrédients liés

    // Constructeur complet
    public Recipe(int id, String name, String description, String imagePath) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imagePath = imagePath;
        this.ingredients = new ArrayList<>();
    }

    // Constructeur vide (obligatoire pour SQLite)
    public Recipe() {
        this.ingredients = new ArrayList<>();
    }

    // --- Getters & Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    // Optionnel : ajouter un ingrédient localement (non lié à SQLite)
    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }
}

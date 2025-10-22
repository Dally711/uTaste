package com.example.uTaste.model;

public class Ingredient {

    private int id;
    private String title;
    private String qrCode;
    private double quantity;  // en pourcentage (%)
    private int recipeId;     // clé étrangère vers Recipe.id

    // Constructeur complet
    public Ingredient(int id, String title, String qrCode, double quantity, int recipeId) {
        this.id = id;
        this.title = title;
        this.qrCode = qrCode;
        this.quantity = quantity;
        this.recipeId = recipeId;
    }

    // Constructeur vide
    public Ingredient() {}

    // --- Getters & Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }
}

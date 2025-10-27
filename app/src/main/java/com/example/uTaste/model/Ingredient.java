package com.example.uTaste.model;

public class Ingredient {

    private int id;
    private String title;
    private String description;
    private String qrCode;
    private String quantity; // Doit être un String
    private int recipeId;

    // Constructeur complet
    public Ingredient(int id, String title, String description, String qrCode, String quantity, int recipeId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.qrCode = qrCode;
        this.quantity = quantity;
        this.recipeId = recipeId;
    }

    // Constructeur vide
    public Ingredient() {
    }

    // Getters et setters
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

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }
}

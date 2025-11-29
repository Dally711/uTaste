package com.example.uTaste.model;

public class RecipeSales {

    private int recipeId;
    private String recipeName;
    private int saleCount;
    private float averageRating;
    private String imagePath;

    public RecipeSales(int recipeId, String recipeName, int saleCount, float averageRating, String imagePath) {
        this.recipeId = recipeId;
        this.recipeName = recipeName;
        this.saleCount = saleCount;
        this.averageRating = averageRating;
        this.imagePath = imagePath;
    }

    public int getRecipeId() { return recipeId; }

    public String getRecipeName() { return recipeName; }

    public int getSaleCount() { return saleCount; }

    public float getAverageRating() { return averageRating; }

    public String getImagePath() { return imagePath; }
}

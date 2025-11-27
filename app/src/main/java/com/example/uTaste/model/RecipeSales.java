package com.example.uTaste.model;

public class RecipeSalesSummary {

    private int recipeId;
    private String recipeName;
    private int saleCount;
    private float averageRating;

    public RecipeSalesSummary(int recipeId, String recipeName, int saleCount, float averageRating) {
        this.recipeId = recipeId;
        this.recipeName = recipeName;
        this.saleCount = saleCount;
        this.averageRating = averageRating;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public String getRecipeName() {
        return recipeName;
    }

    public int getSaleCount() {
        return saleCount;
    }

    public float getAverageRating() {
        return averageRating;
    }
}

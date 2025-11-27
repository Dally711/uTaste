package com.example.uTaste.model;

public class Sale {

    private int id;
    private int recipeId;
    private String date;
    private int rating;
    private String comment;
    private int quantity;

    public Sale(int id, int recipeId, String date, int rating, String comment, int quantity) {
        this.id = id;
        this.recipeId = recipeId;
        this.date = date;
        this.rating = rating;
        this.comment = comment;
        this.quantity = quantity;
    }

    public Sale(int recipeId, String date, int rating, String comment, int quantity) {
        this(0, recipeId, date, rating, comment, quantity);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

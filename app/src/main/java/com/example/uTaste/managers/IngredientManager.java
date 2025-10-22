package com.example.uTaste.managers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.uTaste.model.Ingredient;
import com.example.uTaste.util.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class IngredientManager {

    private DatabaseHelper dbHelper;

    public IngredientManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Ajouter un ingrédient
    public long addIngredient(String title, String qrCode, double quantity, int recipeId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("qrCode", qrCode);
        values.put("quantity", quantity);
        values.put("recipeId", recipeId);

        long id = db.insert(DatabaseHelper.TABLE_INGREDIENTS, null, values);
        db.close();
        return id;
    }

    // Modifier la quantité d’un ingrédient
    public int updateIngredientQuantity(int id, double newQuantity) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("quantity", newQuantity);

        int rows = db.update(DatabaseHelper.TABLE_INGREDIENTS, values, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // Supprimer un ingrédient
    public int deleteIngredient(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_INGREDIENTS, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // Obtenir les ingrédients d’une recette
    public List<Ingredient> getIngredientsForRecipe(int recipeId) {
        List<Ingredient> ingredients = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + DatabaseHelper.TABLE_INGREDIENTS + " WHERE recipeId = ?",
                new String[]{String.valueOf(recipeId)}
        );

        if (cursor.moveToFirst()) {
            do {
                Ingredient ingredient = new Ingredient(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        cursor.getString(cursor.getColumnIndexOrThrow("qrCode")),
                        cursor.getDouble(cursor.getColumnIndexOrThrow("quantity")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("recipeId"))
                );
                ingredients.add(ingredient);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return ingredients;
    }
}

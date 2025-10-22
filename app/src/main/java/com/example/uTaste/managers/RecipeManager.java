package com.example.uTaste.managers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.uTaste.model.Recipe;
import com.example.uTaste.util.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class RecipeManager {

    private DatabaseHelper dbHelper;

    public RecipeManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Ajouter une recette
    public long addRecipe(String name, String description, String imagePath) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("description", description);
        values.put("imagePath", imagePath);

        long id = db.insert(DatabaseHelper.TABLE_RECIPES, null, values);
        db.close();
        return id;
    }

    // Modifier une recette
    public int updateRecipe(int id, String name, String description, String imagePath) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("description", description);
        values.put("imagePath", imagePath);

        int rows = db.update(DatabaseHelper.TABLE_RECIPES, values, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // Supprimer une recette
    public int deleteRecipe(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_RECIPES, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // Obtenir toutes les recettes
    public List<Recipe> getAllRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_RECIPES, null);
        if (cursor.moveToFirst()) {
            do {
                Recipe recipe = new Recipe(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("description")),
                        cursor.getString(cursor.getColumnIndexOrThrow("imagePath"))
                );
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return recipes;
    }
}
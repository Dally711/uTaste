package com.example.uTaste.managers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.uTaste.model.RecipeSales;
import com.example.uTaste.model.Sale;
import com.example.uTaste.util.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class SaleManager {

    private final DatabaseHelper dbHelper;

    public SaleManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Insérer une vente
    public long addSale(int recipeId, String date, int rating, String comment, int quantity) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("recipeId", recipeId);
        values.put("date", date);
        values.put("rating", rating);
        values.put("comment", comment);
        values.put("quantity", quantity);

        long id = db.insert(DatabaseHelper.TABLE_SALES, null, values);
        db.close();
        return id;
    }

    // Obtenir toutes les ventes
    public List<Sale> getSalesForRecipe(int recipeId) {
        List<Sale> sales = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_SALES,
                new String[]{"id", "recipeId", "date", "rating", "comment", "quantity"},
                "recipeId = ?",
                new String[]{String.valueOf(recipeId)},
                null, null, "date DESC"
        );

        if (cursor != null) {
            while (cursor.moveToNext()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
                int rating = cursor.getInt(cursor.getColumnIndexOrThrow("rating"));
                String comment = cursor.getString(cursor.getColumnIndexOrThrow("comment"));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));

                sales.add(new Sale(id, recipeId, date, rating, comment, quantity));
            }
            cursor.close();
        }

        db.close();
        return sales;
    }

    public List<RecipeSales> getSalesSummary() {
        List<RecipeSales> summaries = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query =
                "SELECT r.id AS recipeId, r.name AS recipeName, r.imagePath AS imagePath, " +
                        "COUNT(s.id) AS saleCount, " +
                        "COALESCE(AVG(s.rating), 0) AS avgRating " +
                        "FROM " + DatabaseHelper.TABLE_RECIPES + " r " +
                        "LEFT JOIN " + DatabaseHelper.TABLE_SALES + " s " +
                        "ON r.id = s.recipeId " +
                        "GROUP BY r.id, r.name, r.imagePath " +
                        "ORDER BY r.name ASC";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                int recipeId = cursor.getInt(cursor.getColumnIndexOrThrow("recipeId"));
                String recipeName = cursor.getString(cursor.getColumnIndexOrThrow("recipeName"));
                int saleCount = cursor.getInt(cursor.getColumnIndexOrThrow("saleCount"));
                float avgRating = cursor.getFloat(cursor.getColumnIndexOrThrow("avgRating"));
                String imagePath = cursor.getString(cursor.getColumnIndexOrThrow("imagePath"));

                summaries.add(new RecipeSales(recipeId, recipeName, saleCount, avgRating, imagePath
                ));
            }
            cursor.close();
        }

        db.close();
        return summaries;
    }

}

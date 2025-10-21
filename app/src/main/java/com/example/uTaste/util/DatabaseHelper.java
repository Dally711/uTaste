
package com.example.uTaste.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "uTaste.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_USERS = "users";
    public static final String TABLE_RECIPES = "recipes";
    public static final String TABLE_INGREDIENTS = "ingredients";

    public DatabaseHelper(Context context){
        super(context,DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        // Table Users
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" + "id INTEGER PRIMARY KEY AUTO-INCREMENT," + "email TEXT UNIQUE," + "password TEXT," + "role TEXT," + "firstName TEXT," + "lastName TEXT)");

        // Table Recipes
        db.execSQL("CREATE TABLE " + TABLE_RECIPES + " (" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "name TEXT UNIQUE," + "description TEXT," + "imagePath TEXT)");

        // Table Ingredients
        db.execSQL("CREATE TABLE " + TABLE_INGREDIENTS + " (" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "title TEXT," + "qrCode TEXT," + "quantity REAL," + "recipeId INTEGER," + "FOREIGN KEY(recipeId) REFERENCES " + TABLE_RECIPES + "(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INGREDIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // Réinitialisation complète (fonction Admin)
    public void resetDatabase(SQLiteDatabase db) {
        onUpgrade(db, DATABASE_VERSION, DATABASE_VERSION);
    }
}
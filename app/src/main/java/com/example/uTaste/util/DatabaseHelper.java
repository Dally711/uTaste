
package com.example.uTaste.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;

import com.example.uTaste.managers.IngredientManager;
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "uTaste.db";
    private static final int DATABASE_VERSION = 5;

    public static final String TABLE_USERS = "users";
    public static final String TABLE_RECIPES = "recipes";
    public static final String TABLE_INGREDIENTS = "ingredients";

    private final Context context;
    public DatabaseHelper(Context context){
        super(context,DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        // Table Users
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "email TEXT UNIQUE," + "password TEXT," + "role TEXT," + "firstName TEXT," + "lastName TEXT)");

        // Table Recipes
        db.execSQL("CREATE TABLE " + TABLE_RECIPES + " (" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "name TEXT UNIQUE," + "description TEXT," + "imagePath TEXT)");

        // Table Ingredients (liés à la recipe)
        db.execSQL("CREATE TABLE " + TABLE_INGREDIENTS + " (" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "title TEXT," + "description TEXT," + "qrCode TEXT," + "quantity TEXT," + "recipeId INTEGER," + "FOREIGN KEY(recipeId) REFERENCES " + TABLE_RECIPES + "(id))");

        // Table des ingrédients prédéfinis (disponibles via QR code)
        db.execSQL("CREATE TABLE MasterIngredients (" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "title TEXT," + "description TEXT," + "qrCode TEXT UNIQUE)");

        // Ajout d'ingrédients prédéfinis
        db.execSQL("INSERT INTO MasterIngredients (title, description, qrCode) VALUES" +
                "('Tomato', 'Fresh tomato miam', 'QR_TOM123')," +
                "('Garlic', 'Yes garlic', 'QR_GAR001')," +
                "('Beef Wellington', 'Cook for 30-35 min', 'QR_BWEL25')," +
                "('Salad', 'Wash before serving', 'QR_SLD998')," +
                "('Tomato sauce', 'Put on pizza before oven', 'QR_TSAU777');");

        // Génération des codes QR pour les ingrédients ci-haut
        generatePredefinedQRCodes();
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INGREDIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS MasterIngredients");
        onCreate(db);
    }


    // Supprime uniquement les tables des recettes et ingrédients ainsi que les utilisateurs non-admin
    public void partialReset(SQLiteDatabase db) {
        db.execSQL("DELETE FROM " + TABLE_RECIPES);
        db.execSQL("DELETE FROM " + TABLE_INGREDIENTS);
        db.execSQL("DELETE FROM users WHERE role != 'Administrator'");
    }

    // Génération automatique des codes QR en format visuel
    private void generatePredefinedQRCodes() {
        IngredientManager qrManager = new IngredientManager(context);

        // Liste des codes prédéfinis à transformer en images
        String[] codes = {"QR_TOM123", "QR_GAR001", "QR_BWEL25", "QR_SLD998", "QR_TSAU777"};

        for (String code : codes) {
            // Crée une image QR pour chaque code et la sauvegarde
            Bitmap qrImage = qrManager.generateQrCode(code);
            if (qrImage != null) {
                qrManager.saveQrImage(qrImage, code);
            }
        }
    }
}
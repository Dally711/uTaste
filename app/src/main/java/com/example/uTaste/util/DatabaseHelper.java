package com.example.uTaste.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;

import com.example.uTaste.managers.IngredientManager;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "uTaste.db";
    private static final int DATABASE_VERSION = 12;

    public static final String TABLE_USERS = "users";
    public static final String TABLE_RECIPES = "recipes";
    public static final String TABLE_INGREDIENTS = "ingredients";
    public static final String TABLE_SALES = "sales";
    
    private final Context context;

    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    // Réinitialise le mot de passe à 'default123'
    public void resetPassword(String email) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("UPDATE users SET password = ? WHERE email = ?", new Object[]{"default123", email});
        db.close();
    }

    // Met à jour le rôle d’un utilisateur
    public void updateUserRole(String email, String newRole) {
        SQLiteDatabase db = getWritableDatabase();
        // On force la première lettre en majuscule pour correspondre au format des rôles dans la BD
        String formattedRole = newRole.substring(0, 1).toUpperCase() + newRole.substring(1).toLowerCase();
        db.execSQL("UPDATE users SET role = ? WHERE email = ?", new Object[]{formattedRole, email});
        db.close();
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        // Table Users
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT UNIQUE," +
                "password TEXT," +
                "role TEXT," +
                "firstName TEXT," +
                "lastName TEXT)");

        // Table Recipes
        db.execSQL("CREATE TABLE " + TABLE_RECIPES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT UNIQUE," +
                "description TEXT," +
                "imagePath TEXT)");

        // Table Ingredients
        db.execSQL("CREATE TABLE " + TABLE_INGREDIENTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "description TEXT," +
                "qrCode TEXT," +
                "barcode TEXT," +
                "quantity TEXT," +
                "nutritionInfo TEXT," +
                "recipeId INTEGER," +
                "FOREIGN KEY(recipeId) REFERENCES " + TABLE_RECIPES + "(id))");

        // Table Sales 
        db.execSQL("CREATE TABLE " + TABLE_SALES + " (" +
                 "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "recipeId INTEGER NOT NULL," +
                "date TEXT," +
                "rating INTEGER," +
                "comment TEXT," +
                "quantity INTEGER," +
                "FOREIGN KEY(recipeId) REFERENCES " + TABLE_RECIPES + "(id)" +
                ")");

        // Table des ingrédients prédéfinis
        db.execSQL("CREATE TABLE MasterIngredients (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "description TEXT," +
                "qrCode TEXT UNIQUE," +
                "barcode TEXT)");

        // Ingrédients prédéfinis
        db.execSQL("INSERT INTO MasterIngredients (title, description, qrCode, barcode) VALUES" +
                "('Tomato', 'Fresh tomato miam', '10022405', '10022405')," + //Fresh tomatoes
                "('Garlic', 'Yes garlic', '0060383885908', '0060383885908')," + //Fresh garlic (Rooster brand)
                "('Beef Wellington', 'Cook for 30-35 min', '4088600078243', '4088600078243')," + // Wellington beef from Aldi's
                "('Salad', 'Wash before serving', '3083680994606', '3083680994606')," +  //Salad mix
                "('Tomato sauce', 'Put on pizza before oven', '8076809513722', '8076809513722');"); // Barilla Basilico Tomato Sauce

        generatePredefinedQRCodes();
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INGREDIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS MasterIngredients");
        onCreate(db);
    }

    // Supprime uniquement les tables des recettes, ingrédients et les utilisateurs non-admin
    public void partialReset(SQLiteDatabase db) {
        db.execSQL("DELETE FROM " + TABLE_RECIPES);
        db.execSQL("DELETE FROM " + TABLE_INGREDIENTS);
        db.execSQL("DELETE FROM users WHERE role != 'Administrator'");
    }

    // Génération automatique des codes QR en format visuel
    private void generatePredefinedQRCodes() {
        IngredientManager qrManager = new IngredientManager(context);
        String[] codes = {"QR_TOM123", "QR_GAR001", "QR_BWEL25", "QR_SLD998", "QR_TSAU777"};
        for (String code : codes) {
            Bitmap qrImage = qrManager.generateQrCode(code);
            if (qrImage != null) {
                qrManager.saveQrImage(qrImage, code);
            }
        }
    }
}

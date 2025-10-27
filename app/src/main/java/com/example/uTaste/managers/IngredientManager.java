package com.example.uTaste.managers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Color;

import com.example.uTaste.model.Ingredient;
import com.example.uTaste.util.DatabaseHelper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class IngredientManager {

    private DatabaseHelper dbHelper;
    private Context context;

    public IngredientManager(Context context) {
        dbHelper = new DatabaseHelper(context);
        this.context = context;
    }

    // Génère un code QR en image Bitmap
    public Bitmap generateQrCode(String texte) {
        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = writer.encode(texte, BarcodeFormat.QR_CODE, 300, 300);
            Bitmap bitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.RGB_565);
            for (int x = 0; x < 300; x++) {
                for (int y = 0; y < 300; y++) {
                    bitmap.setPixel(x, y, bitMatrix.get(x, y) ? Color.BLACK : Color.WHITE);
                }
            }
            return bitmap;
        } catch (WriterException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Sauvegarde le code QR en fichier image PNG
    public String saveQrImage(Bitmap bitmap, String nomFichier) {
        File fichier = new File(context.getFilesDir(), nomFichier + ".png");
        try (FileOutputStream out = new FileOutputStream(fichier)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
            return fichier.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Recherche un ingrédient prédéfini par QR code
    public Ingredient findPredefinedIngredientByQr(String qrCode) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Ingredient ingr = null;

        Cursor cursor = db.rawQuery("SELECT * FROM MasterIngredients WHERE qrCode = ?", new String[]{qrCode});
        if (cursor.moveToFirst()) {
            ingr = new Ingredient();
            ingr.setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
            ingr.setDescription(cursor.getString(cursor.getColumnIndexOrThrow("description")));
            ingr.setQrCode(cursor.getString(cursor.getColumnIndexOrThrow("qrCode")));
        }
        cursor.close();
        db.close();
        return ingr;
    }

    // Vérifie si un ingrédient avec ce code QR existe déjà pour une recette
    public boolean ingredientExistsForRecipe(String qrCode, int recipeId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id FROM " + DatabaseHelper.TABLE_INGREDIENTS + " WHERE qrCode = ? AND recipeId = ?",
                new String[]{qrCode, String.valueOf(recipeId)}
        );
        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }

    // Ajout d'un ingrédient MANUELLEMENT ou depuis code QR)
    public long addIngredient(String titre, String description, String qrCode, String quantite, int recipeId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues valeurs = new ContentValues();

        String finalQrPath = qrCode;

        // Si c’est un ingrédient prédéfini (ex: QR_GAR001, QR_TOM123, etc.), on garde le même code QR
        if (qrCode != null && qrCode.startsWith("QR_")) {
            // On conserve le code QR original sans générer une nouvelle image
        }
        // Si aucun code QR n'est fourni → on en génère un automatiquement
        else if (qrCode == null || qrCode.isEmpty()) {
            String texteQr = "Ingrédient: " + titre + " | Quantité: " + quantite + " | RecetteID: " + recipeId;
            Bitmap qrBitmap = generateQrCode(texteQr);
            if (qrBitmap != null) {
                finalQrPath = saveQrImage(qrBitmap, "qr_" + System.currentTimeMillis());
            } else {
                finalQrPath = texteQr;
            }
        }
        // Sinon (code QR personnalisé non prédéfini) → on crée une image
        else {
            Bitmap qrBitmap = generateQrCode(qrCode);
            if (qrBitmap != null) {
                finalQrPath = saveQrImage(qrBitmap, "qr_" + System.currentTimeMillis());
            }
        }

        // Enregistrement dans la base de données
        valeurs.put("title", titre);
        valeurs.put("description", description);
        valeurs.put("qrCode", finalQrPath);
        valeurs.put("quantity", quantite);
        valeurs.put("recipeId", recipeId);

        long id = db.insert(DatabaseHelper.TABLE_INGREDIENTS, null, valeurs);
        db.close();
        return id;
    }

    // Met à jour la quantité d'un ingrédient
    public int modifyIngredientQuantity(int ingredientId, String nouvelleQuantite) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues valeurs = new ContentValues();
        valeurs.put("quantity", nouvelleQuantite);

        int lignes = db.update(DatabaseHelper.TABLE_INGREDIENTS, valeurs, "id=?", new String[]{String.valueOf(ingredientId)});
        db.close();
        return lignes;
    }

    // Supprime un ingrédient
    public int deleteIngredient(int ingredientId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int lignes = db.delete(DatabaseHelper.TABLE_INGREDIENTS, "id=?", new String[]{String.valueOf(ingredientId)});
        db.close();
        return lignes;
    }

    // Récupère tous les ingrédients liés à une recette
    public List<Ingredient> getIngredientsForRecipe(int recipeId) {
        List<Ingredient> ingredients = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_INGREDIENTS + " WHERE recipeId = ?", new String[]{String.valueOf(recipeId)});
        if (cursor.moveToFirst()) {
            do {
                Ingredient ingredient = new Ingredient(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        cursor.getString(cursor.getColumnIndexOrThrow("description")),
                        cursor.getString(cursor.getColumnIndexOrThrow("qrCode")),
                        cursor.getString(cursor.getColumnIndexOrThrow("quantity")),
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

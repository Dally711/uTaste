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

    // Generate a QR code image as a Bitmap
    private Bitmap generateQrCode(String text) {
        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, 300, 300);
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

    // Save the Bitmap QR code as a PNG file and return its path
    private String saveQrImage(Bitmap bitmap, String fileName) {
        File file = new File(context.getFilesDir(), fileName + ".png");
        try (FileOutputStream out = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
            return file.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Add a new ingredient (automatically generates a QR code image)
    public long addIngredient(String title, String qrCode, String quantity, int recipeId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        // 1. Generate the text to encode in the QR code
        String qrData = (qrCode != null && !qrCode.isEmpty())
                ? qrCode
                : "Ingredient: " + title + " | Quantity: " + quantity + " | RecipeID: " + recipeId;

        // 2. Create and save the QR code image
        Bitmap qrBitmap = generateQrCode(qrData);
        String qrPath = null;
        if (qrBitmap != null) {
            qrPath = saveQrImage(qrBitmap, "qr_" + System.currentTimeMillis());
        }

        // 3. Save ingredient in the database
        values.put("title", title);
        values.put("qrCode", qrPath != null ? qrPath : qrData);
        values.put("quantity", quantity);
        values.put("recipeId", recipeId);

        long id = db.insert(DatabaseHelper.TABLE_INGREDIENTS, null, values);
        db.close();
        return id;
    }

    // Update ingredient quantity
    public int updateIngredientQuantity(int ingredientId, String newQuantity) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("quantity", newQuantity);

        int rows = db.update(DatabaseHelper.TABLE_INGREDIENTS, values, "id=?", new String[]{String.valueOf(ingredientId)});
        db.close();
        return rows;
    }

    // Delete ingredient
    public int deleteIngredient(int ingredientId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_INGREDIENTS, "id=?", new String[]{String.valueOf(ingredientId)});
        db.close();
        return rows;
    }

    // Get all ingredients for a given recipe
    public List<Ingredient> getIngredientsForRecipe(int recipeId) {
        List<Ingredient> ingredients = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_INGREDIENTS + " WHERE recipeId = ?", new String[]{String.valueOf(recipeId)});
        if (cursor.moveToFirst()) {
            do {
                Ingredient ingredient = new Ingredient(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("title")),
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

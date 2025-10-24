package com.example.uTaste;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.app.AlertDialog;

import com.example.uTaste.managers.IngredientManager;
import com.example.uTaste.model.Ingredient;

import java.util.List;

public class IngredientActivity extends AppCompatActivity {

    private IngredientManager ingredientManager;
    private ListView ingredientListView;
    private List<Ingredient> ingredientList;
    private ArrayAdapter<String> adapter;
    private int recipeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredient);

        ingredientManager = new IngredientManager(this);
        ingredientListView = findViewById(R.id.ingredientListView);
        Button addButton = findViewById(R.id.addIngredientButton);

        recipeId = getIntent().getIntExtra("recipeId", -1);

        loadIngredients();

        addButton.setOnClickListener(v -> showAddIngredientDialog(recipeId));
        ingredientListView.setOnItemClickListener((parent, view, position, id) -> {
            Ingredient ing = ingredientList.get(position);
            showIngredientDetailsDialog(ing);
        });
    }

    private void loadIngredients() {
        ingredientList = ingredientManager.getIngredientsForRecipe(recipeId);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                ingredientList.stream()
                        .map(i -> i.getTitle() + " (" + i.getQuantity() + ")")
                        .toArray(String[]::new));
        ingredientListView.setAdapter(adapter);
    }

    private void showAddIngredientDialog(int recipeId) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_ingredient, null);

        EditText titleInput = dialogView.findViewById(R.id.ingredientTitleInput);
        EditText qrInput = dialogView.findViewById(R.id.ingredientQrInput);
        EditText quantityInput = dialogView.findViewById(R.id.ingredientQuantityInput);
        Spinner unitSpinner = dialogView.findViewById(R.id.unitSpinner);

        new AlertDialog.Builder(this)
                .setTitle("Add Ingredient")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String title = titleInput.getText().toString().trim();
                    String qrCode = qrInput.getText().toString().trim();
                    String quantityStr = quantityInput.getText().toString().trim();
                    String unit = unitSpinner.getSelectedItem().toString();

                    if (title.isEmpty() || quantityStr.isEmpty()) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    String quantityWithUnit = quantityStr + " " + unit;
                    ingredientManager.addIngredient(title, qrCode, quantityWithUnit, recipeId);
                    loadIngredients();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showIngredientDetailsDialog(Ingredient ingredient) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_view_ingredient, null);

        TextView nameText = dialogView.findViewById(R.id.dialogIngredientName);
        TextView qtyText = dialogView.findViewById(R.id.dialogIngredientQuantity);
        ImageView qrImage = dialogView.findViewById(R.id.dialogQrImage);

        nameText.setText(ingredient.getTitle());
        qtyText.setText("Quantity: " + ingredient.getQuantity());

        if (ingredient.getQrCode() != null && ingredient.getQrCode().endsWith(".png")) {
            Bitmap qrBitmap = BitmapFactory.decodeFile(ingredient.getQrCode());
            if (qrBitmap != null) {
                qrImage.setImageBitmap(qrBitmap);
            } else {
                qrImage.setImageResource(android.R.drawable.ic_menu_report_image);
            }
        } else {
            qrImage.setImageResource(android.R.drawable.ic_menu_report_image);
        }

        new AlertDialog.Builder(this)
                .setTitle("Ingredient Details")
                .setView(dialogView)
                .setPositiveButton("OK", null)
                .setNeutralButton("Edit quantity", (dialog, which) -> showEditQuantityDialog(ingredient))
                .setNegativeButton("Delete", (dialog, which) -> {
                    ingredientManager.deleteIngredient(ingredient.getId());
                    loadIngredients();
                })
                .show();
    }

    private void showEditQuantityDialog(Ingredient ingredient) {
        EditText input = new EditText(this);
        input.setHint("New quantity (with unit)");

        new AlertDialog.Builder(this)
                .setTitle("Edit Quantity")
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newQty = input.getText().toString().trim();
                    ingredientManager.updateIngredientQuantity(ingredient.getId(), newQty);
                    loadIngredients();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

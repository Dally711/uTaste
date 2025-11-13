package com.example.uTaste;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.app.AlertDialog;

import com.example.uTaste.managers.IngredientManager;
import com.example.uTaste.api.NutritionParser;
import com.example.uTaste.model.Ingredient;

// Librairies ZXing pour le scan de QR codes
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class IngredientActivity extends AppCompatActivity {

    private IngredientManager ingredientManager;
    private ListView ingredientListView;
    private List<Ingredient> ingredientList;
    private ArrayAdapter<String> adapter;
    private int recipeId;
    private String scannedQrCode = null; // Stocke temporairement le QR scanné

    private Button scanBarcodeButton;
    private TextView scannedCodeText;
    // Lanceur du scanner QR
    private final ActivityResultLauncher<ScanOptions> qrScannerLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    scannedQrCode = result.getContents();
                    Toast.makeText(this, "QR Code scanned: " + scannedQrCode, Toast.LENGTH_SHORT).show();

                    // Recherche automatique d’un ingrédient prédéfini correspondant
                    Ingredient predefined = ingredientManager.findPredefinedIngredientByQr(scannedQrCode);
                    if (predefined != null) {
                        // Ajout automatique de l’ingrédient prédéfini à la recette
                        ingredientManager.addIngredient(
                                predefined.getTitle(),
                                predefined.getDescription(),
                                predefined.getQrCode(),
                                "100 %",
                                recipeId,
                                null
                        );
                        Toast.makeText(this, predefined.getTitle() + " added automatically!", Toast.LENGTH_SHORT).show();
                        loadIngredients();
                    } else {
                        Toast.makeText(this, "QR not recognized. Please add manually.", Toast.LENGTH_LONG).show();
                    }
                }
            });

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    String scannedBarcode = result.getContents();
                    scannedCodeText.setText("Scanned barcode: " + scannedBarcode);
                    Toast.makeText(this, "Barcode scanned: " + scannedBarcode, Toast.LENGTH_SHORT).show();

                    //Requête à OpenFoodFacts
                    new Thread(() -> {
                        try {
                            String apiUrl = "https://world.openfoodfacts.org/api/v2/product/" + scannedBarcode + ".json";
                            URL url = new URL(apiUrl);
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            connection.setRequestMethod("GET");

                            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                            StringBuilder response = new StringBuilder();
                            String line;
                            while ((line = reader.readLine()) != null) {
                                response.append(line);
                            }
                            reader.close();

                            JSONObject json = new JSONObject(response.toString());

                            // Check product
                            if (!json.has("product")) {
                                runOnUiThread(() ->
                                        Toast.makeText(this, "No 'product' field found in API response", Toast.LENGTH_SHORT).show());
                                return;
                            }

                            JSONObject product = json.getJSONObject("product");
                            String name = product.optString("product_name", "Unknown Product");
                            String brand = product.optString("brands", "No brand");
                            String desc = brand.isEmpty() ? "Scanned product" : name + " (" + brand + ")";

                            JSONObject nutriments = product.optJSONObject("nutriments");
                            StringBuilder nutritionInfo = new StringBuilder();

                            if (nutriments != null) {
                                nutritionInfo.append("Nutrition per 100g:\n");
                                nutritionInfo.append("• Energy: ").append(nutriments.optString("energy-kcal_100g", "N/A")).append(" kcal\n");
                                nutritionInfo.append("• Fat: ").append(nutriments.optString("fat_100g", "N/A")).append(" g\n");
                                nutritionInfo.append("• Carbohydrates: ").append(nutriments.optString("carbohydrates_100g", "N/A")).append(" g\n");
                                nutritionInfo.append("• Proteins: ").append(nutriments.optString("proteins_100g", "N/A")).append(" g\n");
                                nutritionInfo.append("• Salt: ").append(nutriments.optString("salt_100g", "N/A")).append(" g");
                            } else {
                                nutritionInfo.append("No nutrition data available.");
                            }

                            String nutritionTEXT = nutritionInfo.toString();

                            runOnUiThread(() -> {
                                Ingredient ingredient = new Ingredient();
                                ingredient.setTitle(name);
                                ingredient.setDescription(desc);
                                ingredient.setNutritionInfo(nutritionTEXT);
                                ingredient.setBarcode(scannedBarcode);
                                ingredient.setQrCode(null);
                                ingredient.setQuantity("1 unit");
                                ingredient.setRecipeId(recipeId);

                                ingredientManager.addIngredient(
                                        ingredient.getTitle(),
                                        ingredient.getDescription(),
                                        ingredient.getQrCode(),
                                        ingredient.getQuantity(),
                                        recipeId,
                                        ingredient.getNutritionInfo()
                                );

                                Toast.makeText(this, name + " added with nutrition info!", Toast.LENGTH_LONG).show();
                                loadIngredients();
                            });

                        } catch (Exception e) {
                            e.printStackTrace();
                            runOnUiThread(() ->
                                    Toast.makeText(this, "Error fetching or parsing product info: " + e.getMessage(), Toast.LENGTH_LONG).show());

                        }
                    }).start();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredient);

        ingredientManager = new IngredientManager(this);
        ingredientListView = findViewById(R.id.ingredientListView);
        Button addButton = findViewById(R.id.addIngredientButton);

        scanBarcodeButton = findViewById(R.id.scanBarcodeButton);
        scannedCodeText = findViewById(R.id.scannedCodeText);

        scanBarcodeButton.setOnClickListener(v -> {
            ScanOptions options = new ScanOptions();
            options.setPrompt("Scan a product barcode");
            options.setBeepEnabled(true);
            options.setOrientationLocked(false);
            options.setBarcodeImageEnabled(true);
            options.setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES); // barcodes only
            barcodeLauncher.launch(options);
        });

        recipeId = getIntent().getIntExtra("recipeId", -1);
        android.util.Log.d("DB_DEBUG", "IngredientActivity started with recipeId=" + recipeId);

        // Charger les ingrédients au démarrage
        loadIngredients();

        // Bouton pour ouvrir la fenêtre d’ajout
        addButton.setOnClickListener(v -> showAddOptionDialog());

        // Clic sur un ingrédient → détails
        ingredientListView.setOnItemClickListener((parent, view, position, id) -> {
            Ingredient ing = ingredientList.get(position);
            showIngredientDetailsDialog(ing);
        });
    }

    // Charge tous les ingrédients liés à la recette
    private void loadIngredients() {
        ingredientList = ingredientManager.getIngredientsForRecipe(recipeId);

        if (ingredientList == null || ingredientList.isEmpty()) {
            Toast.makeText(this, "No ingredients found for this recipe.", Toast.LENGTH_SHORT).show();
            ingredientListView.setAdapter(null);
            return;
        }

        List<String> displayList = new ArrayList<>();
        for (Ingredient i : ingredientList) {
            displayList.add(i.getTitle() + " - " + i.getQuantity());
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        ingredientListView.setAdapter(adapter);
    }

    // Affiche une boîte de choix : Scan ou ajout manuel
    private void showAddOptionDialog() {
        String[] options = {"Scan QR Code", "Add Manually"};

        new AlertDialog.Builder(this)
                .setTitle("Add Ingredient")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        // Ouvre la caméra pour le scan
                        ScanOptions scanOptions = new ScanOptions();
                        scanOptions.setPrompt("Scan an ingredient QR code");
                        scanOptions.setBeepEnabled(true);
                        scanOptions.setOrientationLocked(true);
                        qrScannerLauncher.launch(scanOptions);
                    } else {
                        // Ouvre le formulaire manuel
                        showAddIngredientDialog(recipeId);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Affiche la boîte de dialogue pour ajouter un ingrédient manuellement
    private void showAddIngredientDialog(int recipeId) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_ingredient, null);

        EditText titleInput = dialogView.findViewById(R.id.ingredientTitleInput);
        EditText descInput = dialogView.findViewById(R.id.ingredientDescriptionInput);
        EditText qrInput = dialogView.findViewById(R.id.ingredientQrInput);
        EditText quantityInput = dialogView.findViewById(R.id.ingredientQuantityInput);
        Spinner unitSpinner = dialogView.findViewById(R.id.unitSpinner);

        // Configuration du Spinner d’unités (inclut %)
        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                this, R.array.quantity_units, android.R.layout.simple_spinner_item);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unitSpinner.setAdapter(spinnerAdapter);

        new AlertDialog.Builder(this)
                .setTitle("Add Ingredient Manually")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String title = titleInput.getText().toString().trim();
                    String desc = descInput.getText().toString().trim();
                    String qrCode = qrInput.getText().toString().trim();
                    String quantityStr = quantityInput.getText().toString().trim();
                    String unit = unitSpinner.getSelectedItem().toString();

                    if (title.isEmpty() || quantityStr.isEmpty()) {
                        Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    String quantityWithUnit = quantityStr + " " + unit;

                    // Ajout manuel (génère un QR si non fourni)
                    ingredientManager.addIngredient(title, desc, qrCode, quantityWithUnit, recipeId, null);
                    Toast.makeText(this, "Manual ingredient added", Toast.LENGTH_SHORT).show();
                    loadIngredients();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Affiche les détails d’un ingrédient (titre, quantité et QR visuel)
    private void showIngredientDetailsDialog(Ingredient ingredient) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_view_ingredient, null);

        TextView nameText = dialogView.findViewById(R.id.dialogIngredientName);
        TextView qtyText = dialogView.findViewById(R.id.dialogIngredientQuantity);
        ImageView qrImage = dialogView.findViewById(R.id.dialogQrImage);

        nameText.setText(ingredient.getTitle());
        qtyText.setText("Quantity: " + ingredient.getQuantity());

        // Si c’est un ingrédient prédéfini (QR_TOM123, QR_GAR001, etc.)
        if (ingredient.getQrCode() != null && ingredient.getQrCode().startsWith("QR_")) {
            int imageResId = 0;

            switch (ingredient.getQrCode()) {
                case "QR_TOM123":
                    imageResId = R.drawable.qr_tom123;
                    break;
                case "QR_GAR001":
                    imageResId = R.drawable.qr_gar001;
                    break;
                case "QR_BWEL25":
                    imageResId = R.drawable.qr_bwel25;
                    break;
                case "QR_SLD998":
                    imageResId = R.drawable.qr_sld998;
                    break;
                case "QR_TSAU777":
                    imageResId = R.drawable.qr_tsau777;
                    break;
            }

            if (imageResId != 0) {
                qrImage.setImageResource(imageResId);
            } else {
                qrImage.setImageResource(android.R.drawable.ic_menu_report_image);
            }

        } else if (ingredient.getQrCode() != null && ingredient.getQrCode().endsWith(".png")) {
            // Sinon, on tente de charger le QR image généré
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
                .setPositiveButton("View Nutrition Info", (dialog, which) -> showNutritionDialog(ingredient.getNutritionInfo()))
                .setNeutralButton("Edit", (dialog, which) -> showEditIngredientDialog(ingredient))
                .setNegativeButton("Delete", (dialog, which) -> {
                    ingredientManager.deleteIngredient(ingredient.getId());
                    loadIngredients();
                })
                .show();
    }

    // Permet de modifier les informations d’un ingrédient existant
    private void showEditIngredientDialog(Ingredient ingredient) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_ingredient, null);

        EditText titleInput = dialogView.findViewById(R.id.ingredientTitleInput);
        EditText descInput = dialogView.findViewById(R.id.ingredientDescriptionInput);
        EditText qrInput = dialogView.findViewById(R.id.ingredientQrInput);
        EditText quantityInput = dialogView.findViewById(R.id.ingredientQuantityInput);
        Spinner unitSpinner = dialogView.findViewById(R.id.unitSpinner);

        // Spinner setup (inclu %)
        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                this, R.array.quantity_units, android.R.layout.simple_spinner_item);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unitSpinner.setAdapter(spinnerAdapter);

        // Préremplit les champs après le scannage
        titleInput.setText(ingredient.getTitle());
        descInput.setText(ingredient.getDescription());
        qrInput.setText(ingredient.getQrCode());

        String[] qtyParts = ingredient.getQuantity().split(" ");
        if (qtyParts.length > 0) quantityInput.setText(qtyParts[0]);
        if (qtyParts.length > 1) {
            int position = spinnerAdapter.getPosition(qtyParts[1]);
            if (position >= 0) {
                unitSpinner.setSelection(position);
            }
        }

        new AlertDialog.Builder(this)
                .setTitle("Edit Ingredient")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newTitle = titleInput.getText().toString().trim();
                    String newDesc = descInput.getText().toString().trim();
                    String newQr = qrInput.getText().toString().trim();
                    String newQty = quantityInput.getText().toString().trim();
                    String unit = unitSpinner.getSelectedItem().toString();

                    String qtyWithUnit = newQty + " " + unit;

                    ingredientManager.addIngredient(newTitle, newDesc, newQr, qtyWithUnit, recipeId, ingredient.getNutritionInfo());
                    loadIngredients();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showNutritionDialog(String nutritionInfo){
        if (nutritionInfo == null || nutritionInfo.isEmpty()){
            Toast.makeText(this, "No nutrition info avaible.", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
            .setTitle("Nutrition Information")
            .setMessage(nutritionInfo)
            .setPositiveButton("OK", null)
            .show();
    }

}

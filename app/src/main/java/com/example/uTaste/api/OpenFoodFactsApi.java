package com.example.uTaste.api;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

public class OpenFoodFactsApi {

    private static final String BASE_URL = "https://world.openfoodfacts.org/api/v2/product/";

    public static JSONObject getNutritionInfo(String barcode) throws Exception {
        OkHttpClient client = new OkHttpClient();
        String url = BASE_URL + barcode + ".json";

        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new Exception("Erreur HTTP : " + response);
            }
            String jsonData = response.body().string();
            return new JSONObject(jsonData);
        }
    }
}

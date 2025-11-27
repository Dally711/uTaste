package com.example.uTaste;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.uTaste.model.Recipe;

import java.util.List;
import java.util.Map;

public class SellerRecipeListAdapter extends ArrayAdapter<Recipe> {

    private final Context context;
    private final List<Recipe> recipes;
    private final Map<Integer, Double> caloriesByRecipeId;

    public SellerRecipeListAdapter(Context context,
                                   List<Recipe> recipes,
                                   Map<Integer, Double> caloriesByRecipeId) {
        super(context, 0, recipes);
        this.context = context;
        this.recipes = recipes;
        this.caloriesByRecipeId = caloriesByRecipeId;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_recipe_seller, parent, false);
        }

        Recipe recipe = recipes.get(position);

        TextView nameText = convertView.findViewById(R.id.textRecipeNameSeller);
        TextView descriptionText = convertView.findViewById(R.id.textRecipeDescriptionSeller);
        TextView caloriesText = convertView.findViewById(R.id.textRecipeCaloriesSeller);

        nameText.setText(recipe.getName());
        descriptionText.setText(recipe.getDescription());

        double calories = 0.0;
        if (caloriesByRecipeId != null &&
                caloriesByRecipeId.containsKey(recipe.getId())) {
            calories = caloriesByRecipeId.get(recipe.getId());
        }

        String caloriesLabel = String.format("Bilan calorique : %.1f kcal", calories);
        caloriesText.setText(caloriesLabel);

        return convertView;
    }
}

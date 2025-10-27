package com.example.uTaste;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.uTaste.model.Recipe;

import java.util.List;

public class RecipeListAdapter extends ArrayAdapter<Recipe> {

    private Context context;
    private List<Recipe> recipes;

    public RecipeListAdapter(Context context, List<Recipe> recipes) {
        super(context, 0, recipes);
        this.context = context;
        this.recipes = recipes;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_recipe, parent, false);
        }

        Recipe recipe = recipes.get(position);

        TextView nameText = convertView.findViewById(R.id.recipeNameText);
        TextView descriptionText = convertView.findViewById(R.id.recipeDescriptionText);
        ImageView imageView = convertView.findViewById(R.id.recipeImageView);

        // Set text content
        nameText.setText(recipe.getName());
        descriptionText.setText(recipe.getDescription());

        // Load drawable image by name stored in database
        int resId = context.getResources()
                .getIdentifier(recipe.getImagePath(), "drawable", context.getPackageName());

        if (resId != 0) {
            imageView.setImageResource(resId);
        } else {
            imageView.setImageResource(android.R.drawable.ic_menu_report_image);
        }

        return convertView;
    }
}

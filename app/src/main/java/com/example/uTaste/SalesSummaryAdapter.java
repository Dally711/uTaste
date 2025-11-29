package com.example.uTaste;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.example.uTaste.model.RecipeSales;

import java.util.List;
import java.util.Locale;

public class SalesSummaryAdapter extends ArrayAdapter<RecipeSales> {

    private final Context context;
    private final List<RecipeSales> summaries;

    public SalesSummaryAdapter(Context context, List<RecipeSales> summaries) {
        super(context, 0, summaries);
        this.context = context;
        this.summaries = summaries;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_sales_summary, parent, false);
        }

        RecipeSales summary = summaries.get(position);

        TextView nameText = convertView.findViewById(R.id.textSalesRecipeName);
        TextView avgRatingText = convertView.findViewById(R.id.textSalesAverageRating);
        RatingBar ratingBar = convertView.findViewById(R.id.ratingBarSummary);
        TextView countText = convertView.findViewById(R.id.textSalesCount);
        ImageView imageView = convertView.findViewById(R.id.imageRecipe); // <-- AJOUT

        String name = summary.getRecipeName();
        float average = summary.getAverageRating();
        int count = summary.getSaleCount();
        String imagePath = summary.getImagePath(); // <-- AJOUT

        nameText.setText(name);

        // Note numérique : "4.5"
        avgRatingText.setText(String.format(Locale.US, "%.1f", average));

        // Étoiles
        ratingBar.setRating(average);

        // Texte avis
        countText.setText("— " + count + " avis");

        // Affichage de l’image
        if (imagePath != null && !imagePath.isEmpty()) {

            // Enlever les extensions
            String imageName = imagePath
                    .replace(".jpg", "")
                    .replace(".jpeg", "")
                    .replace(".png", "");

            int resId = context.getResources().getIdentifier(
                    imageName,
                    "drawable",
                    context.getPackageName()
            );

            if (resId != 0)
                imageView.setImageResource(resId);
            else
                imageView.setImageResource(R.drawable.uottawa_logo); // fallback
        }

        return convertView;
    }
}

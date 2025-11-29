package com.example.uTaste;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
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

        String name = summary.getRecipeName();
        float average = summary.getAverageRating();   // ex: 4.5
        int count = summary.getSaleCount();           // ex: 2

        nameText.setText(name);

        // Note numérique (4.5)
        avgRatingText.setText(String.format(Locale.US, "%.1f", average));

        // Étoiles
        ratingBar.setRating(average);

        // Texte : — 2 avis
        if (count <= 1)
            countText.setText("— " + count + " avis");
        else
            countText.setText("— " + count + " avis");

        return convertView;
    }
}

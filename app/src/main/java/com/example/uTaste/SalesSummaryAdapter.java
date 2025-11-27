package com.example.uTaste;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.uTaste.model.RecipeSalesSummary;

import java.util.List;

public class SalesSummaryAdapter extends ArrayAdapter<RecipeSalesSummary> {

    private final Context context;
    private final List<RecipeSalesSummary> summaries;

    public SalesSummaryAdapter(Context context, List<RecipeSalesSummary> summaries) {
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

        RecipeSalesSummary summary = summaries.get(position);

        TextView nameText = convertView.findViewById(R.id.textSalesRecipeName);
        TextView countText = convertView.findViewById(R.id.textSalesCount);
        TextView avgRatingText = convertView.findViewById(R.id.textSalesAverageRating);

        nameText.setText(summary.getRecipeName());

        String countLabel = "Ventes : " + summary.getSaleCount();
        countText.setText(countLabel);

        String avgLabel = String.format("Note moyenne : %.1f", summary.getAverageRating());
        avgRatingText.setText(avgLabel);

        return convertView;
    }
}

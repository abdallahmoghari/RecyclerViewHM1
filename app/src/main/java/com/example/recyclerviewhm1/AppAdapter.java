package com.example.recyclerviewhm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

@SuppressWarnings("ALL")
public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {

    private final List<AppItem> appList;

    public AppAdapter(List<AppItem> appList) {
        this.appList = appList;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_app, parent, false);

        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        AppItem item = appList.get(position);

        holder.rankText.setText(String.valueOf(item.getRank()));
        holder.iconImage.setImageResource(item.getIconImage());
        holder.titleText.setText(item.getTitle());
        holder.categoryText.setText(item.getCategory());
        holder.ratingText.setText(item.getRating() + " ★");

        updateTextView(holder.sizeText, item.getSize());
        updateTextView(holder.eventText, item.getEvent());
        updateTextView(holder.endText, item.getEndText());
    }

    @Override
    public int getItemCount() {
        return appList.size();
    }

    private void updateTextView(TextView textView, String text) {
        if (text == null || text.isEmpty()) {
            textView.setVisibility(View.GONE);
        } else {
            textView.setVisibility(View.VISIBLE);
            textView.setText(text);
        }
    }

    static class AppViewHolder extends RecyclerView.ViewHolder {

        TextView rankText;
        ImageView iconImage;
        TextView titleText;
        TextView categoryText;
        TextView ratingText;
        TextView sizeText;
        TextView eventText;
        TextView endText;

        public AppViewHolder(@NonNull View itemView) {
            super(itemView);

            rankText = itemView.findViewById(R.id.rankText);
            iconImage = itemView.findViewById(R.id.iconImage);
            titleText = itemView.findViewById(R.id.titleText);
            categoryText = itemView.findViewById(R.id.categoryText);
            ratingText = itemView.findViewById(R.id.ratingText);
            sizeText = itemView.findViewById(R.id.sizeText);
            eventText = itemView.findViewById(R.id.eventText);
            endText = itemView.findViewById(R.id.endText);
        }
    }
}
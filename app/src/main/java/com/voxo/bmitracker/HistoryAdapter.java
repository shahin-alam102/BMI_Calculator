package com.voxo.bmitracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<BMIEntity> historyList;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault());

    public HistoryAdapter(List<BMIEntity> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BMIEntity entity = historyList.get(position);

        String date = dateFormat.format(new Date(entity.getTimestamp()));
        holder.tvDate.setText(date);
        holder.tvBMI.setText(String.format("%.1f", entity.getBmi()));
        holder.tvWeight.setText(entity.getWeight() + " kg");
        holder.tvHeight.setText(entity.getHeight() + " cm");
        holder.tvCategory.setText(entity.getCategory());

        // ক্যাটাগরি অনুযায়ী রং সেট করা
        if (entity.getCategory().contains("স্বাভাবিক")) {
            holder.tvCategory.setTextColor(0xFF4CAF50);
        } else if (entity.getCategory().contains("অপর্যাপ্ত")) {
            holder.tvCategory.setTextColor(0xFF2196F3);
        } else if (entity.getCategory().contains("অধিক")) {
            holder.tvCategory.setTextColor(0xFFFF9800);
        } else {
            holder.tvCategory.setTextColor(0xFFF44336);
        }
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvBMI, tvWeight, tvHeight, tvCategory;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvBMI = itemView.findViewById(R.id.tvBMI);
            tvWeight = itemView.findViewById(R.id.tvWeight);
            tvHeight = itemView.findViewById(R.id.tvHeight);
            tvCategory = itemView.findViewById(R.id.tvCategory);
        }
    }
}
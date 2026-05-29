package com.example.bmitracker.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bmitracker.R;
import com.example.bmitracker.model.BmiRecord;
import com.example.bmitracker.utils.BmiCalculator;

import java.util.List;

/**
 * RecyclerView Adapter for displaying BMI history entries.
 * Each row is a CardView showing: name, BMI value, category, date.
 */
public class BmiRecordAdapter extends RecyclerView.Adapter<BmiRecordAdapter.ViewHolder> {

    private final List<BmiRecord> records;

    public BmiRecordAdapter(List<BmiRecord> records) {
        this.records = records;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bmi_record, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BmiRecord record = records.get(position);

        // Populate text fields
        holder.tvName.setText(record.getName());
        holder.tvBmiValue.setText(String.format("%.1f", record.getBmi()));
        holder.tvCategory.setText(record.getCategory());
        holder.tvDetails.setText(
                String.format("Height: %.1f cm  |  Weight: %.1f kg", record.getHeight(), record.getWeight())
        );
        holder.tvTimestamp.setText(record.getTimestamp());

        // Tint the BMI badge with the category colour
        String colorHex = BmiCalculator.getCategoryColorHex(record.getBmi());
        int color = Color.parseColor(colorHex);
        holder.tvBmiValue.setTextColor(color);
        holder.tvCategory.setTextColor(color);

        // Subtle left-border tint on card via background tint
        holder.cardView.setCardBackgroundColor(Color.parseColor("#1E2A3A"));
    }

    @Override
    public int getItemCount() {
        return records.size();
    }

    // ---- ViewHolder ----

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvName, tvBmiValue, tvCategory, tvDetails, tvTimestamp;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView     = itemView.findViewById(R.id.cardRecord);
            tvName       = itemView.findViewById(R.id.tvRecordName);
            tvBmiValue   = itemView.findViewById(R.id.tvRecordBmi);
            tvCategory   = itemView.findViewById(R.id.tvRecordCategory);
            tvDetails    = itemView.findViewById(R.id.tvRecordDetails);
            tvTimestamp  = itemView.findViewById(R.id.tvRecordTimestamp);
        }
    }
}

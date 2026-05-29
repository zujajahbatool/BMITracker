package com.example.bmitracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bmitracker.adapter.BmiRecordAdapter;
import com.example.bmitracker.model.BmiRecord;
import com.example.bmitracker.utils.HistoryManager;

import java.util.List;

/**
 * HistoryActivity — displays all saved BMI records in a RecyclerView.
 *
 * Each record is shown as a CardView (inflated by BmiRecordAdapter).
 * The user can also clear the entire history via a confirmation dialog.
 */
public class HistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView tvEmpty;
    private Button btnClearHistory;

    private HistoryManager historyManager;
    private BmiRecordAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        historyManager = new HistoryManager(this);

        bindViews();
        setupRecyclerView();
        setupListeners();
    }

    private void bindViews() {
        recyclerView     = findViewById(R.id.recyclerHistory);
        tvEmpty          = findViewById(R.id.tvEmptyHistory);
        btnClearHistory  = findViewById(R.id.btnClearHistory);

        // Back button in toolbar
        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        List<BmiRecord> records = historyManager.getHistory();

        if (records.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            tvEmpty.setVisibility(View.VISIBLE);
            btnClearHistory.setVisibility(View.GONE);
            return;
        }

        tvEmpty.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);
        btnClearHistory.setVisibility(View.VISIBLE);

        adapter = new BmiRecordAdapter(records);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void setupListeners() {
        btnClearHistory.setOnClickListener(v -> confirmClear());
    }

    private void confirmClear() {
        new AlertDialog.Builder(this)
                .setTitle("Clear History")
                .setMessage("Are you sure you want to delete all BMI records?")
                .setPositiveButton("Clear", (dialog, which) -> {
                    historyManager.clearHistory();
                    Toast.makeText(this, "History cleared.", Toast.LENGTH_SHORT).show();
                    finish(); // go back; re-opening would show empty state
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

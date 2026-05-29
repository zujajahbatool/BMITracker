package com.example.bmitracker;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.airbnb.lottie.LottieAnimationView;
import com.example.bmitracker.model.BmiRecord;
import com.example.bmitracker.utils.BmiCalculator;
import com.example.bmitracker.utils.HistoryManager;

/**
 * MainActivity — the BMI calculator screen.
 *
 * Responsibilities:
 *  1. Collect name, height (cm or m), weight from the user.
 *  2. Call BmiCalculator to compute BMI + category.
 *  3. Display result in an animated CardView with a Lottie result animation.
 *  4. Persist the record via HistoryManager.
 *  5. Navigate to HistoryActivity.
 */
public class MainActivity extends AppCompatActivity {

    // Input views
    private EditText etName, etHeight, etWeight;
    private RadioGroup rgHeightUnit;
    private RadioButton rbCm, rbM;

    // Result card views
    private CardView cardResult;
    private TextView tvResultBmi, tvResultCategory, tvResultTip, tvResultName;
    private LottieAnimationView lottieResult;

    // Action buttons
    private Button btnCalculate, btnHistory, btnReset;

    // Utility
    private HistoryManager historyManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        historyManager = new HistoryManager(this);
        bindViews();
        setupListeners();
    }

    // ---- View binding ----

    private void bindViews() {
        etName          = findViewById(R.id.etName);
        etHeight        = findViewById(R.id.etHeight);
        etWeight        = findViewById(R.id.etWeight);
        rgHeightUnit    = findViewById(R.id.rgHeightUnit);
        rbCm            = findViewById(R.id.rbCm);
        rbM             = findViewById(R.id.rbM);

        cardResult      = findViewById(R.id.cardResult);
        tvResultBmi     = findViewById(R.id.tvResultBmi);
        tvResultCategory = findViewById(R.id.tvResultCategory);
        tvResultTip     = findViewById(R.id.tvResultTip);
        tvResultName    = findViewById(R.id.tvResultName);
        lottieResult    = findViewById(R.id.lottieResult);

        btnCalculate    = findViewById(R.id.btnCalculate);
        btnHistory      = findViewById(R.id.btnHistory);
        btnReset        = findViewById(R.id.btnReset);
    }

    // ---- Listeners ----

    private void setupListeners() {
        btnCalculate.setOnClickListener(v -> onCalculateClicked());
        btnHistory.setOnClickListener(v -> openHistory());
        btnReset.setOnClickListener(v -> resetForm());
    }

    // ---- Business Logic ----

    private void onCalculateClicked() {
        String name   = etName.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();
        String weightStr = etWeight.getText().toString().trim();

        // Basic validation
        if (TextUtils.isEmpty(name)) {
            etName.setError("Please enter your name");
            etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(heightStr)) {
            etHeight.setError("Please enter your height");
            etHeight.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(weightStr)) {
            etWeight.setError("Please enter your weight");
            etWeight.requestFocus();
            return;
        }

        try {
            float heightInput = Float.parseFloat(heightStr);
            float weight      = Float.parseFloat(weightStr);

            // Convert height to cm if user chose meters
            float heightCm;
            if (rbM.isChecked()) {
                heightCm = heightInput * 100f;
            } else {
                heightCm = heightInput;
            }

            // Sanity range check
            if (heightCm < 50 || heightCm > 300) {
                etHeight.setError("Enter a realistic height (50–300 cm)");
                return;
            }
            if (weight < 2 || weight > 500) {
                etWeight.setError("Enter a realistic weight (2–500 kg)");
                return;
            }

            // Compute
            float bmi      = BmiCalculator.calculate(heightCm, weight);
            String category = BmiCalculator.getCategory(bmi);
            String tip     = BmiCalculator.getHealthTip(bmi);
            String colorHex = BmiCalculator.getCategoryColorHex(bmi);

            // Save to history
            BmiRecord record = new BmiRecord(name, heightCm, weight, bmi, category);
            historyManager.addRecord(record);

            // Show result card
            showResult(name, bmi, category, tip, colorHex);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void showResult(String name, float bmi, String category, String tip, String colorHex) {
        int color = Color.parseColor(colorHex);

        tvResultName.setText("Result for " + name);
        tvResultBmi.setText(String.format("%.1f", bmi));
        tvResultBmi.setTextColor(color);
        tvResultCategory.setText(category);
        tvResultCategory.setTextColor(color);
        tvResultTip.setText(tip);

        // Show card with animation
        cardResult.setVisibility(View.VISIBLE);
        cardResult.setAlpha(0f);
        cardResult.animate().alpha(1f).setDuration(400).start();

        // Play Lottie result animation
        lottieResult.setVisibility(View.VISIBLE);
        lottieResult.playAnimation();
    }

    private void openHistory() {
        if (!historyManager.hasHistory()) {
            Toast.makeText(this, "No history yet. Calculate a BMI first!", Toast.LENGTH_SHORT).show();
            return;
        }
        startActivity(new Intent(this, HistoryActivity.class));
    }

    private void resetForm() {
        etName.setText("");
        etHeight.setText("");
        etWeight.setText("");
        rbCm.setChecked(true);
        cardResult.setVisibility(View.GONE);
        lottieResult.setVisibility(View.GONE);
        lottieResult.cancelAnimation();
        etName.requestFocus();
    }
}

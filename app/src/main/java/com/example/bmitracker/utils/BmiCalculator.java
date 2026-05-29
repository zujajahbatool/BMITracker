package com.example.bmitracker.utils;

/**
 * Utility class that encapsulates all BMI calculation logic.
 * Mirrors the BMICalculator.java from the original console project
 * but adapted for Android (no console I/O).
 */
public class BmiCalculator {

    // BMI category thresholds (WHO standard)
    private static final float UNDERWEIGHT_MAX  = 18.5f;
    private static final float NORMAL_MAX       = 24.9f;
    private static final float OVERWEIGHT_MAX   = 29.9f;

    /**
     * Calculate BMI given height in cm and weight in kg.
     * Formula: weight / (heightInMeters ^ 2)
     */
    public static float calculate(float heightCm, float weightKg) {
        if (heightCm <= 0 || weightKg <= 0) {
            throw new IllegalArgumentException("Height and weight must be positive values.");
        }
        float heightM = heightCm / 100f;
        return weightKg / (heightM * heightM);
    }

    /**
     * Returns the BMI category string for a given BMI value.
     */
    public static String getCategory(float bmi) {
        if (bmi < UNDERWEIGHT_MAX) {
            return "Underweight";
        } else if (bmi <= NORMAL_MAX) {
            return "Normal Weight";
        } else if (bmi <= OVERWEIGHT_MAX) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    /**
     * Returns a color resource name string for each category,
     * used to tint the result card dynamically.
     */
    public static String getCategoryColorHex(float bmi) {
        if (bmi < UNDERWEIGHT_MAX) {
            return "#F59E0B";   // amber - underweight
        } else if (bmi <= NORMAL_MAX) {
            return "#10B981";   // emerald - normal
        } else if (bmi <= OVERWEIGHT_MAX) {
            return "#F97316";   // orange - overweight
        } else {
            return "#EF4444";   // red - obese
        }
    }

    /**
     * Returns a short health tip for the given BMI category.
     */
    public static String getHealthTip(float bmi) {
        if (bmi < UNDERWEIGHT_MAX) {
            return "Consider increasing caloric intake with nutrient-rich foods and consult a dietitian.";
        } else if (bmi <= NORMAL_MAX) {
            return "Great work! Maintain your healthy weight with a balanced diet and regular exercise.";
        } else if (bmi <= OVERWEIGHT_MAX) {
            return "Moderate exercise 30 min/day and reducing processed foods can help you reach a healthy BMI.";
        } else {
            return "Please consult a healthcare professional for a personalised weight management plan.";
        }
    }
}

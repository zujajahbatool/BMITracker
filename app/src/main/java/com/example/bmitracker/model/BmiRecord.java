package com.example.bmitracker.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Model class representing a single BMI calculation record.
 * Stores name, height, weight, bmi value, category, and timestamp.
 */
public class BmiRecord {

    private String name;
    private float height;   // in cm
    private float weight;   // in kg
    private float bmi;
    private String category;
    private String timestamp;

    // Required for Gson deserialization
    public BmiRecord() {}

    public BmiRecord(String name, float height, float weight, float bmi, String category) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.bmi = bmi;
        this.category = category;
        this.timestamp = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                .format(new Date());
    }

    // --- Getters ---

    public String getName() { return name; }

    public float getHeight() { return height; }

    public float getWeight() { return weight; }

    public float getBmi() { return bmi; }

    public String getCategory() { return category; }

    public String getTimestamp() { return timestamp; }
}

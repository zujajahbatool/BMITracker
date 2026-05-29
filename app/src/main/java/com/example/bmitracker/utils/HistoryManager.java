package com.example.bmitracker.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.bmitracker.model.BmiRecord;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to persist and retrieve BMI history using SharedPreferences.
 * Replaces the ArrayList-in-memory history from the original console project
 * with persistent storage that survives app restarts.
 */
public class HistoryManager {

    private static final String PREFS_NAME = "bmi_prefs";
    private static final String KEY_HISTORY = "bmi_history";

    private final SharedPreferences prefs;
    private final Gson gson;

    public HistoryManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    /** Load the full history list from storage. */
    public List<BmiRecord> getHistory() {
        String json = prefs.getString(KEY_HISTORY, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<BmiRecord>>() {}.getType();
        return gson.fromJson(json, type);
    }

    /** Add a new record to history and persist. */
    public void addRecord(BmiRecord record) {
        List<BmiRecord> history = getHistory();
        history.add(0, record);   // most-recent first
        prefs.edit().putString(KEY_HISTORY, gson.toJson(history)).apply();
    }

    /** Clear all history. */
    public void clearHistory() {
        prefs.edit().remove(KEY_HISTORY).apply();
    }

    /** Returns true when there is at least one record stored. */
    public boolean hasHistory() {
        return !getHistory().isEmpty();
    }
}

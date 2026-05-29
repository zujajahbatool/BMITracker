# BMI Tracker — Android App

A clean, attractive **Android BMI Calculator** app built with Java.  
This is the Android equivalent of the original console-based [BMI-Calculator-Health-Indicator](https://github.com/yogeshkumarsaini/BMI-Calculator-Health-Indicator), rebuilt as a full Android application using only the concepts taught in class.

---

## Requirements

- Android Studio Hedgehog (2023.1) or newer
- Android SDK 34
- Java 8
- Device or emulator running Android 7.0 (API 24) or higher

---

## How to Run

1. **Open** Android Studio → `File → Open` → select the `BMITracker/` folder
2. **Sync** Gradle (Android Studio will prompt automatically)
3. **Run** on an emulator or connected device (`Shift+F10`)

> Lottie animations are bundled in `res/raw/` so they work fully offline.

---

## Concepts Used

| Concept | Where used |
|---|---|
| **Android Layouts** | `activity_splash.xml`, `activity_main.xml`, `activity_history.xml` |
| **Architecture (MVC)** | `model/`, `utils/`, `adapter/` separated from Activities |
| **Android RecyclerView** | `HistoryActivity` — displays all BMI records in a scrollable list |
| **CardView** | Each history record + input + result cards use `CardView` |
| **Lottie Animations** | Splash screen heart-pulse animation + result checkmark animation |
| **Splash Screen** | `SplashActivity` with Lottie + timed navigation to main |

---

## Project Structure

```
BMITracker/
├── app/
│   ├── build.gradle                    ← Dependencies (Lottie, CardView, RecyclerView, Gson)
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/bmitracker/
│       │   ├── SplashActivity.java     ← Lottie splash → navigate to Main
│       │   ├── MainActivity.java       ← BMI calculator UI + result card
│       │   ├── HistoryActivity.java    ← RecyclerView history screen
│       │   ├── model/
│       │   │   └── BmiRecord.java      ← Data model (name, height, weight, bmi, category, date)
│       │   ├── adapter/
│       │   │   └── BmiRecordAdapter.java ← RecyclerView adapter (CardView rows)
│       │   └── utils/
│       │       ├── BmiCalculator.java  ← BMI formula, category, health tip, colour logic
│       │       └── HistoryManager.java ← SharedPreferences + Gson persistence
│       └── res/
│           ├── layout/
│           │   ├── activity_splash.xml
│           │   ├── activity_main.xml
│           │   ├── activity_history.xml
│           │   └── item_bmi_record.xml ← CardView row for RecyclerView
│           ├── drawable/ ...
│           ├── raw/
│           │   ├── splash_health.json  ← Lottie: heartbeat animation
│           │   └── result_check.json   ← Lottie: success checkmark animation
│           ├── font/
│           │   └── poppins_bold.xml    ← Downloadable font (Google Fonts)
│           └── values/
│               ├── colors.xml
│               ├── strings.xml
│               ├── themes.xml
│               └── font_certs.xml
└── settings.gradle
```

---

## BMI Categories

| BMI Range | Category | Colour |
|---|---|---|
| < 18.5 | Underweight | Amber |
| 18.5 – 24.9 | Normal Weight | Emerald |
| 25 – 29.9 | Overweight | Orange |
| >= 30 | Obese | Red |

---

## Architecture (MVC)

```
View          →  XML layouts + Activities
Controller    →  Activities orchestrate inputs and responses
Model         →  BmiRecord.java
Business Logic → BmiCalculator.java (pure Java, no Android deps)
Persistence   →  HistoryManager.java (SharedPreferences + Gson)
Adapter       →  BmiRecordAdapter.java bridges data → RecyclerView
```

---

## Design Choices

- **Deep navy** (`#0D1B2A`) background — easy on the eyes, medical / clinical feel
- **Teal accent** (`#2DD4BF`) — fresh, health-themed highlight colour
- **Poppins Bold** — clean, modern typeface via Google Fonts
- CardViews with `cardElevation` create depth against the dark surface
- Result card fades in with `View.animate()` for a smooth reveal
- Lottie animations keep the splash and result screens lively without images

---

## Changes & Fixes Applied

| Issue | Fix |
|---|---|
| App crash when pressing Back during splash | `Handler`/`Runnable` stored as fields and cancelled in `onDestroy()` |
| R8/minification disabled in release | `minifyEnabled true` + `shrinkResources true` added to release build type |
| `allowBackup="true"` (ADB could copy SharedPreferences data) | Set to `false` in `AndroidManifest.xml` |
| Incomplete ProGuard rules for Gson | Added `TypeToken`, `Gson`, and stream keep rules to `proguard-rules.pro` |
| No `.gitignore` | Standard Android `.gitignore` added |

---

## Author

Mini project for Android Development coursework.  
Based on the original console project concept by [@yogeshkumarsaini](https://github.com/yogeshkumarsaini/BMI-Calculator-Health-Indicator).

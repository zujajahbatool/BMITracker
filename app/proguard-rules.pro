# BMI Tracker ProGuard / R8 rules

# ---- Gson ----
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn sun.misc.**
-keep class com.google.gson.** { *; }
-keep class com.google.gson.stream.** { *; }

# Keep the BmiRecord model intact for Gson serialisation/deserialisation
-keep class com.example.bmitracker.model.** { *; }

# TypeToken anonymous subclasses used in HistoryManager
-keep class * extends com.google.gson.reflect.TypeToken

# ---- Lottie ----
-dontwarn com.airbnb.lottie.**
-keep class com.airbnb.lottie.** { *; }

# ---- General Android ----
-keep public class * extends java.lang.Exception

-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

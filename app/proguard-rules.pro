# R8 rules for the release build (minifyEnabled + shrinkResources).
#
# The app's own classes are kept as they are (names and members): many of them are (de)serialized by Gson by
# field name (networking/model, database/entity, the *.model packages, LocalStorage), found by reflection or
# referenced from layouts. R8 still removes unused library code, which is where most of the dex size is.

-keep class com.lolaspeak.lolaspeak.** { *; }
-keepclassmembers enum * { *; }

-keepattributes Signature,InnerClasses,EnclosingMethod,*Annotation*,Exceptions
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# --- native libraries: their JNI code finds Java/Kotlin classes, fields and methods by name ---------------------
# sherpa-onnx (offline ASR / TTS)
-keep class com.k2fsa.sherpa.onnx.** { *; }
# onnxruntime (pronunciation scoring, tutor)
-keep class ai.onnxruntime.** { *; }
# Vosk (live recognition) via JNA
-keep class org.vosk.** { *; }
-keep class com.sun.jna.** { *; }
-keep class * implements com.sun.jna.** { *; }
-dontwarn java.awt.**
-dontwarn com.sun.jna.**
# ffmpeg-kit
-keep class com.arthenica.** { *; }

# --- Gson -------------------------------------------------------------------------------------------------------
-keep class com.google.gson.reflect.TypeToken { *; }
-keep class * extends com.google.gson.reflect.TypeToken
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer
-keepclassmembers,allowobfuscation class * { @com.google.gson.annotations.SerializedName <fields>; }

# --- Retrofit (suspend functions) -------------------------------------------------------------------------------
-keep,allowobfuscation,allowshrinking interface retrofit2.Call
-keep,allowobfuscation,allowshrinking class retrofit2.Response
-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation

# --- videocache module (slf4j logging) --------------------------------------------------------------------------
-keep class com.danikula.videocache.** { *; }
-dontwarn org.slf4j.**

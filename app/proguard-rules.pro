# Keep icon pack metadata and reflective resource lookups intact
-keepattributes *Annotation*,Signature
-keep class com.glassicon.pack.model.** { *; }
-dontwarn kotlin.**
-dontwarn kotlinx.**

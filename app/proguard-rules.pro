# Firebase компоненттерін R8 жоймасын (Crashlytics, Analytics, Sessions)
-keep class * implements com.google.firebase.components.ComponentRegistrar { <init>(); }
-keep class com.google.firebase.crashlytics.CrashlyticsRegistrar { <init>(); }
-keep class com.google.firebase.sessions.FirebaseSessionsRegistrar { <init>(); }

# Крэш-логта жол нөмірлері мен файл аттары сақталсын
-keepattributes SourceFile,LineNumberTable,*Annotation*
-renamesourcefileattribute SourceFile
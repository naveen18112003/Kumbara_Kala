-if class com.kumbara.kala.data.remote.dto.GeminiContent
-keepnames class com.kumbara.kala.data.remote.dto.GeminiContent
-if class com.kumbara.kala.data.remote.dto.GeminiContent
-keep class com.kumbara.kala.data.remote.dto.GeminiContentJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.kumbara.kala.data.remote.dto.GeminiContent
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.kumbara.kala.data.remote.dto.GeminiContent
-keepclassmembers class com.kumbara.kala.data.remote.dto.GeminiContent {
    public synthetic <init>(java.util.List,java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}

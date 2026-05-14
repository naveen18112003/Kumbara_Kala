-if class com.kumbara.kala.data.remote.dto.GeminiResponsePart
-keepnames class com.kumbara.kala.data.remote.dto.GeminiResponsePart
-if class com.kumbara.kala.data.remote.dto.GeminiResponsePart
-keep class com.kumbara.kala.data.remote.dto.GeminiResponsePartJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.kumbara.kala.data.remote.dto.GeminiResponsePart
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.kumbara.kala.data.remote.dto.GeminiResponsePart
-keepclassmembers class com.kumbara.kala.data.remote.dto.GeminiResponsePart {
    public synthetic <init>(java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}

-if class com.kumbara.kala.data.remote.dto.GeminiResponse
-keepnames class com.kumbara.kala.data.remote.dto.GeminiResponse
-if class com.kumbara.kala.data.remote.dto.GeminiResponse
-keep class com.kumbara.kala.data.remote.dto.GeminiResponseJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.kumbara.kala.data.remote.dto.GeminiResponse
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.kumbara.kala.data.remote.dto.GeminiResponse
-keepclassmembers class com.kumbara.kala.data.remote.dto.GeminiResponse {
    public synthetic <init>(java.util.List,com.kumbara.kala.data.remote.dto.GeminiError,int,kotlin.jvm.internal.DefaultConstructorMarker);
}

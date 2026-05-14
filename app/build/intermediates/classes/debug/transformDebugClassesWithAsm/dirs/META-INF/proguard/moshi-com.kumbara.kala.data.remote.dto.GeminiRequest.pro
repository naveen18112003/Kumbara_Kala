-if class com.kumbara.kala.data.remote.dto.GeminiRequest
-keepnames class com.kumbara.kala.data.remote.dto.GeminiRequest
-if class com.kumbara.kala.data.remote.dto.GeminiRequest
-keep class com.kumbara.kala.data.remote.dto.GeminiRequestJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.kumbara.kala.data.remote.dto.GeminiRequest
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.kumbara.kala.data.remote.dto.GeminiRequest
-keepclassmembers class com.kumbara.kala.data.remote.dto.GeminiRequest {
    public synthetic <init>(java.util.List,com.kumbara.kala.data.remote.dto.GenerationConfig,java.util.List,int,kotlin.jvm.internal.DefaultConstructorMarker);
}

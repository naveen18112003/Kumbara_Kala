-if class com.kumbara.kala.data.remote.dto.GeminiError
-keepnames class com.kumbara.kala.data.remote.dto.GeminiError
-if class com.kumbara.kala.data.remote.dto.GeminiError
-keep class com.kumbara.kala.data.remote.dto.GeminiErrorJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.kumbara.kala.data.remote.dto.GeminiError
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.kumbara.kala.data.remote.dto.GeminiError
-keepclassmembers class com.kumbara.kala.data.remote.dto.GeminiError {
    public synthetic <init>(java.lang.Integer,java.lang.String,java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}

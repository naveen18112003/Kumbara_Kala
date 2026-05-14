-if class com.kumbara.kala.data.remote.dto.GeminiCandidate
-keepnames class com.kumbara.kala.data.remote.dto.GeminiCandidate
-if class com.kumbara.kala.data.remote.dto.GeminiCandidate
-keep class com.kumbara.kala.data.remote.dto.GeminiCandidateJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
-if class com.kumbara.kala.data.remote.dto.GeminiCandidate
-keepnames class kotlin.jvm.internal.DefaultConstructorMarker
-if class com.kumbara.kala.data.remote.dto.GeminiCandidate
-keepclassmembers class com.kumbara.kala.data.remote.dto.GeminiCandidate {
    public synthetic <init>(com.kumbara.kala.data.remote.dto.GeminiResponseContent,java.lang.String,int,kotlin.jvm.internal.DefaultConstructorMarker);
}

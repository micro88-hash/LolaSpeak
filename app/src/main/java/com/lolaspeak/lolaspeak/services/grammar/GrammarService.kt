package com.lolaspeak.lolaspeak.services.grammar;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareInternalUtility;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Credentials;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: GrammarService.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003%&'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J4\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J:\u0010\u0011\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J2\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\u001eJ,\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\"X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarService;", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "listener", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType$GrammarListener;", "setListener", "", "recognizeWithCallback", "filepath", "", "target", "withNativeness", "", "goalText", "isNewRecognition", "startGrammarRecognitionWithCallback", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recognizeText", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wavData", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendRecognizeTextRequest", "requestBody", "Lokhttp3/MultipartBody;", "recognizeGrammar", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "recognizedText", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrammarResultResponse", "recognized", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "RecognizeResponse", "CompareRequest", "TextLengthLimitException", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarService implements GrammarServiceType, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0 = CoroutineScopeKt.MainScope();
    private GrammarServiceType.GrammarListener listener;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
    public void setListener(GrammarServiceType.GrammarListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
    public void recognizeWithCallback(String filepath, String target, boolean withNativeness, String goalText, boolean isNewRecognition) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GrammarService$recognizeWithCallback$1(this, filepath, target, withNativeness, goalText, isNewRecognition, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|(2:(1:(1:(1:(4:12|13|14|15)(2:17|18))(7:19|20|21|22|23|14|15))(15:32|33|34|35|36|37|38|39|40|41|42|(2:44|28)|23|14|15))(4:54|55|56|57)|26)(16:70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|(2:86|28))|58|59|60|61|62))|100|6|(0)(0)|58|59|60|61|62|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0212, code lost:
    
        if (r0 == r4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0150, code lost:
    
        if (r0 != r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ba, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01bb, code lost:
    
        r1 = r1;
        r10 = r23;
        r12 = r24;
        r11 = r25;
        r3 = r26;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startGrammarRecognitionWithCallback(java.lang.String r21, java.lang.String r22, boolean r23, java.lang.String r24, boolean r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.grammar.GrammarService.startGrammarRecognitionWithCallback(java.lang.String, java.lang.String, boolean, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
    public Object recognizeText(String str, boolean z, Continuation<? super String> continuation) {
        String replace$default = StringsKt.replace$default(str, ".wav", "-prepared.wav", false, 4, (Object) null);
        FFmpegKit.execute(" -i " + str + " -ar 16000 -b:a 16k -ac 1 -y " + replace$default);
        File file = new File(replace$default);
        return sendRecognizeTextRequest(new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0).setType(MultipartBody.FORM).addFormDataPart(ShareInternalUtility.STAGING_PARAM, file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse("audio/*"))).build(), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
    public Object recognizeText(byte[] bArr, Continuation<? super String> continuation) {
        return sendRecognizeTextRequest(new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0).setType(MultipartBody.FORM).addFormDataPart(ShareInternalUtility.STAGING_PARAM, "file.wav", RequestBody.INSTANCE.create(bArr, MediaType.INSTANCE.parse("audio/*"), 0, bArr.length)).build(), false);
    }

    private final String sendRecognizeTextRequest(MultipartBody requestBody, boolean isNewRecognition) {
        String str;
        String basic$default = Credentials.basic$default("asr-service-user-31", "asr-service-user-31-pswd", null, 4, null);
        if (isNewRecognition) {
            str = "https://masha.app:8880/recognize";
        } else {
            str = "https://masha.app:8881/recognize";
        }
        Response execute = new OkHttpClient.Builder().connectTimeout(2L, TimeUnit.MINUTES).readTimeout(2L, TimeUnit.MINUTES).writeTimeout(2L, TimeUnit.MINUTES).build().newCall(new Request.Builder().url(str).addHeader(HttpHeaders.AUTHORIZATION, basic$default).post(requestBody).build()).execute();
        Gson gson = new Gson();
        ResponseBody body = execute.body();
        return StringsKt.trim((CharSequence) ((RecognizeResponse) gson.fromJson(body != null ? body.string() : null, RecognizeResponse.class)).getResult()).toString();
    }

    @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
    public Object recognizeGrammar(String str, String str2, boolean z, String str3, Continuation<? super GrammarResult> continuation) {
        String obj = StringsKt.trim((CharSequence) str).toString();
        if (obj.length() == 0) {
            throw new Exception("Recognized text is empty.");
        }
        if (obj.length() > 500) {
            throw new TextLengthLimitException("Text length exceeds the limit of 500 characters.");
        }
        return getGrammarResultResponse(obj, str2, z, str3);
    }

    private final GrammarResult getGrammarResultResponse(String recognized, String target, boolean withNativeness, String goalText) {
        String str;
        Gson create = new GsonBuilder().serializeNulls().create();
        CompareRequest compareRequest = new CompareRequest(recognized, target, goalText);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = create.toJson(compareRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        RequestBody create2 = companion.create(json, MediaType.INSTANCE.parse("application/json; charset=utf-8"));
        String basic$default = Credentials.basic$default("free-speaking-user-13", "free-speaking-user-13-pswd", null, 4, null);
        if (withNativeness) {
            str = "https://masha.app:8882/compare_nativeness";
        } else {
            str = "https://masha.app:8882/compare";
        }
        ResponseBody body = new OkHttpClient.Builder().connectTimeout(2L, TimeUnit.MINUTES).readTimeout(2L, TimeUnit.MINUTES).writeTimeout(2L, TimeUnit.MINUTES).build().newCall(new Request.Builder().url(str).addHeader(HttpHeaders.AUTHORIZATION, basic$default).post(create2).build()).execute().body();
        Object fromJson = create.fromJson(body != null ? body.string() : null, (Class<Object>) GrammarResult.class);
        Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
        return (GrammarResult) fromJson;
    }

    /* compiled from: GrammarService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarService$RecognizeResponse;", "", "result", "", "<init>", "(Ljava/lang/String;)V", "getResult", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class RecognizeResponse {
        private final String result;

        public static /* synthetic */ RecognizeResponse copy$default(RecognizeResponse recognizeResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recognizeResponse.result;
            }
            return recognizeResponse.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        public final RecognizeResponse copy(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new RecognizeResponse(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecognizeResponse) && Intrinsics.areEqual(this.result, ((RecognizeResponse) other).result);
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "RecognizeResponse(result=" + this.result + ")";
        }

        public RecognizeResponse(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

    }

    /* compiled from: GrammarService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarService$CompareRequest;", "", "recognizedSentence", "", "targetSentence", "goalText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRecognizedSentence", "()Ljava/lang/String;", "getTargetSentence", "getGoalText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CompareRequest {

        @SerializedName("goal_text")
        private final String goalText;

        @SerializedName("recognized_sentence")
        private final String recognizedSentence;

        @SerializedName("target_sentence")
        private final String targetSentence;

        public static /* synthetic */ CompareRequest copy$default(CompareRequest compareRequest, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = compareRequest.recognizedSentence;
            }
            if ((i & 2) != 0) {
                str2 = compareRequest.targetSentence;
            }
            if ((i & 4) != 0) {
                str3 = compareRequest.goalText;
            }
            return compareRequest.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRecognizedSentence() {
            return this.recognizedSentence;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTargetSentence() {
            return this.targetSentence;
        }

        /* renamed from: component3, reason: from getter */
        public final String getGoalText() {
            return this.goalText;
        }

        public final CompareRequest copy(String recognizedSentence, String targetSentence, String goalText) {
            Intrinsics.checkNotNullParameter(recognizedSentence, "recognizedSentence");
            return new CompareRequest(recognizedSentence, targetSentence, goalText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompareRequest)) {
                return false;
            }
            CompareRequest compareRequest = (CompareRequest) other;
            return Intrinsics.areEqual(this.recognizedSentence, compareRequest.recognizedSentence) && Intrinsics.areEqual(this.targetSentence, compareRequest.targetSentence) && Intrinsics.areEqual(this.goalText, compareRequest.goalText);
        }

        public int hashCode() {
            int hashCode = this.recognizedSentence.hashCode() * 31;
            String str = this.targetSentence;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.goalText;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "CompareRequest(recognizedSentence=" + this.recognizedSentence + ", targetSentence=" + this.targetSentence + ", goalText=" + this.goalText + ")";
        }

        public CompareRequest(String recognizedSentence, String str, String str2) {
            Intrinsics.checkNotNullParameter(recognizedSentence, "recognizedSentence");
            this.recognizedSentence = recognizedSentence;
            this.targetSentence = str;
            this.goalText = str2;
        }



    }

    /* compiled from: GrammarService.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarService$TextLengthLimitException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TextLengthLimitException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextLengthLimitException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}

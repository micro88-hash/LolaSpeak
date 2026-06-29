package com.lolaspeak.lolaspeak.services.texttospeech;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.facebook.share.internal.ShareInternalUtility;
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService;
import com.revenuecat.purchases.common.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* compiled from: TextToSpeechService.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechService;", "Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechServiceInput;", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "getAudioFile", "Ljava/io/File;", "text", "", "voice", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TextToSpeechService implements TextToSpeechServiceInput {
    private static final String BASE_URL = "https://masha.app:8883";
    private static final String TTS_DIRECTORY = "tts";
    private final WeakReference<Context> context;
    private static final Companion Companion = new Companion(null);
    private static final String LOGIN = "tts-user-01";
    private static final String PASSWORD = "t-t-s-passwd-007";
    private static final String credentials = Credentials.basic$default(LOGIN, PASSWORD, null, 4, null);
    private static final Lazy<OkHttpClient> httpClient$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OkHttpClient httpClient_delegate$lambda$0;
            httpClient_delegate$lambda$0 = TextToSpeechService.httpClient_delegate$lambda$0();
            return httpClient_delegate$lambda$0;
        }
    });
    private static final Lazy<Retrofit> retrofit$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Retrofit retrofit_delegate$lambda$0;
            retrofit_delegate$lambda$0 = TextToSpeechService.retrofit_delegate$lambda$0();
            return retrofit_delegate$lambda$0;
        }
    });
    private static final Lazy<Companion.Service> service$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TextToSpeechService.Companion.Service service_delegate$lambda$0;
            service_delegate$lambda$0 = TextToSpeechService.service_delegate$lambda$0();
            return service_delegate$lambda$0;
        }
    });

    public TextToSpeechService(WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput
    public Object getAudioFile(String str, String str2, Continuation<? super File> continuation) {
        Context context = this.context.get();
        if (context == null) {
            return null;
        }
        Object audioFile = Companion.getAudioFile(context, str2, str, continuation);
        return audioFile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? audioFile : (File) audioFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextToSpeechService.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechService$Companion;", "", "<init>", "()V", "BASE_URL", "", "LOGIN", "PASSWORD", "TTS_DIRECTORY", "credentials", "getAudioFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "voice", "text", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAudioFile", "responseBody", "Lokhttp3/ResponseBody;", "staging", "getTTSFile", "fileName", "generateFileName", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "Lkotlin/Lazy;", "retrofit", "Lretrofit2/Retrofit;", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit$delegate", "service", "Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechService$Companion$Service;", "getService", "()Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechService$Companion$Service;", "service$delegate", "Service", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Companion {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: TextToSpeechService.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bb\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechService$Companion$Service;", "", "downloadAudio", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "credentials", "", "voice", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        interface Service {
            @GET("/tts")
            Object downloadAudio(@Header("Authorization") String str, @Query("gender") String str2, @Query("text") String str3, Continuation<? super Response<ResponseBody>> continuation);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:21|22))(3:23|24|(2:29|(1:31)(1:32))(1:28))|12|(2:16|17)|20))|34|6|7|(0)(0)|12|(3:14|16|17)|20) */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object getAudioFile(android.content.Context r10, java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation<? super java.io.File> r13) {
            /*
                r9 = this;
                boolean r0 = r13 instanceof com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1
                if (r0 == 0) goto L14
                r0 = r13
                com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1 r0 = (com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r13 = r0.label
                int r13 = r13 - r2
                r0.label = r13
                goto L19
            L14:
                com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1 r0 = new com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1
                r0.<init>(r9, r13)
            L19:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L47
                if (r2 != r3) goto L3f
                java.lang.Object r9 = r0.L$4
                java.io.File r9 = (java.io.File) r9
                java.lang.Object r10 = r0.L$3
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r0.L$2
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r0.L$1
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r0.L$0
                android.content.Context r10 = (android.content.Context) r10
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> La8
                goto L8f
            L3f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L47:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.String r13 = r9.generateFileName(r11, r12)     // Catch: java.lang.Exception -> La8
                java.io.File r2 = r9.getTTSFile(r10, r13)     // Catch: java.lang.Exception -> La8
                boolean r5 = r2.exists()     // Catch: java.lang.Exception -> La8
                if (r5 == 0) goto L63
                long r5 = r2.length()     // Catch: java.lang.Exception -> La8
                r7 = 0
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 <= 0) goto L63
                return r2
            L63:
                com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$Service r9 = r9.getService()     // Catch: java.lang.Exception -> La8
                java.lang.String r5 = com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService.access$getCredentials$cp()     // Catch: java.lang.Exception -> La8
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Exception -> La8
                r0.L$0 = r10     // Catch: java.lang.Exception -> La8
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Exception -> La8
                r0.L$1 = r10     // Catch: java.lang.Exception -> La8
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Exception -> La8
                r0.L$2 = r10     // Catch: java.lang.Exception -> La8
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)     // Catch: java.lang.Exception -> La8
                r0.L$3 = r10     // Catch: java.lang.Exception -> La8
                r0.L$4 = r2     // Catch: java.lang.Exception -> La8
                r0.label = r3     // Catch: java.lang.Exception -> La8
                java.lang.Object r13 = r9.downloadAudio(r5, r11, r12, r0)     // Catch: java.lang.Exception -> La8
                if (r13 != r1) goto L8e
                return r1
            L8e:
                r9 = r2
            L8f:
                retrofit2.Response r13 = (retrofit2.Response) r13     // Catch: java.lang.Exception -> La8
                boolean r10 = r13.isSuccessful()     // Catch: java.lang.Exception -> La8
                if (r10 == 0) goto La8
                java.lang.Object r10 = r13.body()     // Catch: java.lang.Exception -> La8
                okhttp3.ResponseBody r10 = (okhttp3.ResponseBody) r10     // Catch: java.lang.Exception -> La8
                if (r10 == 0) goto La8
                com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion r11 = com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService.access$getCompanion$p()     // Catch: java.lang.Exception -> La8
                java.io.File r9 = r11.saveAudioFile(r10, r9)     // Catch: java.lang.Exception -> La8
                return r9
            La8:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService.Companion.getAudioFile(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private final File saveAudioFile(ResponseBody responseBody, File file) {
            try {
                FileOutputStream byteStream = responseBody.byteStream();
                try {
                    InputStream inputStream = byteStream;
                    byteStream = new FileOutputStream(file);
                    try {
                        ByteStreamsKt.copyTo$default(inputStream, byteStream, 0, 2, null);
                        CloseableKt.closeFinally(byteStream, null);
                        CloseableKt.closeFinally(byteStream, null);
                        return file;
                    } finally {
                    }
                } finally {
                }
            } catch (Exception unused) {
                return null;
            }
        }

        private final File getTTSFile(Context context, String fileName) {
            File file = new File(context.getFilesDir(), TextToSpeechService.TTS_DIRECTORY);
            if (!file.exists()) {
                file.mkdirs();
            }
            return new File(file, fileName);
        }

        private final String generateFileName(String voice, String text) {
            String str = voice + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + text;
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] digest = messageDigest.digest(bytes);
            Intrinsics.checkNotNull(digest);
            return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence generateFileName$lambda$0;
                    generateFileName$lambda$0 = TextToSpeechService.Companion.generateFileName$lambda$0(((Byte) obj).byteValue());
                    return generateFileName$lambda$0;
                }
            }, 30, (Object) null) + ".wav";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence generateFileName$lambda$0(byte b) {
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getHttpClient() {
            return (OkHttpClient) TextToSpeechService.httpClient$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Retrofit getRetrofit() {
            Object value = TextToSpeechService.retrofit$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Retrofit) value;
        }

        private final Service getService() {
            Object value = TextToSpeechService.service$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Service) value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient httpClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit retrofit_delegate$lambda$0() {
        return new Retrofit.Builder().baseUrl(BASE_URL).client(Companion.getHttpClient()).addConverterFactory(GsonConverterFactory.create()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Companion.Service service_delegate$lambda$0() {
        return (Companion.Service) Companion.getRetrofit().create(Companion.Service.class);
    }
}

package com.lolaspeak.lolaspeak.services.simplerecognizer;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.vosk.Recognizer;
import org.vosk.android.RecognitionListener;
import org.vosk.android.SpeechService;

/* compiled from: SimpleRecognizer.kt */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\b\u000b*\u0001\u0018\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u0011\u001a\u00020\u00102!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0016J\u0016\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0016\u0010\u0016\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u0016\u0010 \u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/services/simplerecognizer/SimpleRecognizer;", "Lcom/lolaspeak/lolaspeak/services/simplerecognizer/SimpleRecognizerType;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "speechService", "Lorg/vosk/android/SpeechService;", "recognizer", "Lorg/vosk/Recognizer;", "onRecognitionHypothesisListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "hypothesis", "", "setOnRecognitionHypothesisListener", "listener", "start", "targetWords", "", "performStart", "speechListener", "com/lolaspeak/lolaspeak/services/simplerecognizer/SimpleRecognizer$speechListener$1", "Lcom/lolaspeak/lolaspeak/services/simplerecognizer/SimpleRecognizer$speechListener$1;", "processVoskResult", "stop", "cancel", "release", "parseVoskJsonToText", "jsonString", "getGrammar", "words", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SimpleRecognizer implements SimpleRecognizerType {
    private Function1<? super String, Unit> onRecognitionHypothesisListener;
    private Recognizer recognizer;
    private final SimpleRecognizer$speechListener$1 speechListener;
    private SpeechService speechService;

    /* JADX WARN: Type inference failed for: r4v1, types: [com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizer$speechListener$1] */
    public SimpleRecognizer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        VoskModelHelper.initModel$default(VoskModelHelper.INSTANCE, context, null, 2, null);
        this.speechListener = new RecognitionListener() { // from class: com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizer$speechListener$1
            @Override // org.vosk.android.RecognitionListener
            public void onError(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // org.vosk.android.RecognitionListener
            public void onPartialResult(String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // org.vosk.android.RecognitionListener
            public void onTimeout() {
            }

            @Override // org.vosk.android.RecognitionListener
            public void onResult(String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                SimpleRecognizer.this.processVoskResult(hypothesis);
            }

            @Override // org.vosk.android.RecognitionListener
            public void onFinalResult(String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                SimpleRecognizer.this.processVoskResult(hypothesis);
            }
        };
    }

    @Override // com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
    public void setOnRecognitionHypothesisListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRecognitionHypothesisListener = listener;
    }

    @Override // com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
    public void start(List<String> targetWords) {
        Intrinsics.checkNotNullParameter(targetWords, "targetWords");
        performStart(targetWords);
    }

    @Override // com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
    public void start() {
        performStart(CollectionsKt.emptyList());
    }

    private final void performStart(List<String> targetWords) {
        Recognizer recognizer;
        try {
            if (!targetWords.isEmpty()) {
                recognizer = new Recognizer(VoskModelHelper.INSTANCE.getRecognitionModel(), 16000.0f, getGrammar(targetWords));
            } else {
                recognizer = new Recognizer(VoskModelHelper.INSTANCE.getRecognitionModel(), 16000.0f);
            }
            this.recognizer = recognizer;
            SpeechService speechService = new SpeechService(this.recognizer, 16000.0f);
            this.speechService = speechService;
            Intrinsics.checkNotNull(speechService);
            speechService.startListening(this.speechListener);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processVoskResult(String hypothesis) {
        Function1<? super String, Unit> function1;
        String parseVoskJsonToText = parseVoskJsonToText(hypothesis);
        if (parseVoskJsonToText.length() <= 0 || (function1 = this.onRecognitionHypothesisListener) == null) {
            return;
        }
        function1.invoke(parseVoskJsonToText);
    }

    @Override // com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
    public void stop() {
        SpeechService speechService = this.speechService;
        if (speechService != null) {
            speechService.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
    public void cancel() {
        SpeechService speechService = this.speechService;
        if (speechService != null) {
            speechService.cancel();
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizerType
    public void release() {
        cancel();
        SpeechService speechService = this.speechService;
        if (speechService != null) {
            speechService.shutdown();
        }
        this.speechService = null;
    }

    private final String parseVoskJsonToText(String jsonString) {
        String obj = StringsKt.trim((CharSequence) jsonString).toString();
        if (!StringsKt.startsWith$default(obj, "{", false, 2, (Object) null) || !StringsKt.endsWith$default(obj, "}", false, 2, (Object) null)) {
            Log.d("VoskParse", "Input string does not look like a JSON object, returning empty: '" + obj + "'");
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(obj);
            if (jSONObject.has("text")) {
                String optString = jSONObject.optString("text");
                Intrinsics.checkNotNull(optString);
                if (optString.length() > 0) {
                    return optString;
                }
            }
            if (jSONObject.has("partial")) {
                String optString2 = jSONObject.optString("partial");
                Intrinsics.checkNotNull(optString2);
                if (optString2.length() > 0) {
                    return optString2;
                }
            }
            Log.d("VoskParse", "Neither 'text' nor 'partial' key found with non-empty string in JSON, returning empty: " + obj);
            return "";
        } catch (JSONException e) {
            Log.e("VoskParse", "Error parsing JSON string, returning empty: '" + obj + "'", e);
            return "";
        }
    }

    private final String getGrammar(List<String> words) {
        ArrayList arrayList = new ArrayList();
        String str = "[";
        for (String str2 : words) {
            if (str2.length() > 0 && !arrayList.contains(str2)) {
                str = str + "\"" + str2 + "\", ";
                arrayList.add(str2);
            }
        }
        return str + "\"[unk]\"]";
    }
}

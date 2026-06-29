package com.lolaspeak.lolaspeak.services.recognizer;

import android.app.Activity;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback;
import com.arthenica.ffmpegkit.ReturnCode;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.revenuecat.purchases.common.Constants;
import com.sun.jna.Callback;
import io.sentry.SentryEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.vosk.android.RecognitionListener;
import org.vosk.android.SpeechService;

/* compiled from: Recognizer.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001MB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\fH\u0002J#\u0010(\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0002\u0010+J\u001a\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010\f2\u0006\u0010.\u001a\u00020\u0010H\u0002J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u00020%H\u0002J\b\u00101\u001a\u00020%H\u0002J\b\u00102\u001a\u00020%H\u0002J\u0010\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\fH\u0002J0\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u00102\u0006\u00104\u001a\u00020\f2\u0006\u00107\u001a\u00020#2\u0006\u0010\"\u001a\u00020#2\u0006\u00108\u001a\u00020\u0006H\u0016J(\u00105\u001a\u00020%2\u0006\u00109\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u00062\u0006\u00104\u001a\u00020\fH\u0016J0\u0010;\u001a\u00020%2\u0006\u00109\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u00062\u0006\u00104\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0006H\u0002J\b\u0010<\u001a\u00020%H\u0016J\b\u0010=\u001a\u00020%H\u0016J\b\u0010>\u001a\u00020%H\u0016J\u0010\u0010?\u001a\u00020%2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020\fH\u0016J\u0010\u0010B\u001a\u00020%2\u0006\u0010A\u001a\u00020\fH\u0016J\u0010\u0010C\u001a\u00020%2\u0006\u0010A\u001a\u00020\fH\u0016J\u0014\u0010D\u001a\u00020%2\n\u0010E\u001a\u00060Fj\u0002`GH\u0016J\b\u0010H\u001a\u00020%H\u0016J\u0010\u0010I\u001a\u00020%2\u0006\u00107\u001a\u00020#H\u0002J\b\u0010J\u001a\u00020%H\u0002J\b\u0010K\u001a\u00020%H\u0002J\b\u0010L\u001a\u00020%H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000e*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u001aX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/recognizer/Recognizer;", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "Lorg/vosk/android/RecognitionListener;", "activity", "Landroid/app/Activity;", "doNotPermitFirst", "", "<init>", "(Landroid/app/Activity;Z)V", Callback.METHOD_NAME, "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput$Callback;", "filePath", "", "filesDir", "kotlin.jvm.PlatformType", "currentSegmentIndex", "", "speedUpIsNeeded", "recognitionInProcess", "recorder", "Landroid/media/MediaRecorder;", "speechService", "Lorg/vosk/android/SpeechService;", "recognizer", "Lorg/vosk/Recognizer;", "grammarWords", "", "[Ljava/lang/String;", "recognizedWordIndices", "", "endOfSpeechHandler", "Landroid/os/Handler;", "phraseTimeoutHandler", "speechAmplitudeHandler", "endOfSpeechTimeout", "", "initModel", "", "cleanText", "text", "findIndex", "arr", "str", "([Ljava/lang/String;Ljava/lang/String;)I", "speedUpTrack", "path", "index", "startRecording", "getCurrentAmplitude", "stopRecording", "stopAmplitudeTimer", "getGrammar", "phrase", "start", "phraseId", "phraseTimeout", "withRecognition", "fileName", "rateIsSlower", "performStart", "stop", "cancel", "destroy", "setListener", "onPartialResult", "hypothesis", "onResult", "onFinalResult", "onError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onTimeout", "startPhraseTimer", "cancelPhraseTimer", "startEndOfSpeechTimer", "cancelEndOfSpeechTimer", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Recognizer implements RecognizerInput, RecognitionListener {
    private static final int MINIMAL_AMPLITUDE = 2000;
    public static final int PERMISSIONS_REQUEST_RECORD_AUDIO = 1;
    private static final long POLL_INTERVAL_MS = 100;
    private RecognizerInput.Callback callback;
    private int currentSegmentIndex;
    private Handler endOfSpeechHandler;
    private long endOfSpeechTimeout;
    private String filePath;
    private final String filesDir;
    private String[] grammarWords;
    private Handler phraseTimeoutHandler;
    private boolean recognitionInProcess;
    private final Set<Integer> recognizedWordIndices;
    private org.vosk.Recognizer recognizer;
    private MediaRecorder recorder;
    private Handler speechAmplitudeHandler;
    private SpeechService speechService;
    private boolean speedUpIsNeeded;

    @Override // org.vosk.android.RecognitionListener
    public void onTimeout() {
    }

    public Recognizer(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.filePath = "";
        this.filesDir = activity.getFilesDir().getAbsolutePath();
        this.grammarWords = new String[0];
        this.recognizedWordIndices = new HashSet();
        this.endOfSpeechHandler = new Handler(Looper.getMainLooper());
        this.phraseTimeoutHandler = new Handler(Looper.getMainLooper());
        this.speechAmplitudeHandler = new Handler(Looper.getMainLooper());
        if (ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0 && !z) {
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.RECORD_AUDIO"}, 1);
        }
        initModel(activity);
    }

    private final void initModel(Activity activity) {
        VoskModelHelper.INSTANCE.initModel(activity, new Function1() { // from class: com.lolaspeak.lolaspeak.services.recognizer.Recognizer$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit initModel$lambda$0;
                initModel$lambda$0 = Recognizer.initModel$lambda$0(Recognizer.this, (IOException) obj);
                return initModel$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initModel$lambda$0(Recognizer recognizer, IOException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        RecognizerInput.Callback callback = recognizer.callback;
        if (callback != null) {
            callback.onError("Recognition models initialization exception: " + exception.getMessage());
        }
        return Unit.INSTANCE;
    }

    private final String cleanText(String text) {
        List emptyList;
        List emptyList2;
        int i;
        String str = "";
        List<String> split = new Regex(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR).split(new Regex("\\}").replace(new Regex("\\{").replace(new Regex("\n").replace(text, ""), ""), ""), 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        emptyList = CollectionsKt.emptyList();
        String replace = new Regex("\"").replace(((String[]) emptyList.toArray(new String[0]))[1], "");
        int length = replace.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.compare((int) replace.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        String obj = replace.subSequence(i2, length + 1).toString();
        if (this.grammarWords.length == 0) {
            return obj;
        }
        List<String> split2 = new Regex(" ").split(obj, 0);
        if (!split2.isEmpty()) {
            ListIterator<String> listIterator2 = split2.listIterator(split2.size());
            while (listIterator2.hasPrevious()) {
                if (listIterator2.previous().length() != 0) {
                    emptyList2 = CollectionsKt.take(split2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        }
        emptyList2 = CollectionsKt.emptyList();
        String[] strArr = (String[]) emptyList2.toArray(new String[0]);
        int length2 = strArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            int findIndex = findIndex(this.grammarWords, strArr[i3]);
            if (findIndex > -1) {
                if (i3 == findIndex) {
                    this.recognizedWordIndices.add(Integer.valueOf(findIndex));
                } else {
                    int i4 = findIndex + 1;
                    String[] strArr2 = this.grammarWords;
                    if (i4 < strArr2.length && (i = i3 + 1) < strArr.length && Intrinsics.areEqual(strArr2[i4], strArr[i])) {
                        this.recognizedWordIndices.add(Integer.valueOf(findIndex));
                    } else if (findIndex > 0 && i3 > 0 && Intrinsics.areEqual(this.grammarWords[findIndex - 1], strArr[i3 - 1])) {
                        this.recognizedWordIndices.add(Integer.valueOf(findIndex));
                    }
                }
            }
        }
        Iterator it = new TreeSet(this.recognizedWordIndices).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            String[] strArr3 = this.grammarWords;
            Intrinsics.checkNotNull(num);
            str = str + strArr3[num.intValue()] + " ";
        }
        return str;
    }

    private final int findIndex(String[] arr, String str) {
        int length = arr.length;
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(arr[i], str) && !this.recognizedWordIndices.contains(Integer.valueOf(i))) {
                return i;
            }
        }
        return -1;
    }

    private final void speedUpTrack(String path, final int index) {
        final String str = path + ".fastForward.wav";
        FFmpegKit.executeAsync("-i " + path + " -filter:a atempo=1.33334 -vn -y " + str, new FFmpegSessionCompleteCallback() { // from class: com.lolaspeak.lolaspeak.services.recognizer.Recognizer$$ExternalSyntheticLambda1
            @Override // com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback
            public final void apply(FFmpegSession fFmpegSession) {
                Recognizer.speedUpTrack$lambda$0(Recognizer.this, index, str, fFmpegSession);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speedUpTrack$lambda$0(final Recognizer recognizer, final int i, final String str, final FFmpegSession fFmpegSession) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.recognizer.Recognizer$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Recognizer.speedUpTrack$lambda$0$0(FFmpegSession.this, recognizer, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void speedUpTrack$lambda$0$0(FFmpegSession fFmpegSession, Recognizer recognizer, int i, String str) {
        if (ReturnCode.isSuccess(fFmpegSession.getReturnCode())) {
            RecognizerInput.Callback callback = recognizer.callback;
            if (callback != null) {
                callback.onFileRecorded(i, str);
                return;
            }
            return;
        }
        RecognizerInput.Callback callback2 = recognizer.callback;
        if (callback2 != null) {
            callback2.onError("Failed with code " + fFmpegSession.getReturnCode());
        }
    }

    private final void startRecording() {
        stopRecording();
        try {
            MediaRecorder mediaRecorder = new MediaRecorder();
            this.recorder = mediaRecorder;
            Intrinsics.checkNotNull(mediaRecorder);
            mediaRecorder.setAudioSource(1);
            MediaRecorder mediaRecorder2 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder2);
            mediaRecorder2.setOutputFormat(2);
            MediaRecorder mediaRecorder3 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder3);
            mediaRecorder3.setOutputFile(this.filePath);
            MediaRecorder mediaRecorder4 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder4);
            mediaRecorder4.setAudioEncoder(3);
            MediaRecorder mediaRecorder5 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder5);
            mediaRecorder5.setAudioChannels(1);
            MediaRecorder mediaRecorder6 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder6);
            mediaRecorder6.setAudioEncodingBitRate(128000);
            MediaRecorder mediaRecorder7 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder7);
            mediaRecorder7.setAudioSamplingRate(24000);
            MediaRecorder mediaRecorder8 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder8);
            mediaRecorder8.prepare();
            MediaRecorder mediaRecorder9 = this.recorder;
            Intrinsics.checkNotNull(mediaRecorder9);
            mediaRecorder9.start();
            RecognizerInput.Callback callback = this.callback;
            if (callback != null) {
                callback.onRecognitionStart();
            }
            this.speechAmplitudeHandler.postDelayed(new Recognizer$$ExternalSyntheticLambda0(this), 100L);
        } catch (Exception e) {
            RecognizerInput.Callback callback2 = this.callback;
            if (callback2 != null) {
                callback2.onError("Starting recorder exception: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getCurrentAmplitude() {
        int i;
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder == null || !this.recognitionInProcess) {
            return;
        }
        boolean z = false;
        try {
            Intrinsics.checkNotNull(mediaRecorder);
            i = mediaRecorder.getMaxAmplitude();
            if (i > 2000) {
                z = true;
            }
        } catch (Exception unused) {
            i = 0;
        }
        if (z) {
            cancelEndOfSpeechTimer();
            startEndOfSpeechTimer();
        }
        RecognizerInput.Callback callback = this.callback;
        if (callback != null) {
            callback.onUserIsSpeaking(z);
        }
        RecognizerInput.Callback callback2 = this.callback;
        if (callback2 != null) {
            callback2.onUserSpeechAmplitude(i);
        }
        this.speechAmplitudeHandler.postDelayed(new Recognizer$$ExternalSyntheticLambda0(this), 100L);
    }

    private final void stopRecording() {
        stopAmplitudeTimer();
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            try {
                Intrinsics.checkNotNull(mediaRecorder);
                mediaRecorder.stop();
                MediaRecorder mediaRecorder2 = this.recorder;
                Intrinsics.checkNotNull(mediaRecorder2);
                mediaRecorder2.release();
            } catch (Exception unused) {
            }
            this.recorder = null;
        }
    }

    private final void stopAmplitudeTimer() {
        this.speechAmplitudeHandler.removeCallbacksAndMessages(null);
    }

    private final String getGrammar(String phrase) {
        List emptyList;
        ArrayList arrayList = new ArrayList();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = phrase.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> split = new Regex(" ").split(new Regex("\\\"").replace(new Regex("“").replace(new Regex("’").replace(new Regex("\\)").replace(new Regex("\\(").replace(new Regex("\\)").replace(new Regex(",").replace(new Regex("!").replace(new Regex("\\?").replace(new Regex("\\.").replace(lowerCase, ""), ""), ""), ""), ""), ""), ""), "'"), ""), ""), 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        emptyList = CollectionsKt.emptyList();
        String[] strArr = (String[]) emptyList.toArray(new String[0]);
        this.grammarWords = strArr;
        this.recognizedWordIndices.clear();
        String str = "[";
        for (String str2 : strArr) {
            if (str2.length() > 0 && !arrayList.contains(str2)) {
                str = str + "\"" + str2 + "\", ";
                arrayList.add(str2);
            }
        }
        return str + "\"[unk]\"]";
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
    public void start(int phraseId, String phrase, long phraseTimeout, long endOfSpeechTimeout, boolean withRecognition) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        this.endOfSpeechTimeout = endOfSpeechTimeout;
        performStart("recognized_phrase_" + phraseId, phraseId, false, phrase, withRecognition);
        startPhraseTimer(phraseTimeout);
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
    public void start(String fileName, int index, boolean rateIsSlower, String phrase) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        this.endOfSpeechTimeout = 0L;
        performStart(fileName, index, rateIsSlower, phrase, true);
    }

    private final void performStart(String fileName, int index, boolean rateIsSlower, String phrase, boolean withRecognition) {
        if (this.recognitionInProcess) {
            return;
        }
        if (withRecognition && VoskModelHelper.INSTANCE.getRecognitionModel() == null) {
            RecognizerInput.Callback callback = this.callback;
            if (callback != null) {
                callback.onError("Recognition init exception: recognitionModel is null");
                return;
            }
            return;
        }
        this.recognitionInProcess = true;
        this.filePath = this.filesDir + DomExceptionUtils.SEPARATOR + fileName + ".wav";
        this.currentSegmentIndex = index;
        this.speedUpIsNeeded = rateIsSlower;
        startRecording();
        if (withRecognition) {
            try {
                this.recognizer = new org.vosk.Recognizer(VoskModelHelper.INSTANCE.getRecognitionModel(), 16000.0f, getGrammar(phrase));
                SpeechService speechService = new SpeechService(this.recognizer, 16000.0f);
                this.speechService = speechService;
                Intrinsics.checkNotNull(speechService);
                speechService.startListening(this);
            } catch (Exception e) {
                stopRecording();
                RecognizerInput.Callback callback2 = this.callback;
                if (callback2 != null) {
                    callback2.onError("Recognition init exception: " + e.getMessage());
                }
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
    public void stop() {
        cancelPhraseTimer();
        cancelEndOfSpeechTimer();
        if (this.recognitionInProcess) {
            this.recognitionInProcess = false;
            SpeechService speechService = this.speechService;
            if (speechService != null) {
                Intrinsics.checkNotNull(speechService);
                speechService.stop();
            }
            stopRecording();
            if (this.speedUpIsNeeded) {
                speedUpTrack(this.filePath, this.currentSegmentIndex);
                return;
            }
            RecognizerInput.Callback callback = this.callback;
            if (callback != null) {
                callback.onFileRecorded(this.currentSegmentIndex, this.filePath);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
    public void cancel() {
        cancelPhraseTimer();
        cancelEndOfSpeechTimer();
        this.recognitionInProcess = false;
        SpeechService speechService = this.speechService;
        if (speechService != null) {
            Intrinsics.checkNotNull(speechService);
            speechService.cancel();
        }
        stopRecording();
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
    public void destroy() {
        cancelPhraseTimer();
        cancelEndOfSpeechTimer();
        this.recognitionInProcess = false;
        SpeechService speechService = this.speechService;
        if (speechService != null) {
            Intrinsics.checkNotNull(speechService);
            speechService.cancel();
            SpeechService speechService2 = this.speechService;
            Intrinsics.checkNotNull(speechService2);
            speechService2.shutdown();
            this.speechService = null;
        }
        stopRecording();
    }

    @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
    public void setListener(RecognizerInput.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @Override // org.vosk.android.RecognitionListener
    public void onPartialResult(String hypothesis) {
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        RecognizerInput.Callback callback = this.callback;
        if (callback != null) {
            callback.onRecognized(this.currentSegmentIndex, cleanText(hypothesis));
        }
    }

    @Override // org.vosk.android.RecognitionListener
    public void onResult(String hypothesis) {
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        RecognizerInput.Callback callback = this.callback;
        if (callback != null) {
            callback.onRecognized(this.currentSegmentIndex, cleanText(hypothesis));
        }
    }

    @Override // org.vosk.android.RecognitionListener
    public void onFinalResult(String hypothesis) {
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        String cleanText = cleanText(hypothesis);
        RecognizerInput.Callback callback = this.callback;
        if (callback != null) {
            callback.onRecognized(this.currentSegmentIndex, cleanText);
        }
        RecognizerInput.Callback callback2 = this.callback;
        if (callback2 != null) {
            callback2.onFinalResult(this.currentSegmentIndex, cleanText);
        }
    }

    @Override // org.vosk.android.RecognitionListener
    public void onError(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        RecognizerInput.Callback callback = this.callback;
        if (callback != null) {
            callback.onError("Recognition process exception: " + exception.getMessage());
        }
    }

    private final void startPhraseTimer(long phraseTimeout) {
        if (phraseTimeout > 0) {
            this.phraseTimeoutHandler.postDelayed(new Recognizer$$ExternalSyntheticLambda2(this), phraseTimeout);
        }
    }

    private final void cancelPhraseTimer() {
        this.phraseTimeoutHandler.removeCallbacksAndMessages(null);
    }

    private final void startEndOfSpeechTimer() {
        if (this.endOfSpeechTimeout > 0) {
            this.endOfSpeechHandler.postDelayed(new Recognizer$$ExternalSyntheticLambda2(this), this.endOfSpeechTimeout);
        }
    }

    private final void cancelEndOfSpeechTimer() {
        this.endOfSpeechHandler.removeCallbacksAndMessages(null);
    }
}

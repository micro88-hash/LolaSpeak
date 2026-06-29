package com.lolaspeak.lolaspeak.services.grammar;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: GrammarServiceType.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J4\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000bH&J\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J2\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;", "", "setListener", "", "listener", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType$GrammarListener;", "recognizeWithCallback", "filepath", "", "target", "withNativeness", "", "goalText", "isNewRecognition", "recognizeText", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wavData", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recognizeGrammar", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "recognizedText", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GrammarListener", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarServiceType {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String SERVICE_COMPARE_NATIVENESS_PATH = "https://masha.app:8882/compare_nativeness";
    public static final String SERVICE_COMPARE_PASSWORD = "free-speaking-user-13-pswd";
    public static final String SERVICE_COMPARE_PATH = "https://masha.app:8882/compare";
    public static final String SERVICE_COMPARE_USER_NAME = "free-speaking-user-13";
    public static final String SERVICE_RECOGNIZE_PASSWORD = "asr-service-user-31-pswd";
    public static final String SERVICE_RECOGNIZE_PATH = "https://masha.app:8881/recognize";
    public static final String SERVICE_RECOGNIZE_PATH_NEW = "https://masha.app:8880/recognize";
    public static final String SERVICE_RECOGNIZE_USER_NAME = "asr-service-user-31";

    /* compiled from: GrammarServiceType.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType$GrammarListener;", "", "onError", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onRecognized", "textResult", "", "grammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "recognitionDurationSeconds", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface GrammarListener {
        void onError(Exception exception);

        void onRecognized(String textResult, GrammarResult grammarResult, float recognitionDurationSeconds);
    }

    Object recognizeGrammar(String str, String str2, boolean z, String str3, Continuation<? super GrammarResult> continuation);

    Object recognizeText(String str, boolean z, Continuation<? super String> continuation);

    Object recognizeText(byte[] bArr, Continuation<? super String> continuation);

    void recognizeWithCallback(String filepath, String target, boolean withNativeness, String goalText, boolean isNewRecognition);

    void setListener(GrammarListener listener);

    /* compiled from: GrammarServiceType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType$Companion;", "", "<init>", "()V", "SERVICE_RECOGNIZE_PATH", "", "SERVICE_RECOGNIZE_PATH_NEW", "SERVICE_RECOGNIZE_USER_NAME", "SERVICE_RECOGNIZE_PASSWORD", "SERVICE_COMPARE_PATH", "SERVICE_COMPARE_NATIVENESS_PATH", "SERVICE_COMPARE_USER_NAME", "SERVICE_COMPARE_PASSWORD", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String SERVICE_COMPARE_NATIVENESS_PATH = "https://masha.app:8882/compare_nativeness";
        public static final String SERVICE_COMPARE_PASSWORD = "free-speaking-user-13-pswd";
        public static final String SERVICE_COMPARE_PATH = "https://masha.app:8882/compare";
        public static final String SERVICE_COMPARE_USER_NAME = "free-speaking-user-13";
        public static final String SERVICE_RECOGNIZE_PASSWORD = "asr-service-user-31-pswd";
        public static final String SERVICE_RECOGNIZE_PATH = "https://masha.app:8881/recognize";
        public static final String SERVICE_RECOGNIZE_PATH_NEW = "https://masha.app:8880/recognize";
        public static final String SERVICE_RECOGNIZE_USER_NAME = "asr-service-user-31";

        private Companion() {
        }
    }
}

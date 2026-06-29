package com.lolaspeak.lolaspeak.services.pronunciation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PronunciationService.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u001e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u001aX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationService;", "Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;", "Lkotlinx/coroutines/CoroutineScope;", "isBeginnerModel", "", "<init>", "(Z)V", "listener", "Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType$PronunciationListener;", "waitingForRecognitionResult", "serverUrl", "", "setServerUrl", "", "url", "recognize", "filepath", "target", "startServerSideRecognition", "preparedFilepath", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "setListener", "setIsBeginnerModel", "value", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationService implements PronunciationServiceType, CoroutineScope {
    private boolean isBeginnerModel;
    private PronunciationServiceType.PronunciationListener listener;
    private boolean waitingForRecognitionResult;
    private final /* synthetic */ CoroutineScope $$delegate_0 = CoroutineScopeKt.MainScope();
    private String serverUrl = "http://157.245.24.198:81";

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public PronunciationService(boolean z) {
        this.isBeginnerModel = z;
    }

    @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
    public void setServerUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = url;
        if (str.length() == 0) {
            str = "http://157.245.24.198:81";
        }
        this.serverUrl = str;
    }

    @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
    public void recognize(String filepath, String target) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        Intrinsics.checkNotNullParameter(target, "target");
        this.waitingForRecognitionResult = true;
        String replace$default = StringsKt.replace$default(filepath, ".wav", "-prepared.wav", false, 4, (Object) null);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PronunciationService$recognize$1(" -i " + filepath + " -ar 16000 -b:a 16k -ac 1 -y " + replace$default, this, replace$default, target, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01b4, code lost:
    
        if (r0 == r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01b6, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0177, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r14, r15, r4) == r5) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startServerSideRecognition(java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService.startServerSideRecognition(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
    public void cancel() {
        this.waitingForRecognitionResult = false;
    }

    @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
    public void setListener(PronunciationServiceType.PronunciationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
    public void setIsBeginnerModel(boolean value) {
        this.isBeginnerModel = value;
    }
}

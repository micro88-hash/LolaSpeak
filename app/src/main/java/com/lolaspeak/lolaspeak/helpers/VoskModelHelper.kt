package com.lolaspeak.lolaspeak.helpers;

import android.content.Context;
import io.sentry.SentryEvent;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.vosk.Model;
import org.vosk.android.StorageService;

/* compiled from: VoskModelHelper.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/VoskModelHelper;", "", "<init>", "()V", "value", "Lorg/vosk/Model;", "recognitionModel", "getRecognitionModel", "()Lorg/vosk/Model;", "initModel", "", "context", "Landroid/content/Context;", "onError", "Lkotlin/Function1;", "Ljava/io/IOException;", "Lkotlin/ParameterName;", "name", "exception", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VoskModelHelper {
    public static final VoskModelHelper INSTANCE = new VoskModelHelper();
    private static Model recognitionModel;

    private VoskModelHelper() {
    }

    public final Model getRecognitionModel() {
        return recognitionModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initModel$default(VoskModelHelper voskModelHelper, Context context, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        voskModelHelper.initModel(context, function1);
    }

    public final void initModel(Context context, final Function1<? super IOException, Unit> onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (recognitionModel == null) {
            StorageService.unpack(context, "model-en-us", "model", new StorageService.Callback() { // from class: com.lolaspeak.lolaspeak.helpers.VoskModelHelper$$ExternalSyntheticLambda0
                @Override // org.vosk.android.StorageService.Callback
                public final void onComplete(Object obj) {
                    VoskModelHelper.recognitionModel = (Model) obj;
                }
            }, new StorageService.Callback() { // from class: com.lolaspeak.lolaspeak.helpers.VoskModelHelper$$ExternalSyntheticLambda1
                @Override // org.vosk.android.StorageService.Callback
                public final void onComplete(Object obj) {
                    VoskModelHelper.initModel$lambda$1(Function1.this, (IOException) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initModel$lambda$1(Function1 function1, IOException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (function1 != null) {
            function1.invoke(exception);
        }
    }
}

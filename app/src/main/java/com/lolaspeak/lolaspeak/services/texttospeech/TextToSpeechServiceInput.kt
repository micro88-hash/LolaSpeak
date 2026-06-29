package com.lolaspeak.lolaspeak.services.texttospeech;

import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: TextToSpeechServiceInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechServiceInput;", "", "getAudioFile", "Ljava/io/File;", "text", "", "voice", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface TextToSpeechServiceInput {
    Object getAudioFile(String str, String str2, Continuation<? super File> continuation);
}

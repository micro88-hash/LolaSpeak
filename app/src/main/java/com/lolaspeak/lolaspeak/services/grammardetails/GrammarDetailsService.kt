package com.lolaspeak.lolaspeak.services.grammardetails;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: GrammarDetailsService.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsService;", "Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsServiceType;", "<init>", "()V", "getGrammarDetails", "", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;", "sentence", "", "targetSentence", "language", "task", "assignmentText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GrammarDetailsRequest", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsService implements GrammarDetailsServiceType {
    private static final Map<GrammarDetailsRequest, List<GrammarDetailsItem>> cachedGrammarDetails = new LinkedHashMap();

    @Override // com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsServiceType
    public Object getGrammarDetails(String str, String str2, String str3, String str4, String str5, Continuation<? super List<GrammarDetailsItem>> continuation) {
        return CoroutineScopeKt.coroutineScope(new GrammarDetailsService$getGrammarDetails$2(str, str2, str3, str4, str5, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrammarDetailsService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsService$GrammarDetailsRequest;", "", "sentence", "", "targetSentence", "language", "task", "assignmentText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSentence", "()Ljava/lang/String;", "getTargetSentence", "getLanguage", "getTask", "getAssignmentText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class GrammarDetailsRequest {

        @SerializedName("assignment_text")
        private final String assignmentText;
        private final String language;
        private final String sentence;
        private final String targetSentence;
        private final String task;

        public static /* synthetic */ GrammarDetailsRequest copy$default(GrammarDetailsRequest grammarDetailsRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = grammarDetailsRequest.sentence;
            }
            if ((i & 2) != 0) {
                str2 = grammarDetailsRequest.targetSentence;
            }
            if ((i & 4) != 0) {
                str3 = grammarDetailsRequest.language;
            }
            if ((i & 8) != 0) {
                str4 = grammarDetailsRequest.task;
            }
            if ((i & 16) != 0) {
                str5 = grammarDetailsRequest.assignmentText;
            }
            String str6 = str5;
            String str7 = str3;
            return grammarDetailsRequest.copy(str, str2, str7, str4, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSentence() {
            return this.sentence;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTargetSentence() {
            return this.targetSentence;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* renamed from: component4, reason: from getter */
        public final String getTask() {
            return this.task;
        }

        /* renamed from: component5, reason: from getter */
        public final String getAssignmentText() {
            return this.assignmentText;
        }

        public final GrammarDetailsRequest copy(String sentence, String targetSentence, String language, String task, String assignmentText) {
            Intrinsics.checkNotNullParameter(sentence, "sentence");
            Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
            Intrinsics.checkNotNullParameter(language, "language");
            return new GrammarDetailsRequest(sentence, targetSentence, language, task, assignmentText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GrammarDetailsRequest)) {
                return false;
            }
            GrammarDetailsRequest grammarDetailsRequest = (GrammarDetailsRequest) other;
            return Intrinsics.areEqual(this.sentence, grammarDetailsRequest.sentence) && Intrinsics.areEqual(this.targetSentence, grammarDetailsRequest.targetSentence) && Intrinsics.areEqual(this.language, grammarDetailsRequest.language) && Intrinsics.areEqual(this.task, grammarDetailsRequest.task) && Intrinsics.areEqual(this.assignmentText, grammarDetailsRequest.assignmentText);
        }

        public int hashCode() {
            int hashCode = ((((this.sentence.hashCode() * 31) + this.targetSentence.hashCode()) * 31) + this.language.hashCode()) * 31;
            String str = this.task;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.assignmentText;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "GrammarDetailsRequest(sentence=" + this.sentence + ", targetSentence=" + this.targetSentence + ", language=" + this.language + ", task=" + this.task + ", assignmentText=" + this.assignmentText + ")";
        }

        public GrammarDetailsRequest(String sentence, String targetSentence, String language, String str, String str2) {
            Intrinsics.checkNotNullParameter(sentence, "sentence");
            Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
            Intrinsics.checkNotNullParameter(language, "language");
            this.sentence = sentence;
            this.targetSentence = targetSentence;
            this.language = language;
            this.task = str;
            this.assignmentText = str2;
        }





    }
}

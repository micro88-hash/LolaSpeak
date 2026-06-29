package com.lolaspeak.lolaspeak.services.grammardetails;

import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: GrammarDetailsServiceType.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJB\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsServiceType;", "", "getGrammarDetails", "", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;", "sentence", "", "targetSentence", "language", "task", "assignmentText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarDetailsServiceType {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String SERVICE_GRAMMAR_DETAILS_PASSWORD = "free-speaking-user-13-pswd";
    public static final String SERVICE_GRAMMAR_DETAILS_PATH = "http://188.166.94.9:8882/grammar_details";
    public static final String SERVICE_GRAMMAR_DETAILS_USER_NAME = "free-speaking-user-13";

    Object getGrammarDetails(String str, String str2, String str3, String str4, String str5, Continuation<? super List<GrammarDetailsItem>> continuation);

    /* compiled from: GrammarDetailsServiceType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsServiceType$Companion;", "", "<init>", "()V", "SERVICE_GRAMMAR_DETAILS_PATH", "", "SERVICE_GRAMMAR_DETAILS_USER_NAME", "SERVICE_GRAMMAR_DETAILS_PASSWORD", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String SERVICE_GRAMMAR_DETAILS_PASSWORD = "free-speaking-user-13-pswd";
        public static final String SERVICE_GRAMMAR_DETAILS_PATH = "http://188.166.94.9:8882/grammar_details";
        public static final String SERVICE_GRAMMAR_DETAILS_USER_NAME = "free-speaking-user-13";

        private Companion() {
        }
    }
}

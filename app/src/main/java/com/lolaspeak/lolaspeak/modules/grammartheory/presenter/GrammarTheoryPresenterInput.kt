package com.lolaspeak.lolaspeak.modules.grammartheory.presenter;

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import kotlin.Metadata;

/* compiled from: GrammarTheoryPresenterInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/presenter/GrammarTheoryPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentGrammarTheory", "data", "", "presentActivityResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "presentIssueReportModal", "contentId", "", "presentNextButtonState", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarTheoryPresenterInput {
    void close();

    void presentActivityResult(GrammarNextPractice nextPractice);

    void presentGrammarTheory(String data);

    void presentIssueReportModal(int contentId);

    void presentLoaderState(boolean visible);

    void presentNextButtonState(boolean visible);
}

package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor;

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem;
import kotlin.Metadata;

/* compiled from: PhrasePackListInteractorInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/interactor/PhrasePackListInteractorInput;", "", "onResume", "", "requestPhrasePack", "pack", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "close", "requestContentFilterPicker", "contentFilterKind", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "updateContentFilter", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "removeContentFilters", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PhrasePackListInteractorInput {
    void close();

    void onResume();

    void removeContentFilters();

    void requestContentFilterPicker(ContentFilterKind contentFilterKind);

    void requestPhrasePack(PhrasePackListItem pack);

    void updateContentFilter(ContentFilter contentFilter);
}

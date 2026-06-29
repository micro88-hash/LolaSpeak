package com.lolaspeak.lolaspeak.modules.contentfilter.interactor;

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.contentfilter.presenter.ContentFilterPresenterInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterInteractor.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/interactor/ContentFilterInteractor;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/interactor/ContentFilterInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/presenter/ContentFilterPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "contentFilterRequest", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/contentfilter/presenter/ContentFilterPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;)V", "initialize", "", "getCategoryItems", "", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "getLevelItems", "contentFilterSelected", "contentFilter", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterInteractor implements ContentFilterInteractorInput {
    private final ContentFilterRequest contentFilterRequest;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final ContentFilterPresenterInput presenter;

    /* compiled from: ContentFilterInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContentFilterKind.values().length];
            try {
                iArr[ContentFilterKind.LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentFilterKind.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ContentFilterInteractor(ContentFilterPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, ContentFilterRequest contentFilterRequest) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.contentFilterRequest = contentFilterRequest;
    }

    @Override // com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractorInput
    public void initialize() {
        List<ContentFilter> levelItems;
        ContentFilterRequest contentFilterRequest = this.contentFilterRequest;
        if (contentFilterRequest != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[contentFilterRequest.getKind().ordinal()];
            if (i == 1) {
                levelItems = getLevelItems();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                levelItems = getCategoryItems();
            }
            this.presenter.presentContentFilterItems(levelItems);
            return;
        }
        close();
    }

    private final List<ContentFilter> getCategoryItems() {
        List<ContentCategory> categories;
        ContentFilterRequest contentFilterRequest = this.contentFilterRequest;
        if (contentFilterRequest == null || (categories = contentFilterRequest.getCategories()) == null) {
            return CollectionsKt.emptyList();
        }
        List<ContentCategory> list = categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ContentCategory contentCategory : list) {
            arrayList.add(new ContentFilter(ContentFilterKind.CATEGORY, contentCategory.getId(), contentCategory.getCategoryId(), contentCategory.getTitle(), 0, contentCategory.getImage(), 0, 80, null));
        }
        return arrayList;
    }

    private final List<ContentFilter> getLevelItems() {
        EnumEntries<EnglishLevel> entries = EnglishLevel.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (EnglishLevel englishLevel : entries) {
            arrayList.add(new ContentFilter(ContentFilterKind.LEVEL, englishLevel.name(), null, null, englishLevel.getTitleResource(), null, englishLevel.getImageResource(), 44, null));
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractorInput
    public void contentFilterSelected(ContentFilter contentFilter) {
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        this.presenter.closeWithResult(contentFilter);
    }

    @Override // com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractorInput
    public void close() {
        this.presenter.close();
    }
}

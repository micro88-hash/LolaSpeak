package com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsListPresenter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/presenter/JourneySectionsListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/presenter/JourneySectionsListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/activity/JourneySectionsListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentEnglishLevel", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "presentJourneySections", "journeySections", "", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "presentSelectedSectionResult", "selectedSectionId", "", "presentFutureContentHint", "presentCurrentSection", "currentSectionIndex", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionsListPresenter implements JourneySectionsListPresenterInput {
    private final WeakReference<JourneySectionsListActivityInput> activity;

    public JourneySectionsListPresenter(WeakReference<JourneySectionsListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void close() {
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void presentLoaderState(boolean visible) {
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void presentEnglishLevel(EnglishLevel currentEnglishLevel) {
        Intrinsics.checkNotNullParameter(currentEnglishLevel, "currentEnglishLevel");
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.displayEnglishLevel(currentEnglishLevel);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void presentJourneySections(List<JourneySectionsListItem> journeySections) {
        Intrinsics.checkNotNullParameter(journeySections, "journeySections");
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.displayJourneySections(journeySections);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void presentSelectedSectionResult(int selectedSectionId) {
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.displaySelectedSectionResult(selectedSectionId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void presentFutureContentHint() {
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.displayFutureContentHint();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenterInput
    public void presentCurrentSection(int currentSectionIndex) {
        JourneySectionsListActivityInput journeySectionsListActivityInput = this.activity.get();
        if (journeySectionsListActivityInput != null) {
            journeySectionsListActivityInput.displayCurrentSection(currentSectionIndex);
        }
    }
}

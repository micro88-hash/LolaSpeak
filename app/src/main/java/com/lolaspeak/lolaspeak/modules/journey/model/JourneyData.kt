package com.lolaspeak.lolaspeak.modules.journey.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnit;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4;
import io.sentry.protocol.Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyData.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010!\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011R\u0011\u0010#\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010%\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010'\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0011¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyData;", "", "type", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyResponse;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyResponse;)V", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyResponseV4;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyResponseV4;)V", "currentSectionName", "", "getCurrentSectionName", "()Ljava/lang/String;", "currentSectionImage", "getCurrentSectionImage", "currentSectionLessons", "", "getCurrentSectionLessons", "()I", "journeySections", "", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneySection;", "getJourneySections", "()Ljava/util/List;", "nextSection", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;", "getNextSection", "()Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;", "itemTypesDisablingAllowed", "", "getItemTypesDisablingAllowed", "()Z", "hasRecentActivity", "getHasRecentActivity", "streaksCount", "getStreaksCount", "streakActivated", "getStreakActivated", "congratulationNeeded", "getCongratulationNeeded", "unitsPassedCount", "getUnitsPassedCount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyData {
    private final boolean congratulationNeeded;
    private final String currentSectionImage;
    private final int currentSectionLessons;
    private final String currentSectionName;
    private final boolean hasRecentActivity;
    private final boolean itemTypesDisablingAllowed;
    private final List<JourneySection> journeySections;
    private final JourneyNextSection nextSection;
    private final boolean streakActivated;
    private final int streaksCount;
    private final int unitsPassedCount;

    public final String getCurrentSectionName() {
        return this.currentSectionName;
    }

    public final String getCurrentSectionImage() {
        return this.currentSectionImage;
    }

    public final int getCurrentSectionLessons() {
        return this.currentSectionLessons;
    }

    public final List<JourneySection> getJourneySections() {
        return this.journeySections;
    }

    public final JourneyNextSection getNextSection() {
        return this.nextSection;
    }

    public final boolean getItemTypesDisablingAllowed() {
        return this.itemTypesDisablingAllowed;
    }

    public final boolean getHasRecentActivity() {
        return this.hasRecentActivity;
    }

    public final int getStreaksCount() {
        return this.streaksCount;
    }

    public final boolean getStreakActivated() {
        return this.streakActivated;
    }

    public final boolean getCongratulationNeeded() {
        return this.congratulationNeeded;
    }

    public final int getUnitsPassedCount() {
        return this.unitsPassedCount;
    }

    public JourneyData(JourneyResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.currentSectionName = "";
        this.currentSectionImage = "";
        this.currentSectionLessons = 0;
        this.journeySections = response.getJourneySections();
        this.nextSection = null;
        this.itemTypesDisablingAllowed = false;
        this.hasRecentActivity = response.getHasRecentActivity();
        this.streaksCount = response.getStreaksCount();
        this.streakActivated = response.getStreakActivated();
        this.congratulationNeeded = response.getCongratulationNeeded();
        this.unitsPassedCount = response.getUnitsPassedCount();
    }

    public JourneyData(JourneyResponseV4 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.currentSectionName = response.getJourneySections().getCurrentSection().getName();
        String image = response.getJourneySections().getCurrentSection().getImage();
        this.currentSectionImage = image == null ? "" : image;
        List<JourneyUnit> units = response.getJourneySections().getCurrentSection().getUnits();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = units.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((JourneyUnit) it.next()).getItems());
        }
        this.currentSectionLessons = arrayList.size();
        this.journeySections = CollectionsKt.listOf(response.getJourneySections().getCurrentSection());
        this.nextSection = response.getJourneySections().getNextSection();
        this.itemTypesDisablingAllowed = response.getJourneySections().getItemTypesDisablingAllowed();
        this.hasRecentActivity = response.getHasRecentActivity();
        this.streaksCount = response.getStreaksCount();
        this.streakActivated = response.getStreakActivated();
        this.congratulationNeeded = response.getCongratulationNeeded();
        this.unitsPassedCount = response.getUnitsPassedCount();
    }
}

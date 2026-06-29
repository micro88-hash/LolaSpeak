package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StudyBuddyTaskKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/StudyBuddyTaskKind;", "", "<init>", "(Ljava/lang/String;I)V", "WORDS", "PHRASES", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyTaskKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StudyBuddyTaskKind[] $VALUES;
    public static final StudyBuddyTaskKind WORDS = new StudyBuddyTaskKind(JourneyWordsProgressRequest.TYPE_WORDS, 0);
    public static final StudyBuddyTaskKind PHRASES = new StudyBuddyTaskKind("PHRASES", 1);

    private static final /* synthetic */ StudyBuddyTaskKind[] $values() {
        return new StudyBuddyTaskKind[]{WORDS, PHRASES};
    }

    public static EnumEntries<StudyBuddyTaskKind> getEntries() {
        return $ENTRIES;
    }

    public static StudyBuddyTaskKind valueOf(String str) {
        return (StudyBuddyTaskKind) Enum.valueOf(StudyBuddyTaskKind.class, str);
    }

    public static StudyBuddyTaskKind[] values() {
        return (StudyBuddyTaskKind[]) $VALUES.clone();
    }

    private StudyBuddyTaskKind(String str, int i) {
    }

    static {
        StudyBuddyTaskKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

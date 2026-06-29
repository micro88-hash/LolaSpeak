package com.lolaspeak.lolaspeak.modules.favoritesadd.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FavoritesWordsAddedSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "", "<init>", "(Ljava/lang/String;I)V", "JOURNEY_EPISODE", "JOURNEY_PRONUNCIATION", "JOURNEY_TIP", "JOURNEY_VIDEO", "INBOX_TIP", "WATCH_TIP", "PRONUNCIATION_DETAILS_TIP", "SPEAK_EPISODE", "SPEAK_EPISODE_PRONUNCIATION", "SPEAK_EPISODE_TIP", "SPEAK_PRONUNCIATION", "CHAT", "BUDDY", "GRAMMAR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FavoritesWordsAddedSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FavoritesWordsAddedSource[] $VALUES;
    public static final FavoritesWordsAddedSource JOURNEY_EPISODE = new FavoritesWordsAddedSource("JOURNEY_EPISODE", 0);
    public static final FavoritesWordsAddedSource JOURNEY_PRONUNCIATION = new FavoritesWordsAddedSource("JOURNEY_PRONUNCIATION", 1);
    public static final FavoritesWordsAddedSource JOURNEY_TIP = new FavoritesWordsAddedSource("JOURNEY_TIP", 2);
    public static final FavoritesWordsAddedSource JOURNEY_VIDEO = new FavoritesWordsAddedSource("JOURNEY_VIDEO", 3);
    public static final FavoritesWordsAddedSource INBOX_TIP = new FavoritesWordsAddedSource("INBOX_TIP", 4);
    public static final FavoritesWordsAddedSource WATCH_TIP = new FavoritesWordsAddedSource("WATCH_TIP", 5);
    public static final FavoritesWordsAddedSource PRONUNCIATION_DETAILS_TIP = new FavoritesWordsAddedSource("PRONUNCIATION_DETAILS_TIP", 6);
    public static final FavoritesWordsAddedSource SPEAK_EPISODE = new FavoritesWordsAddedSource("SPEAK_EPISODE", 7);
    public static final FavoritesWordsAddedSource SPEAK_EPISODE_PRONUNCIATION = new FavoritesWordsAddedSource("SPEAK_EPISODE_PRONUNCIATION", 8);
    public static final FavoritesWordsAddedSource SPEAK_EPISODE_TIP = new FavoritesWordsAddedSource("SPEAK_EPISODE_TIP", 9);
    public static final FavoritesWordsAddedSource SPEAK_PRONUNCIATION = new FavoritesWordsAddedSource("SPEAK_PRONUNCIATION", 10);
    public static final FavoritesWordsAddedSource CHAT = new FavoritesWordsAddedSource("CHAT", 11);
    public static final FavoritesWordsAddedSource BUDDY = new FavoritesWordsAddedSource("BUDDY", 12);
    public static final FavoritesWordsAddedSource GRAMMAR = new FavoritesWordsAddedSource("GRAMMAR", 13);

    private static final /* synthetic */ FavoritesWordsAddedSource[] $values() {
        return new FavoritesWordsAddedSource[]{JOURNEY_EPISODE, JOURNEY_PRONUNCIATION, JOURNEY_TIP, JOURNEY_VIDEO, INBOX_TIP, WATCH_TIP, PRONUNCIATION_DETAILS_TIP, SPEAK_EPISODE, SPEAK_EPISODE_PRONUNCIATION, SPEAK_EPISODE_TIP, SPEAK_PRONUNCIATION, CHAT, BUDDY, GRAMMAR};
    }

    public static EnumEntries<FavoritesWordsAddedSource> getEntries() {
        return $ENTRIES;
    }

    public static FavoritesWordsAddedSource valueOf(String str) {
        return (FavoritesWordsAddedSource) Enum.valueOf(FavoritesWordsAddedSource.class, str);
    }

    public static FavoritesWordsAddedSource[] values() {
        return (FavoritesWordsAddedSource[]) $VALUES.clone();
    }

    private FavoritesWordsAddedSource(String str, int i) {
    }

    static {
        FavoritesWordsAddedSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

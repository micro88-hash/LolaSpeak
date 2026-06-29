package com.lolaspeak.lolaspeak.modules.feedback.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IssueReportSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "", "<init>", "(Ljava/lang/String;I)V", "EPISODES", "TIPS", "PHRASES", "WATCH_VIDEOS", "SETTINGS", "CHATS", "FREE_SPEAKING", "FAQ", "WORDS", "BUDDY", "GRAMMAR_SPEAKING", "GRAMMAR_THEORY", "GRAMMAR_EXERCISE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class IssueReportSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IssueReportSource[] $VALUES;
    public static final IssueReportSource EPISODES = new IssueReportSource("EPISODES", 0);
    public static final IssueReportSource TIPS = new IssueReportSource("TIPS", 1);
    public static final IssueReportSource PHRASES = new IssueReportSource("PHRASES", 2);
    public static final IssueReportSource WATCH_VIDEOS = new IssueReportSource("WATCH_VIDEOS", 3);
    public static final IssueReportSource SETTINGS = new IssueReportSource("SETTINGS", 4);
    public static final IssueReportSource CHATS = new IssueReportSource("CHATS", 5);
    public static final IssueReportSource FREE_SPEAKING = new IssueReportSource("FREE_SPEAKING", 6);
    public static final IssueReportSource FAQ = new IssueReportSource("FAQ", 7);
    public static final IssueReportSource WORDS = new IssueReportSource(JourneyWordsProgressRequest.TYPE_WORDS, 8);
    public static final IssueReportSource BUDDY = new IssueReportSource("BUDDY", 9);
    public static final IssueReportSource GRAMMAR_SPEAKING = new IssueReportSource("GRAMMAR_SPEAKING", 10);
    public static final IssueReportSource GRAMMAR_THEORY = new IssueReportSource("GRAMMAR_THEORY", 11);
    public static final IssueReportSource GRAMMAR_EXERCISE = new IssueReportSource("GRAMMAR_EXERCISE", 12);

    private static final /* synthetic */ IssueReportSource[] $values() {
        return new IssueReportSource[]{EPISODES, TIPS, PHRASES, WATCH_VIDEOS, SETTINGS, CHATS, FREE_SPEAKING, FAQ, WORDS, BUDDY, GRAMMAR_SPEAKING, GRAMMAR_THEORY, GRAMMAR_EXERCISE};
    }

    public static EnumEntries<IssueReportSource> getEntries() {
        return $ENTRIES;
    }

    public static IssueReportSource valueOf(String str) {
        return (IssueReportSource) Enum.valueOf(IssueReportSource.class, str);
    }

    public static IssueReportSource[] values() {
        return (IssueReportSource[]) $VALUES.clone();
    }

    private IssueReportSource(String str, int i) {
    }

    static {
        IssueReportSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

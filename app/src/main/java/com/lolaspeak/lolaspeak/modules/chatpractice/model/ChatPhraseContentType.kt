package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatPhraseContentType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "", "<init>", "(Ljava/lang/String;I)V", "SPEECH_RECOGNITION", "PRONUNCIATION", "LINKING", "INTONATION", "WATCH_VIDEO", "TEXT", "PICTURE", "VIDEO_LOOP", "FREE_SPEAKING", "GOALS_ACHIEVED", "UNDEFINED", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPhraseContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatPhraseContentType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final ChatPhraseContentType SPEECH_RECOGNITION = new ChatPhraseContentType("SPEECH_RECOGNITION", 0);
    public static final ChatPhraseContentType PRONUNCIATION = new ChatPhraseContentType("PRONUNCIATION", 1);
    public static final ChatPhraseContentType LINKING = new ChatPhraseContentType("LINKING", 2);
    public static final ChatPhraseContentType INTONATION = new ChatPhraseContentType("INTONATION", 3);
    public static final ChatPhraseContentType WATCH_VIDEO = new ChatPhraseContentType("WATCH_VIDEO", 4);
    public static final ChatPhraseContentType TEXT = new ChatPhraseContentType("TEXT", 5);
    public static final ChatPhraseContentType PICTURE = new ChatPhraseContentType("PICTURE", 6);
    public static final ChatPhraseContentType VIDEO_LOOP = new ChatPhraseContentType("VIDEO_LOOP", 7);
    public static final ChatPhraseContentType FREE_SPEAKING = new ChatPhraseContentType("FREE_SPEAKING", 8);
    public static final ChatPhraseContentType GOALS_ACHIEVED = new ChatPhraseContentType("GOALS_ACHIEVED", 9);
    public static final ChatPhraseContentType UNDEFINED = new ChatPhraseContentType("UNDEFINED", 10);

    private static final /* synthetic */ ChatPhraseContentType[] $values() {
        return new ChatPhraseContentType[]{SPEECH_RECOGNITION, PRONUNCIATION, LINKING, INTONATION, WATCH_VIDEO, TEXT, PICTURE, VIDEO_LOOP, FREE_SPEAKING, GOALS_ACHIEVED, UNDEFINED};
    }

    public static EnumEntries<ChatPhraseContentType> getEntries() {
        return $ENTRIES;
    }

    public static ChatPhraseContentType valueOf(String str) {
        return (ChatPhraseContentType) Enum.valueOf(ChatPhraseContentType.class, str);
    }

    public static ChatPhraseContentType[] values() {
        return (ChatPhraseContentType[]) $VALUES.clone();
    }

    private ChatPhraseContentType(String str, int i) {
    }

    static {
        ChatPhraseContentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: ChatPhraseContentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ChatPhraseContentType parse(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -1699761355:
                        if (value.equals("PRONUNCIATION")) {
                            return ChatPhraseContentType.PRONUNCIATION;
                        }
                        break;
                    case -1673843782:
                        if (value.equals("SPEECH_RECOGNITION")) {
                            return ChatPhraseContentType.SPEECH_RECOGNITION;
                        }
                        break;
                    case -1103438840:
                        if (value.equals("VIDEO_LOOP")) {
                            return ChatPhraseContentType.VIDEO_LOOP;
                        }
                        break;
                    case -946906713:
                        if (value.equals("INTONATION")) {
                            return ChatPhraseContentType.INTONATION;
                        }
                        break;
                    case -25375541:
                        if (value.equals("WATCH_VIDEO")) {
                            return ChatPhraseContentType.WATCH_VIDEO;
                        }
                        break;
                    case 2571565:
                        if (value.equals("TEXT")) {
                            return ChatPhraseContentType.TEXT;
                        }
                        break;
                    case 140241118:
                        if (value.equals("PICTURE")) {
                            return ChatPhraseContentType.PICTURE;
                        }
                        break;
                    case 895072648:
                        if (value.equals("LINKING")) {
                            return ChatPhraseContentType.LINKING;
                        }
                        break;
                }
            }
            return ChatPhraseContentType.UNDEFINED;
        }
    }
}

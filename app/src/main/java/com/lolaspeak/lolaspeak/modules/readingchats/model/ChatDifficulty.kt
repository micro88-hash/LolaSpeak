package com.lolaspeak.lolaspeak.modules.readingchats.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatDifficulty.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "", "<init>", "(Ljava/lang/String;I)V", "BEGINNER", "INTERMEDIATE", "ADVANCED", "GUIDED_SPEAKING", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatDifficulty {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatDifficulty[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final ChatDifficulty BEGINNER = new ChatDifficulty("BEGINNER", 0);
    public static final ChatDifficulty INTERMEDIATE = new ChatDifficulty("INTERMEDIATE", 1);
    public static final ChatDifficulty ADVANCED = new ChatDifficulty("ADVANCED", 2);
    public static final ChatDifficulty GUIDED_SPEAKING = new ChatDifficulty("GUIDED_SPEAKING", 3);

    private static final /* synthetic */ ChatDifficulty[] $values() {
        return new ChatDifficulty[]{BEGINNER, INTERMEDIATE, ADVANCED, GUIDED_SPEAKING};
    }

    public static EnumEntries<ChatDifficulty> getEntries() {
        return $ENTRIES;
    }

    public static ChatDifficulty valueOf(String str) {
        return (ChatDifficulty) Enum.valueOf(ChatDifficulty.class, str);
    }

    public static ChatDifficulty[] values() {
        return (ChatDifficulty[]) $VALUES.clone();
    }

    private ChatDifficulty(String str, int i) {
    }

    static {
        ChatDifficulty[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: ChatDifficulty.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ChatDifficulty parse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2022902702:
                    if (value.equals("BEGINNER")) {
                        return ChatDifficulty.BEGINNER;
                    }
                    break;
                case -1291830201:
                    if (value.equals("GUIDED_SPEAKING")) {
                        return ChatDifficulty.GUIDED_SPEAKING;
                    }
                    break;
                case 63789090:
                    if (value.equals("ADVANCED")) {
                        return ChatDifficulty.ADVANCED;
                    }
                    break;
                case 1457563897:
                    if (value.equals("INTERMEDIATE")) {
                        return ChatDifficulty.INTERMEDIATE;
                    }
                    break;
            }
            return ChatDifficulty.BEGINNER;
        }
    }
}

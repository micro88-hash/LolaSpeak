package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatFavoritesSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatFavoritesSource;", "", "<init>", "(Ljava/lang/String;I)V", "CHAT_MESSAGE", "USER_ANSWER", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatFavoritesSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatFavoritesSource[] $VALUES;
    public static final ChatFavoritesSource CHAT_MESSAGE = new ChatFavoritesSource("CHAT_MESSAGE", 0);
    public static final ChatFavoritesSource USER_ANSWER = new ChatFavoritesSource("USER_ANSWER", 1);

    private static final /* synthetic */ ChatFavoritesSource[] $values() {
        return new ChatFavoritesSource[]{CHAT_MESSAGE, USER_ANSWER};
    }

    public static EnumEntries<ChatFavoritesSource> getEntries() {
        return $ENTRIES;
    }

    public static ChatFavoritesSource valueOf(String str) {
        return (ChatFavoritesSource) Enum.valueOf(ChatFavoritesSource.class, str);
    }

    public static ChatFavoritesSource[] values() {
        return (ChatFavoritesSource[]) $VALUES.clone();
    }

    private ChatFavoritesSource(String str, int i) {
    }

    static {
        ChatFavoritesSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

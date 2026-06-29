package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageViewState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;", "", "<init>", "(Ljava/lang/String;I)V", "MINIMIZED_VIDEO_PLAYER", "LARGE_VIDEO_PLAYER", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MessageViewState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MessageViewState[] $VALUES;
    public static final MessageViewState MINIMIZED_VIDEO_PLAYER = new MessageViewState("MINIMIZED_VIDEO_PLAYER", 0);
    public static final MessageViewState LARGE_VIDEO_PLAYER = new MessageViewState("LARGE_VIDEO_PLAYER", 1);

    private static final /* synthetic */ MessageViewState[] $values() {
        return new MessageViewState[]{MINIMIZED_VIDEO_PLAYER, LARGE_VIDEO_PLAYER};
    }

    public static EnumEntries<MessageViewState> getEntries() {
        return $ENTRIES;
    }

    public static MessageViewState valueOf(String str) {
        return (MessageViewState) Enum.valueOf(MessageViewState.class, str);
    }

    public static MessageViewState[] values() {
        return (MessageViewState[]) $VALUES.clone();
    }

    private MessageViewState(String str, int i) {
    }

    static {
        MessageViewState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

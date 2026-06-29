package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatMessagePlaybackSpeed.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "", "value", "", "icon", "", "<init>", "(Ljava/lang/String;IFI)V", "getValue", "()F", "getIcon", "()I", "NORMAL", "SLOW", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatMessagePlaybackSpeed {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatMessagePlaybackSpeed[] $VALUES;
    public static final ChatMessagePlaybackSpeed NORMAL = new ChatMessagePlaybackSpeed("NORMAL", 0, 1.0f, R.drawable.ic_chats_speed_normal);
    public static final ChatMessagePlaybackSpeed SLOW = new ChatMessagePlaybackSpeed("SLOW", 1, 0.75f, R.drawable.ic_chats_speed_slow);
    private final int icon;
    private final float value;

    private static final /* synthetic */ ChatMessagePlaybackSpeed[] $values() {
        return new ChatMessagePlaybackSpeed[]{NORMAL, SLOW};
    }

    public static EnumEntries<ChatMessagePlaybackSpeed> getEntries() {
        return $ENTRIES;
    }

    public static ChatMessagePlaybackSpeed valueOf(String str) {
        return (ChatMessagePlaybackSpeed) Enum.valueOf(ChatMessagePlaybackSpeed.class, str);
    }

    public static ChatMessagePlaybackSpeed[] values() {
        return (ChatMessagePlaybackSpeed[]) $VALUES.clone();
    }

    private ChatMessagePlaybackSpeed(String str, int i, float f, int i2) {
        this.value = f;
        this.icon = i2;
    }

    public final float getValue() {
        return this.value;
    }

    public final int getIcon() {
        return this.icon;
    }

    static {
        ChatMessagePlaybackSpeed[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

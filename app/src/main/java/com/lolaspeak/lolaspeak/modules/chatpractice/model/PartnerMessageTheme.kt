package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PartnerMessageTheme.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme;", "", "backgroundRes", "", "<init>", "(Ljava/lang/String;II)V", "getBackgroundRes", "()I", "ORANGE", "PINK", "GREEN", "YELLOW", "LIGHT_BLUE", "DEFAULT", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PartnerMessageTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PartnerMessageTheme[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int backgroundRes;
    public static final PartnerMessageTheme ORANGE = new PartnerMessageTheme("ORANGE", 0, R.drawable.chat_partner_text_message_orange_bg);
    public static final PartnerMessageTheme PINK = new PartnerMessageTheme("PINK", 1, R.drawable.chat_partner_text_message_pink_bg);
    public static final PartnerMessageTheme GREEN = new PartnerMessageTheme("GREEN", 2, R.drawable.chat_partner_text_message_green_bg);
    public static final PartnerMessageTheme YELLOW = new PartnerMessageTheme("YELLOW", 3, R.drawable.chat_partner_text_message_yellow_bg);
    public static final PartnerMessageTheme LIGHT_BLUE = new PartnerMessageTheme("LIGHT_BLUE", 4, R.drawable.chat_partner_text_message_light_blue_bg);
    public static final PartnerMessageTheme DEFAULT = new PartnerMessageTheme("DEFAULT", 5, R.drawable.chat_partner_text_message_default_bg);

    private static final /* synthetic */ PartnerMessageTheme[] $values() {
        return new PartnerMessageTheme[]{ORANGE, PINK, GREEN, YELLOW, LIGHT_BLUE, DEFAULT};
    }

    public static EnumEntries<PartnerMessageTheme> getEntries() {
        return $ENTRIES;
    }

    public static PartnerMessageTheme valueOf(String str) {
        return (PartnerMessageTheme) Enum.valueOf(PartnerMessageTheme.class, str);
    }

    public static PartnerMessageTheme[] values() {
        return (PartnerMessageTheme[]) $VALUES.clone();
    }

    private PartnerMessageTheme(String str, int i, int i2) {
        this.backgroundRes = i2;
    }

    public final int getBackgroundRes() {
        return this.backgroundRes;
    }

    static {
        PartnerMessageTheme[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: PartnerMessageTheme.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PartnerMessageTheme parse(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -1955522002:
                        if (value.equals("ORANGE")) {
                            return PartnerMessageTheme.ORANGE;
                        }
                        break;
                    case -1680910220:
                        if (value.equals("YELLOW")) {
                            return PartnerMessageTheme.YELLOW;
                        }
                        break;
                    case 2455926:
                        if (value.equals("PINK")) {
                            return PartnerMessageTheme.PINK;
                        }
                        break;
                    case 68081379:
                        if (value.equals("GREEN")) {
                            return PartnerMessageTheme.GREEN;
                        }
                        break;
                    case 305548803:
                        if (value.equals("LIGHT_BLUE")) {
                            return PartnerMessageTheme.LIGHT_BLUE;
                        }
                        break;
                }
            }
            return PartnerMessageTheme.DEFAULT;
        }
    }
}

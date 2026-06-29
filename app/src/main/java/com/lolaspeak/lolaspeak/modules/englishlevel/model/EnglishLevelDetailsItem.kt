package com.lolaspeak.lolaspeak.modules.englishlevel.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelDetailsItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem;", "", "animation", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem$AnimationType;", "textResId", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem$AnimationType;I)V", "getAnimation", "()Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem$AnimationType;", "getTextResId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AnimationType", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EnglishLevelDetailsItem {
    private final AnimationType animation;
    private final int textResId;

    public static /* synthetic */ EnglishLevelDetailsItem copy$default(EnglishLevelDetailsItem englishLevelDetailsItem, AnimationType animationType, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            animationType = englishLevelDetailsItem.animation;
        }
        if ((i2 & 2) != 0) {
            i = englishLevelDetailsItem.textResId;
        }
        return englishLevelDetailsItem.copy(animationType, i);
    }

    /* renamed from: component1, reason: from getter */
    public final AnimationType getAnimation() {
        return this.animation;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTextResId() {
        return this.textResId;
    }

    public final EnglishLevelDetailsItem copy(AnimationType animation, int textResId) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        return new EnglishLevelDetailsItem(animation, textResId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnglishLevelDetailsItem)) {
            return false;
        }
        EnglishLevelDetailsItem englishLevelDetailsItem = (EnglishLevelDetailsItem) other;
        return this.animation == englishLevelDetailsItem.animation && this.textResId == englishLevelDetailsItem.textResId;
    }

    public int hashCode() {
        return (this.animation.hashCode() * 31) + Integer.hashCode(this.textResId);
    }

    public String toString() {
        return "EnglishLevelDetailsItem(animation=" + this.animation + ", textResId=" + this.textResId + ")";
    }

    public EnglishLevelDetailsItem(AnimationType animation, int i) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.animation = animation;
        this.textResId = i;
    }

    public final AnimationType getAnimation() {
        return this.animation;
    }

    public final int getTextResId() {
        return this.textResId;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EnglishLevelDetailsItem.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem$AnimationType;", "", "source", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSource", "()Ljava/lang/String;", "AI_CHATS", "CHATS", "EPISODES", "PRONUNCIATION", "WORDS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnimationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimationType[] $VALUES;
        public static final AnimationType AI_CHATS = new AnimationType("AI_CHATS", 0, "EnglishLevelAnimationAIChats.json");
        public static final AnimationType CHATS = new AnimationType("CHATS", 1, "EnglishLevelAnimationChats.json");
        public static final AnimationType EPISODES = new AnimationType("EPISODES", 2, "EnglishLevelAnimationEpisodes.json");
        public static final AnimationType PRONUNCIATION = new AnimationType("PRONUNCIATION", 3, "EnglishLevelAnimationPronunciation.json");
        public static final AnimationType WORDS = new AnimationType(JourneyWordsProgressRequest.TYPE_WORDS, 4, "EnglishLevelAnimationWords.json");
        private final String source;

        private static final /* synthetic */ AnimationType[] $values() {
            return new AnimationType[]{AI_CHATS, CHATS, EPISODES, PRONUNCIATION, WORDS};
        }

        public static EnumEntries<AnimationType> getEntries() {
            return $ENTRIES;
        }

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }

        private AnimationType(String str, int i, String str2) {
            this.source = str2;
        }

        public final String getSource() {
            return this.source;
        }

        static {
            AnimationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

package com.lolaspeak.lolaspeak.modules.episodeinfo.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareConstants;
import com.lolaspeak.lolaspeak.R;
import io.sentry.profilemeasurements.ProfileMeasurement;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002*+B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013JF\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem;", "", "type", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonType;", "state", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonState;", "percent", "", "tipsCount", "tipsWithProgress", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonType;Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonState;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getType", "()Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonType;", "getState", "()Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonState;", "setState", "(Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonState;)V", "getPercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTipsCount", "getTipsWithProgress", "prevItemState", "getPrevItemState", "setPrevItemState", "nextItemState", "getNextItemState", "setNextItemState", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonType;Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonState;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem;", "equals", "", "other", "hashCode", "toString", "", "ButtonState", "ButtonType", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodeInfoItem {
    private ButtonState nextItemState;
    private final Integer percent;
    private ButtonState prevItemState;
    private ButtonState state;
    private final Integer tipsCount;
    private final Integer tipsWithProgress;
    private final ButtonType type;

    public static /* synthetic */ EpisodeInfoItem copy$default(EpisodeInfoItem episodeInfoItem, ButtonType buttonType, ButtonState buttonState, Integer num, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            buttonType = episodeInfoItem.type;
        }
        if ((i & 2) != 0) {
            buttonState = episodeInfoItem.state;
        }
        if ((i & 4) != 0) {
            num = episodeInfoItem.percent;
        }
        if ((i & 8) != 0) {
            num2 = episodeInfoItem.tipsCount;
        }
        if ((i & 16) != 0) {
            num3 = episodeInfoItem.tipsWithProgress;
        }
        Integer num4 = num3;
        Integer num5 = num;
        return episodeInfoItem.copy(buttonType, buttonState, num5, num2, num4);
    }

    /* renamed from: component1, reason: from getter */
    public final ButtonType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final ButtonState getState() {
        return this.state;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getPercent() {
        return this.percent;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getTipsCount() {
        return this.tipsCount;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getTipsWithProgress() {
        return this.tipsWithProgress;
    }

    public final EpisodeInfoItem copy(ButtonType type, ButtonState state, Integer percent, Integer tipsCount, Integer tipsWithProgress) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        return new EpisodeInfoItem(type, state, percent, tipsCount, tipsWithProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeInfoItem)) {
            return false;
        }
        EpisodeInfoItem episodeInfoItem = (EpisodeInfoItem) other;
        return this.type == episodeInfoItem.type && this.state == episodeInfoItem.state && Intrinsics.areEqual(this.percent, episodeInfoItem.percent) && Intrinsics.areEqual(this.tipsCount, episodeInfoItem.tipsCount) && Intrinsics.areEqual(this.tipsWithProgress, episodeInfoItem.tipsWithProgress);
    }

    public int hashCode() {
        int hashCode = ((this.type.hashCode() * 31) + this.state.hashCode()) * 31;
        Integer num = this.percent;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.tipsCount;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.tipsWithProgress;
        return hashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "EpisodeInfoItem(type=" + this.type + ", state=" + this.state + ", percent=" + this.percent + ", tipsCount=" + this.tipsCount + ", tipsWithProgress=" + this.tipsWithProgress + ")";
    }

    public EpisodeInfoItem(ButtonType type, ButtonState state, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.type = type;
        this.state = state;
        this.percent = num;
        this.tipsCount = num2;
        this.tipsWithProgress = num3;
    }

    public /* synthetic */ EpisodeInfoItem(ButtonType buttonType, ButtonState buttonState, Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(buttonType, buttonState, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3);
    }

    public final ButtonType getType() {
        return this.type;
    }

    public final ButtonState getState() {
        return this.state;
    }

    public final void setState(ButtonState buttonState) {
        Intrinsics.checkNotNullParameter(buttonState, "<set-?>");
        this.state = buttonState;
    }

    public final Integer getPercent() {
        return this.percent;
    }

    public final Integer getTipsCount() {
        return this.tipsCount;
    }

    public final Integer getTipsWithProgress() {
        return this.tipsWithProgress;
    }

    public final ButtonState getPrevItemState() {
        return this.prevItemState;
    }

    public final void setPrevItemState(ButtonState buttonState) {
        this.prevItemState = buttonState;
    }

    public final ButtonState getNextItemState() {
        return this.nextItemState;
    }

    public final void setNextItemState(ButtonState buttonState) {
        this.nextItemState = buttonState;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EpisodeInfoItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "ENABLED", "ACTIVE", "COMPLETED", "icon", "", "getIcon", "()I", "arrowIcon", "getArrowIcon", "titleColor", "getTitleColor", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ButtonState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonState[] $VALUES;
        public static final ButtonState DISABLED = new ButtonState("DISABLED", 0);
        public static final ButtonState ENABLED = new ButtonState("ENABLED", 1);
        public static final ButtonState ACTIVE = new ButtonState("ACTIVE", 2);
        public static final ButtonState COMPLETED = new ButtonState("COMPLETED", 3);

        /* compiled from: EpisodeInfoItem.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ButtonState.values().length];
                try {
                    iArr[ButtonState.DISABLED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ButtonState.ENABLED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ButtonState.ACTIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ButtonState.COMPLETED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ ButtonState[] $values() {
            return new ButtonState[]{DISABLED, ENABLED, ACTIVE, COMPLETED};
        }

        public static EnumEntries<ButtonState> getEntries() {
            return $ENTRIES;
        }

        public static ButtonState valueOf(String str) {
            return (ButtonState) Enum.valueOf(ButtonState.class, str);
        }

        public static ButtonState[] values() {
            return (ButtonState[]) $VALUES.clone();
        }

        private ButtonState(String str, int i) {
        }

        static {
            ButtonState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final int getIcon() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return R.drawable.ic_ep_info_state_closed;
            }
            if (i == 2) {
                return R.drawable.ic_ep_info_state_ready;
            }
            if (i == 3) {
                return R.drawable.ic_ep_info_state_ready;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return R.drawable.ic_ep_info_state_done;
        }

        public final int getArrowIcon() {
            if (WhenMappings.$EnumSwitchMapping$0[ordinal()] == 3) {
                return R.drawable.ic_arrow_next_yellow;
            }
            return R.drawable.ic_arrow_yellow;
        }

        public final int getTitleColor() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return R.color.text_label03;
            }
            if (i == 2) {
                return R.color.text_label01;
            }
            if (i == 3) {
                return R.color.text_label01;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return R.color.text_label01;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: EpisodeInfoItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem$ButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "TRAINING", "PRONUNCIATION", "TIPS", "ACTION", "RECORDING", "icon", "", "getIcon", "()I", "title", "getTitle", "defaultDescription", "getDefaultDescription", "backgroundImage", "getBackgroundImage", "itemViewType", "getItemViewType", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ButtonType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonType[] $VALUES;
        public static final ButtonType TRAINING = new ButtonType("TRAINING", 0);
        public static final ButtonType PRONUNCIATION = new ButtonType("PRONUNCIATION", 1);
        public static final ButtonType TIPS = new ButtonType("TIPS", 2);
        public static final ButtonType ACTION = new ButtonType(ShareConstants.ACTION, 3);
        public static final ButtonType RECORDING = new ButtonType("RECORDING", 4);

        /* compiled from: EpisodeInfoItem.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ButtonType.values().length];
                try {
                    iArr[ButtonType.TRAINING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ButtonType.PRONUNCIATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ButtonType.TIPS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ButtonType.ACTION.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ButtonType.RECORDING.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ ButtonType[] $values() {
            return new ButtonType[]{TRAINING, PRONUNCIATION, TIPS, ACTION, RECORDING};
        }

        public static EnumEntries<ButtonType> getEntries() {
            return $ENTRIES;
        }

        public static ButtonType valueOf(String str) {
            return (ButtonType) Enum.valueOf(ButtonType.class, str);
        }

        public static ButtonType[] values() {
            return (ButtonType[]) $VALUES.clone();
        }

        private ButtonType(String str, int i) {
        }

        static {
            ButtonType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final int getIcon() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return R.drawable.ic_training_icon;
            }
            if (i == 2) {
                return R.drawable.ic_pronunciation_icon;
            }
            if (i == 3) {
                return R.drawable.ic_tips_icon;
            }
            if (i == 4) {
                return R.drawable.ic_action_icon;
            }
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return R.drawable.ic_review_icon;
        }

        public final int getTitle() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return R.string.episode_info_training_mode_title;
            }
            if (i == 2) {
                return R.string.episode_info_part_pronunciation_title;
            }
            if (i == 3) {
                return R.string.episode_info_tips_title;
            }
            if (i == 4) {
                return R.string.episode_info_oscar_mode_title;
            }
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return R.string.screen_practice_recording_blurview_label;
        }

        public final int getDefaultDescription() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return R.string.episode_info_training_mode_description;
            }
            if (i == 2) {
                return R.string.episode_info_part_pronunciation_description;
            }
            if (i == 3) {
                return R.string.episode_info_tips_description;
            }
            if (i == 4) {
                return R.string.episode_info_oscar_mode_description;
            }
            if (i == 5) {
                return 0;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final int getBackgroundImage() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return R.drawable.ep_info_training;
            }
            if (i == 2) {
                return R.drawable.ep_info_pronunciation;
            }
            if (i == 3) {
                return R.drawable.ep_info_tips;
            }
            if (i == 4) {
                return R.drawable.ep_info_oscar;
            }
            if (i == 5) {
                return 0;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final int getItemViewType() {
            return this == RECORDING ? 1 : 0;
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ButtonState.values().length];
        try {
            iArr[ButtonState.DISABLED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ButtonState.ENABLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ButtonState.ACTIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ButtonState.COMPLETED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ButtonType.values().length];
        try {
            iArr[ButtonType.TRAINING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ButtonType.PRONUNCIATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ButtonType.TIPS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ButtonType.ACTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ButtonType.RECORDING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}

package com.lolaspeak.lolaspeak.modules.settings.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.common.net.HttpHeaders;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsItem.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "", "<init>", "()V", "type", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "getType", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "ItemType", "ButtonAction", "ToggleButtonAction", "Version", "Authorization", "Button", "ToggleButton", "PushNotification", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Authorization;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Button;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$PushNotification;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButton;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Version;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class SettingsItem {
    public /* synthetic */ SettingsItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract ItemType getType();

    private SettingsItem() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "AUTHORIZATION", "BUTTON", "NOTIFICATION", "VERSION", "TOGGLE_BUTTON", "intValue", "", "getIntValue", "()I", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ItemType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ItemType[] $VALUES;
        public static final ItemType AUTHORIZATION = new ItemType("AUTHORIZATION", 0);
        public static final ItemType BUTTON = new ItemType("BUTTON", 1);
        public static final ItemType NOTIFICATION = new ItemType("NOTIFICATION", 2);
        public static final ItemType VERSION = new ItemType("VERSION", 3);
        public static final ItemType TOGGLE_BUTTON = new ItemType("TOGGLE_BUTTON", 4);

        /* compiled from: SettingsItem.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ItemType.values().length];
                try {
                    iArr[ItemType.AUTHORIZATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ItemType.BUTTON.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ItemType.NOTIFICATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ItemType.VERSION.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ItemType.TOGGLE_BUTTON.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ ItemType[] $values() {
            return new ItemType[]{AUTHORIZATION, BUTTON, NOTIFICATION, VERSION, TOGGLE_BUTTON};
        }

        public static EnumEntries<ItemType> getEntries() {
            return $ENTRIES;
        }

        public static ItemType valueOf(String str) {
            return (ItemType) Enum.valueOf(ItemType.class, str);
        }

        public static ItemType[] values() {
            return (ItemType[]) $VALUES.clone();
        }

        private ItemType(String str, int i) {
        }

        static {
            ItemType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final int getIntValue() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
            if (i == 4) {
                return 3;
            }
            if (i == 5) {
                return 4;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ButtonAction;", "", "<init>", "(Ljava/lang/String;I)V", "WIDGET", "FAMILY_PLAN", "GIVE_A_GIFT", "PURCHASED_GIFTS", "GIFT_ACTIVATION", "DIFFICULTY", "LANGUAGE", "TERMS", "FAQ", "JOURNEY_SETTINGS", "ISSUE", "INVITE", "LEAVE_REVIEW", "CANCEL_SUBSCRIPTION", "DELETE_ACCOUNT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ButtonAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonAction[] $VALUES;
        public static final ButtonAction WIDGET = new ButtonAction("WIDGET", 0);
        public static final ButtonAction FAMILY_PLAN = new ButtonAction("FAMILY_PLAN", 1);
        public static final ButtonAction GIVE_A_GIFT = new ButtonAction("GIVE_A_GIFT", 2);
        public static final ButtonAction PURCHASED_GIFTS = new ButtonAction("PURCHASED_GIFTS", 3);
        public static final ButtonAction GIFT_ACTIVATION = new ButtonAction("GIFT_ACTIVATION", 4);
        public static final ButtonAction DIFFICULTY = new ButtonAction("DIFFICULTY", 5);
        public static final ButtonAction LANGUAGE = new ButtonAction("LANGUAGE", 6);
        public static final ButtonAction TERMS = new ButtonAction("TERMS", 7);
        public static final ButtonAction FAQ = new ButtonAction("FAQ", 8);
        public static final ButtonAction JOURNEY_SETTINGS = new ButtonAction("JOURNEY_SETTINGS", 9);
        public static final ButtonAction ISSUE = new ButtonAction("ISSUE", 10);
        public static final ButtonAction INVITE = new ButtonAction("INVITE", 11);
        public static final ButtonAction LEAVE_REVIEW = new ButtonAction("LEAVE_REVIEW", 12);
        public static final ButtonAction CANCEL_SUBSCRIPTION = new ButtonAction("CANCEL_SUBSCRIPTION", 13);
        public static final ButtonAction DELETE_ACCOUNT = new ButtonAction("DELETE_ACCOUNT", 14);

        private static final /* synthetic */ ButtonAction[] $values() {
            return new ButtonAction[]{WIDGET, FAMILY_PLAN, GIVE_A_GIFT, PURCHASED_GIFTS, GIFT_ACTIVATION, DIFFICULTY, LANGUAGE, TERMS, FAQ, JOURNEY_SETTINGS, ISSUE, INVITE, LEAVE_REVIEW, CANCEL_SUBSCRIPTION, DELETE_ACCOUNT};
        }

        public static EnumEntries<ButtonAction> getEntries() {
            return $ENTRIES;
        }

        public static ButtonAction valueOf(String str) {
            return (ButtonAction) Enum.valueOf(ButtonAction.class, str);
        }

        public static ButtonAction[] values() {
            return (ButtonAction[]) $VALUES.clone();
        }

        private ButtonAction(String str, int i) {
        }

        static {
            ButtonAction[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButtonAction;", "", "<init>", "(Ljava/lang/String;I)V", "FAMILY_PLAN", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ToggleButtonAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ToggleButtonAction[] $VALUES;
        public static final ToggleButtonAction FAMILY_PLAN = new ToggleButtonAction("FAMILY_PLAN", 0);

        private static final /* synthetic */ ToggleButtonAction[] $values() {
            return new ToggleButtonAction[]{FAMILY_PLAN};
        }

        public static EnumEntries<ToggleButtonAction> getEntries() {
            return $ENTRIES;
        }

        public static ToggleButtonAction valueOf(String str) {
            return (ToggleButtonAction) Enum.valueOf(ToggleButtonAction.class, str);
        }

        public static ToggleButtonAction[] values() {
            return (ToggleButtonAction[]) $VALUES.clone();
        }

        private ToggleButtonAction(String str, int i) {
        }

        static {
            ToggleButtonAction[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Version;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "versionCode", "", "versionName", "", "user_id", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getVersionCode", "()I", "getVersionName", "()Ljava/lang/String;", "getUserID", "type", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "getType", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Version extends SettingsItem {
        private final ItemType type;
        private final String userID;
        private final int versionCode;
        private final String versionName;

        public static /* synthetic */ Version copy$default(Version version, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = version.versionCode;
            }
            if ((i2 & 2) != 0) {
                str = version.versionName;
            }
            if ((i2 & 4) != 0) {
                str2 = version.userID;
            }
            return version.copy(i, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        /* renamed from: component2, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getUserID() {
            return this.userID;
        }

        public final Version copy(int versionCode, String versionName, String userID) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(userID, "userID");
            return new Version(versionCode, versionName, userID);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Version)) {
                return false;
            }
            Version version = (Version) other;
            return this.versionCode == version.versionCode && Intrinsics.areEqual(this.versionName, version.versionName) && Intrinsics.areEqual(this.userID, version.userID);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.versionCode) * 31) + this.versionName.hashCode()) * 31) + this.userID.hashCode();
        }

        public String toString() {
            return "Version(versionCode=" + this.versionCode + ", versionName=" + this.versionName + ", userID=" + this.userID + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Version(int i, String versionName, String userID) {
            super(null);
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(userID, "userID");
            this.versionCode = i;
            this.versionName = versionName;
            this.userID = userID;
            this.type = ItemType.VERSION;
        }




        @Override // com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
        public ItemType getType() {
            return this.type;
        }
    }

    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Authorization;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "isAuthorized", "", "email", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getEmail", "()Ljava/lang/String;", "type", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "getType", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Authorization extends SettingsItem {
        private final String email;
        private final boolean isAuthorized;
        private final ItemType type;

        public static /* synthetic */ Authorization copy$default(Authorization authorization, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = authorization.isAuthorized;
            }
            if ((i & 2) != 0) {
                str = authorization.email;
            }
            return authorization.copy(z, str);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsAuthorized() {
            return this.isAuthorized;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        public final Authorization copy(boolean isAuthorized, String email) {
            return new Authorization(isAuthorized, email);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Authorization)) {
                return false;
            }
            Authorization authorization = (Authorization) other;
            return this.isAuthorized == authorization.isAuthorized && Intrinsics.areEqual(this.email, authorization.email);
        }

        public int hashCode() {
            int hashCode = Boolean.hashCode(this.isAuthorized) * 31;
            String str = this.email;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Authorization(isAuthorized=" + this.isAuthorized + ", email=" + this.email + ")";
        }

        public Authorization(boolean z, String str) {
            super(null);
            this.isAuthorized = z;
            this.email = str;
            this.type = ItemType.AUTHORIZATION;
        }


        public final boolean isAuthorized() {
            return this.isAuthorized;
        }

        @Override // com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
        public ItemType getType() {
            return this.type;
        }
    }

    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Button;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "title", "", "action", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ButtonAction;", "gradient", "", "<init>", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ButtonAction;Z)V", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ButtonAction;", "getGradient", "()Z", "type", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "getType", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Button extends SettingsItem {
        private final ButtonAction action;
        private final boolean gradient;
        private final String title;
        private final ItemType type;

        public static /* synthetic */ Button copy$default(Button button, String str, ButtonAction buttonAction, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = button.title;
            }
            if ((i & 2) != 0) {
                buttonAction = button.action;
            }
            if ((i & 4) != 0) {
                z = button.gradient;
            }
            return button.copy(str, buttonAction, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final ButtonAction getAction() {
            return this.action;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getGradient() {
            return this.gradient;
        }

        public final Button copy(String title, ButtonAction action, boolean gradient) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            return new Button(title, action, gradient);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.areEqual(this.title, button.title) && this.action == button.action && this.gradient == button.gradient;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.gradient);
        }

        public String toString() {
            return "Button(title=" + this.title + ", action=" + this.action + ", gradient=" + this.gradient + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Button(String title, ButtonAction action, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            this.title = title;
            this.action = action;
            this.gradient = z;
            this.type = ItemType.BUTTON;
        }

        public /* synthetic */ Button(String str, ButtonAction buttonAction, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, buttonAction, (i & 4) != 0 ? false : z);
        }




        @Override // com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
        public ItemType getType() {
            return this.type;
        }
    }

    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButton;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "title", "", "action", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButtonAction;", "isChecked", "", "<init>", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButtonAction;Z)V", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButtonAction;", "()Z", "type", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "getType", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ToggleButton extends SettingsItem {
        private final ToggleButtonAction action;
        private final boolean isChecked;
        private final String title;
        private final ItemType type;

        public static /* synthetic */ ToggleButton copy$default(ToggleButton toggleButton, String str, ToggleButtonAction toggleButtonAction, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toggleButton.title;
            }
            if ((i & 2) != 0) {
                toggleButtonAction = toggleButton.action;
            }
            if ((i & 4) != 0) {
                z = toggleButton.isChecked;
            }
            return toggleButton.copy(str, toggleButtonAction, z);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        /* renamed from: component3, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        public final ToggleButton copy(String title, ToggleButtonAction action, boolean isChecked) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            return new ToggleButton(title, action, isChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleButton)) {
                return false;
            }
            ToggleButton toggleButton = (ToggleButton) other;
            return Intrinsics.areEqual(this.title, toggleButton.title) && this.action == toggleButton.action && this.isChecked == toggleButton.isChecked;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isChecked);
        }

        public String toString() {
            return "ToggleButton(title=" + this.title + ", action=" + this.action + ", isChecked=" + this.isChecked + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleButton(String title, ToggleButtonAction action, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            this.title = title;
            this.action = action;
            this.isChecked = z;
            this.type = ItemType.TOGGLE_BUTTON;
        }



        public final boolean isChecked() {
            return this.isChecked;
        }

        @Override // com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
        public ItemType getType() {
            return this.type;
        }
    }

    /* compiled from: SettingsItem.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$PushNotification;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "isEnabled", "", "time", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "<init>", "(ZLcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;)V", "()Z", "getTime", "()Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "type", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "getType", "()Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ItemType;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PushNotification extends SettingsItem {
        private final boolean isEnabled;
        private final DailyNotificationTime time;
        private final ItemType type;

        public static /* synthetic */ PushNotification copy$default(PushNotification pushNotification, boolean z, DailyNotificationTime dailyNotificationTime, int i, Object obj) {
            if ((i & 1) != 0) {
                z = pushNotification.isEnabled;
            }
            if ((i & 2) != 0) {
                dailyNotificationTime = pushNotification.time;
            }
            return pushNotification.copy(z, dailyNotificationTime);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        /* renamed from: component2, reason: from getter */
        public final DailyNotificationTime getTime() {
            return this.time;
        }

        public final PushNotification copy(boolean isEnabled, DailyNotificationTime time) {
            Intrinsics.checkNotNullParameter(time, "time");
            return new PushNotification(isEnabled, time);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PushNotification)) {
                return false;
            }
            PushNotification pushNotification = (PushNotification) other;
            return this.isEnabled == pushNotification.isEnabled && Intrinsics.areEqual(this.time, pushNotification.time);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isEnabled) * 31) + this.time.hashCode();
        }

        public String toString() {
            return "PushNotification(isEnabled=" + this.isEnabled + ", time=" + this.time + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PushNotification(boolean z, DailyNotificationTime time) {
            super(null);
            Intrinsics.checkNotNullParameter(time, "time");
            this.isEnabled = z;
            this.time = time;
            this.type = ItemType.NOTIFICATION;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }


        @Override // com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
        public ItemType getType() {
            return this.type;
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ItemType.values().length];
        try {
            iArr[ItemType.AUTHORIZATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemType.BUTTON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemType.NOTIFICATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ItemType.VERSION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ItemType.TOGGLE_BUTTON.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ItemType.values().length];
        try {
            iArr[ItemType.AUTHORIZATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ItemType.BUTTON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ItemType.NOTIFICATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ItemType.VERSION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ItemType.TOGGLE_BUTTON.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}

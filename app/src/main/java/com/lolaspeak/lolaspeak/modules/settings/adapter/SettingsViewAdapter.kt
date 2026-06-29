package com.lolaspeak.lolaspeak.modules.settings.adapter;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.SettingCellAuthorizationBinding;
import com.lolaspeak.lolaspeak.databinding.SettingCellButtonBinding;
import com.lolaspeak.lolaspeak.databinding.SettingCellNotificationBinding;
import com.lolaspeak.lolaspeak.databinding.SettingCellToggleButtonBinding;
import com.lolaspeak.lolaspeak.databinding.SettingCellVersionBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import com.revenuecat.purchases.common.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsViewAdapter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\b\u001b\u001c\u001d\u001e\u001f !\"B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "data", "", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "packageName", "", "listener", "Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$Listener;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$Listener;)V", "authorizationButtonIsLoading", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "getItemViewType", "displayAuthorizationButtonLoader", "isLoading", "VersionViewHolder", "AuthorizationViewHolder", "ButtonViewHolder", "ToggleButtonViewHolder", "PushNotificationHolder", "AuthorizationListener", "NotificationListener", "Listener", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private boolean authorizationButtonIsLoading;
    private final List<SettingsItem> data;
    private final Listener listener;
    private final String packageName;

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$AuthorizationListener;", "", "onSubmit", "", "email", "", "onLogout", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AuthorizationListener {
        void onLogout();

        void onSubmit(String email);
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0015H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$Listener;", "", "onFamilyPlanButtonClicked", "", "onFamilyPlanToggleButtonClicked", "onGiveAGiftButtonClicked", "onPurchasedGiftsButtonClicked", "onGiftActivationButtonClicked", "onChangeDifficultyButtonClicked", "onChangeLanguageButtonClicked", "onJourneySettingsButtonClicked", "onAddWidgetButtonClicked", "onIssueButtonClicked", "onInviteFriendButtonClicked", "onLeaveReviewButtonClicked", "onFaqButtonClicked", "onTermsButtonClicked", "onCancelSubscriptionButtonClicked", "onDeleteAccountButtonClicked", "onAuthorizeButtonClicked", "email", "", "packageName", "onLogoutButtonClicked", "onNotificationToggleChanged", "value", "", "onNotificationTimeChanged", "time", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "onVersionClicked", "text", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onAddWidgetButtonClicked();

        void onAuthorizeButtonClicked(String email, String packageName);

        void onCancelSubscriptionButtonClicked();

        void onChangeDifficultyButtonClicked();

        void onChangeLanguageButtonClicked();

        void onDeleteAccountButtonClicked();

        void onFamilyPlanButtonClicked();

        void onFamilyPlanToggleButtonClicked();

        void onFaqButtonClicked();

        void onGiftActivationButtonClicked();

        void onGiveAGiftButtonClicked();

        void onInviteFriendButtonClicked();

        void onIssueButtonClicked();

        void onJourneySettingsButtonClicked();

        void onLeaveReviewButtonClicked();

        void onLogoutButtonClicked();

        void onNotificationTimeChanged(DailyNotificationTime time);

        void onNotificationToggleChanged(boolean value);

        void onPurchasedGiftsButtonClicked();

        void onTermsButtonClicked();

        void onVersionClicked(String text);
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$NotificationListener;", "", "onNotificationToggleChanged", "", "value", "", "onNotificationTimeChanged", "time", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NotificationListener {
        void onNotificationTimeChanged(DailyNotificationTime time);

        void onNotificationToggleChanged(boolean value);
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SettingsItem.ButtonAction.values().length];
            try {
                iArr[SettingsItem.ButtonAction.FAMILY_PLAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SettingsItem.ButtonAction.GIVE_A_GIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SettingsItem.ButtonAction.PURCHASED_GIFTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SettingsItem.ButtonAction.GIFT_ACTIVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SettingsItem.ButtonAction.DIFFICULTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SettingsItem.ButtonAction.LANGUAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SettingsItem.ButtonAction.JOURNEY_SETTINGS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SettingsItem.ButtonAction.WIDGET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SettingsItem.ButtonAction.FAQ.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SettingsItem.ButtonAction.TERMS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SettingsItem.ButtonAction.ISSUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SettingsItem.ButtonAction.INVITE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SettingsItem.ButtonAction.LEAVE_REVIEW.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[SettingsItem.ButtonAction.CANCEL_SUBSCRIPTION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[SettingsItem.ButtonAction.DELETE_ACCOUNT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SettingsItem.ToggleButtonAction.values().length];
            try {
                iArr2[SettingsItem.ToggleButtonAction.FAMILY_PLAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsViewAdapter(List<? extends SettingsItem> data, String packageName, Listener listener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.data = data;
        this.packageName = packageName;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == SettingsItem.ItemType.AUTHORIZATION.getIntValue()) {
            SettingCellAuthorizationBinding inflate = SettingCellAuthorizationBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new AuthorizationViewHolder(inflate);
        }
        if (viewType == SettingsItem.ItemType.BUTTON.getIntValue()) {
            SettingCellButtonBinding inflate2 = SettingCellButtonBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new ButtonViewHolder(inflate2);
        }
        if (viewType == SettingsItem.ItemType.TOGGLE_BUTTON.getIntValue()) {
            SettingCellToggleButtonBinding inflate3 = SettingCellToggleButtonBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new ToggleButtonViewHolder(inflate3);
        }
        if (viewType == SettingsItem.ItemType.NOTIFICATION.getIntValue()) {
            SettingCellNotificationBinding inflate4 = SettingCellNotificationBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new PushNotificationHolder(inflate4);
        }
        if (viewType == SettingsItem.ItemType.VERSION.getIntValue()) {
            SettingCellVersionBinding inflate5 = SettingCellVersionBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
            return new VersionViewHolder(inflate5);
        }
        throw new IllegalStateException("viewType " + viewType + " does not satisfy SettingsItem.ItemType enum");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final SettingsItem settingsItem = this.data.get(position);
        if ((holder instanceof AuthorizationViewHolder) && (settingsItem instanceof SettingsItem.Authorization)) {
            ((AuthorizationViewHolder) holder).bind((SettingsItem.Authorization) settingsItem, this.authorizationButtonIsLoading, new AuthorizationListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$onBindViewHolder$1
                @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.AuthorizationListener
                public void onSubmit(String email) {
                    SettingsViewAdapter.Listener listener;
                    String str;
                    Intrinsics.checkNotNullParameter(email, "email");
                    listener = SettingsViewAdapter.this.listener;
                    str = SettingsViewAdapter.this.packageName;
                    listener.onAuthorizeButtonClicked(email, str);
                }

                @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.AuthorizationListener
                public void onLogout() {
                    SettingsViewAdapter.Listener listener;
                    listener = SettingsViewAdapter.this.listener;
                    listener.onLogoutButtonClicked();
                }
            });
        }
        if ((holder instanceof ButtonViewHolder) && (settingsItem instanceof SettingsItem.Button)) {
            ((ButtonViewHolder) holder).bind((SettingsItem.Button) settingsItem, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onBindViewHolder$lambda$0;
                    onBindViewHolder$lambda$0 = SettingsViewAdapter.onBindViewHolder$lambda$0(SettingsViewAdapter.this, (SettingsItem.ButtonAction) obj);
                    return onBindViewHolder$lambda$0;
                }
            });
        }
        if ((holder instanceof ToggleButtonViewHolder) && (settingsItem instanceof SettingsItem.ToggleButton)) {
            ((ToggleButtonViewHolder) holder).bind((SettingsItem.ToggleButton) settingsItem, new Function2() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onBindViewHolder$lambda$1;
                    onBindViewHolder$lambda$1 = SettingsViewAdapter.onBindViewHolder$lambda$1(SettingsViewAdapter.this, (SettingsItem.ToggleButtonAction) obj, ((Boolean) obj2).booleanValue());
                    return onBindViewHolder$lambda$1;
                }
            });
        }
        if ((holder instanceof PushNotificationHolder) && (settingsItem instanceof SettingsItem.PushNotification)) {
            ((PushNotificationHolder) holder).bind((SettingsItem.PushNotification) settingsItem, new NotificationListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$onBindViewHolder$4
                @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.NotificationListener
                public void onNotificationToggleChanged(boolean value) {
                    SettingsViewAdapter.Listener listener;
                    listener = SettingsViewAdapter.this.listener;
                    listener.onNotificationToggleChanged(value);
                }

                @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.NotificationListener
                public void onNotificationTimeChanged(DailyNotificationTime time) {
                    SettingsViewAdapter.Listener listener;
                    Intrinsics.checkNotNullParameter(time, "time");
                    listener = SettingsViewAdapter.this.listener;
                    listener.onNotificationTimeChanged(time);
                }
            });
        }
        if ((holder instanceof VersionViewHolder) && (settingsItem instanceof SettingsItem.Version)) {
            SettingsItem.Version version = (SettingsItem.Version) settingsItem;
            ((VersionViewHolder) holder).bind(version.getVersionCode(), version.getVersionName(), version.getUserID(), new Function0() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onBindViewHolder$lambda$2;
                    onBindViewHolder$lambda$2 = SettingsViewAdapter.onBindViewHolder$lambda$2(SettingsViewAdapter.this, settingsItem);
                    return onBindViewHolder$lambda$2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(SettingsViewAdapter settingsViewAdapter, SettingsItem.ButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        switch (WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
            case 1:
                settingsViewAdapter.listener.onFamilyPlanButtonClicked();
                break;
            case 2:
                settingsViewAdapter.listener.onGiveAGiftButtonClicked();
                break;
            case 3:
                settingsViewAdapter.listener.onPurchasedGiftsButtonClicked();
                break;
            case 4:
                settingsViewAdapter.listener.onGiftActivationButtonClicked();
                break;
            case 5:
                settingsViewAdapter.listener.onChangeDifficultyButtonClicked();
                break;
            case 6:
                settingsViewAdapter.listener.onChangeLanguageButtonClicked();
                break;
            case 7:
                settingsViewAdapter.listener.onJourneySettingsButtonClicked();
                break;
            case 8:
                settingsViewAdapter.listener.onAddWidgetButtonClicked();
                break;
            case 9:
                settingsViewAdapter.listener.onFaqButtonClicked();
                break;
            case 10:
                settingsViewAdapter.listener.onTermsButtonClicked();
                break;
            case 11:
                settingsViewAdapter.listener.onIssueButtonClicked();
                break;
            case 12:
                settingsViewAdapter.listener.onInviteFriendButtonClicked();
                break;
            case 13:
                settingsViewAdapter.listener.onLeaveReviewButtonClicked();
                break;
            case 14:
                settingsViewAdapter.listener.onCancelSubscriptionButtonClicked();
                break;
            case 15:
                settingsViewAdapter.listener.onDeleteAccountButtonClicked();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$1(SettingsViewAdapter settingsViewAdapter, SettingsItem.ToggleButtonAction action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (WhenMappings.$EnumSwitchMapping$1[action.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        settingsViewAdapter.listener.onFamilyPlanToggleButtonClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2(SettingsViewAdapter settingsViewAdapter, SettingsItem settingsItem) {
        SettingsItem.Version version = (SettingsItem.Version) settingsItem;
        settingsViewAdapter.listener.onVersionClicked("Application version: " + version.getVersionName() + ". \nVersion code: " + version.getVersionCode() + " \nUser ID: " + version.getUserID());
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.data.get(position).getType().getIntValue();
    }

    public final void displayAuthorizationButtonLoader(boolean isLoading) {
        this.authorizationButtonIsLoading = isLoading;
        Iterator<SettingsItem> it = this.data.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getType() == SettingsItem.ItemType.AUTHORIZATION) {
                break;
            } else {
                i++;
            }
        }
        notifyItemChanged(i);
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$VersionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SettingCellVersionBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/SettingCellVersionBinding;)V", "bind", "", "versionCode", "", "versionName", "", "user_id", "onClick", "Lkotlin/Function0;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VersionViewHolder extends RecyclerView.ViewHolder {
        private final SettingCellVersionBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VersionViewHolder(SettingCellVersionBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(int versionCode, String versionName, String userID, final Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(userID, "userID");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$VersionViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
            this.binding.userIDLabel.setText("ID " + userID);
            this.binding.versionCodeLabel.setText("Version " + versionName + " (" + versionCode + ")");
        }
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$AuthorizationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SettingCellAuthorizationBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/SettingCellAuthorizationBinding;)V", "logoutOpened", "", "bind", "", "data", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Authorization;", "isLoading", "listener", "Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$AuthorizationListener;", "onSubmitEmail", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AuthorizationViewHolder extends RecyclerView.ViewHolder {
        private final SettingCellAuthorizationBinding binding;
        private boolean logoutOpened;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthorizationViewHolder(SettingCellAuthorizationBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                Button button = binding.continueButton;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                button.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
                EditText editText = binding.textEdit;
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                editText.setBackground(BackgroundFactory.textInput$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null));
            }
        }

        public final void bind(SettingsItem.Authorization data, boolean isLoading, final AuthorizationListener listener) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(listener, "listener");
            final SettingCellAuthorizationBinding settingCellAuthorizationBinding = this.binding;
            if (settingCellAuthorizationBinding.textEdit.isFocused()) {
                settingCellAuthorizationBinding.textEdit.clearFocus();
            }
            settingCellAuthorizationBinding.logoutButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$AuthorizationViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsViewAdapter.AuthorizationListener.this.onLogout();
                }
            });
            settingCellAuthorizationBinding.authorizedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$AuthorizationViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsViewAdapter.AuthorizationViewHolder.bind$lambda$0$1(SettingsViewAdapter.AuthorizationViewHolder.this, settingCellAuthorizationBinding, view);
                }
            });
            settingCellAuthorizationBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$AuthorizationViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsViewAdapter.AuthorizationViewHolder.this.onSubmitEmail(listener);
                }
            });
            settingCellAuthorizationBinding.textEdit.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$AuthorizationViewHolder$$ExternalSyntheticLambda3
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    boolean bind$lambda$0$3;
                    bind$lambda$0$3 = SettingsViewAdapter.AuthorizationViewHolder.bind$lambda$0$3(SettingsViewAdapter.AuthorizationViewHolder.this, listener, textView, i, keyEvent);
                    return bind$lambda$0$3;
                }
            });
            if (data.isAuthorized()) {
                String email = data.getEmail();
                if (email == null) {
                    return;
                }
                settingCellAuthorizationBinding.authorizationContainer.setVisibility(8);
                settingCellAuthorizationBinding.authorizedContainer.setVisibility(0);
                settingCellAuthorizationBinding.emailText.setText(email);
                return;
            }
            settingCellAuthorizationBinding.authorizationContainer.setVisibility(0);
            settingCellAuthorizationBinding.authorizedContainer.setVisibility(8);
            if (isLoading) {
                if (this.itemView.getContext() != null) {
                    Button button = settingCellAuthorizationBinding.continueButton;
                    BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    button.setBackground(BackgroundFactory.primaryButtonLoading$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
                }
                settingCellAuthorizationBinding.progressButton.setVisibility(0);
                settingCellAuthorizationBinding.continueButton.setEnabled(false);
                settingCellAuthorizationBinding.continueButton.setText("");
                return;
            }
            if (this.itemView.getContext() != null) {
                Button button2 = settingCellAuthorizationBinding.continueButton;
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                button2.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null));
            }
            settingCellAuthorizationBinding.progressButton.setVisibility(8);
            settingCellAuthorizationBinding.continueButton.setEnabled(true);
            settingCellAuthorizationBinding.continueButton.setText(this.itemView.getResources().getString(R.string.common_continue));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(AuthorizationViewHolder authorizationViewHolder, SettingCellAuthorizationBinding settingCellAuthorizationBinding, View view) {
            Resources resources = authorizationViewHolder.itemView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            int layoutDirectionSign = ResourcesExtKt.getLayoutDirectionSign(resources);
            if (authorizationViewHolder.logoutOpened) {
                float f = layoutDirectionSign;
                ObjectAnimator.ofFloat(settingCellAuthorizationBinding.authorizedButton, "translationX", (-settingCellAuthorizationBinding.logoutButton.getWidth()) * f, 0.0f).start();
                ObjectAnimator.ofFloat(settingCellAuthorizationBinding.logoutButton, "translationX", (-settingCellAuthorizationBinding.logoutButton.getWidth()) * f, 0.0f).start();
            } else {
                float f2 = layoutDirectionSign;
                ObjectAnimator.ofFloat(settingCellAuthorizationBinding.authorizedButton, "translationX", 0.0f, (-settingCellAuthorizationBinding.logoutButton.getWidth()) * f2).start();
                ObjectAnimator.ofFloat(settingCellAuthorizationBinding.logoutButton, "translationX", 0.0f, (-settingCellAuthorizationBinding.logoutButton.getWidth()) * f2).start();
            }
            authorizationViewHolder.logoutOpened = !authorizationViewHolder.logoutOpened;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean bind$lambda$0$3(AuthorizationViewHolder authorizationViewHolder, AuthorizationListener authorizationListener, TextView textView, int i, KeyEvent keyEvent) {
            if (i != 6) {
                return false;
            }
            authorizationViewHolder.onSubmitEmail(authorizationListener);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onSubmitEmail(AuthorizationListener listener) {
            listener.onSubmit(this.binding.textEdit.getText().toString());
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtKt.hideKeyboard(itemView);
        }
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$ButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SettingCellButtonBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/SettingCellButtonBinding;)V", "bind", "", "data", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$Button;", "onClick", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ButtonAction;", "Lkotlin/ParameterName;", "name", "action", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ButtonViewHolder extends RecyclerView.ViewHolder {
        private final SettingCellButtonBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonViewHolder(SettingCellButtonBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(final SettingsItem.Button data, final Function1<? super SettingsItem.ButtonAction, Unit> onClick) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.binding.buttonLabelWhite.setVisibility(data.getGradient() ? 8 : 0);
            this.binding.buttonLabelGradient.setVisibility(data.getGradient() ? 0 : 8);
            this.binding.buttonLabelWhite.setText(data.getTitle());
            this.binding.buttonLabelGradient.setText(data.getTitle());
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$ButtonViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsViewAdapter.ButtonViewHolder.bind$lambda$0(Function1.this, data, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(Function1 function1, SettingsItem.Button button, View view) {
            function1.invoke(button.getAction());
        }
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t26\u0010\n\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$ToggleButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SettingCellToggleButtonBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/SettingCellToggleButtonBinding;)V", "bind", "", "data", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButton;", "onToggleButtonChanged", "Lkotlin/Function2;", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$ToggleButtonAction;", "Lkotlin/ParameterName;", "name", "action", "", "isChecked", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ToggleButtonViewHolder extends RecyclerView.ViewHolder {
        private final SettingCellToggleButtonBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleButtonViewHolder(SettingCellToggleButtonBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(final SettingsItem.ToggleButton data, final Function2<? super SettingsItem.ToggleButtonAction, ? super Boolean, Unit> onToggleButtonChanged) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onToggleButtonChanged, "onToggleButtonChanged");
            this.binding.buttonSwitch.setText(data.getTitle());
            this.binding.buttonSwitch.setChecked(data.isChecked());
            this.binding.buttonSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$ToggleButtonViewHolder$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SettingsViewAdapter.ToggleButtonViewHolder.bind$lambda$0(Function2.this, data, compoundButton, z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(Function2 function2, SettingsItem.ToggleButton toggleButton, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            function2.invoke(toggleButton.getAction(), Boolean.valueOf(z));
        }
    }

    /* compiled from: SettingsViewAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$PushNotificationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SettingCellNotificationBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/SettingCellNotificationBinding;)V", "setupHoursAndMinutes", "", "bind", "data", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem$PushNotification;", "listener", "Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$NotificationListener;", "updatePushTimeSettingVisibility", "isEnabled", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PushNotificationHolder extends RecyclerView.ViewHolder {
        public static final int MINUTES_INTERVAL = 15;
        private final SettingCellNotificationBinding binding;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final List<String> MINUTES = CollectionsKt.listOf((Object[]) new String[]{"00", "15", "30", "45"});
        private static final List<String> HOURS = CollectionsKt.listOf((Object[]) new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"});

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PushNotificationHolder(SettingCellNotificationBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
            binding.timePicker.setIs24HourView(true);
            setupHoursAndMinutes();
        }

        private final void setupHoursAndMinutes() {
            View findViewById = this.binding.timePicker.findViewById(Resources.getSystem().getIdentifier("hour", "id", "android"));
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            if (findViewById instanceof NumberPicker) {
                NumberPicker numberPicker = (NumberPicker) findViewById;
                numberPicker.setMinValue(0);
                numberPicker.setMaxValue(23);
                numberPicker.setDisplayedValues((String[]) HOURS.toArray(new String[0]));
            }
            View findViewById2 = this.binding.timePicker.findViewById(Resources.getSystem().getIdentifier("minute", "id", "android"));
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            if (findViewById2 instanceof NumberPicker) {
                NumberPicker numberPicker2 = (NumberPicker) findViewById2;
                numberPicker2.setMinValue(0);
                numberPicker2.setMaxValue(3);
                numberPicker2.setDisplayedValues((String[]) MINUTES.toArray(new String[0]));
            }
        }

        public final void bind(SettingsItem.PushNotification data, final NotificationListener listener) {
            String str;
            Object obj;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (data.getTime().hours > 9) {
                str = String.valueOf(data.getTime().hours);
            } else {
                str = AppEventsConstants.EVENT_PARAM_VALUE_NO + data.getTime().hours;
            }
            if (data.getTime().minutes > 9) {
                obj = Integer.valueOf(data.getTime().minutes);
            } else {
                obj = AppEventsConstants.EVENT_PARAM_VALUE_NO + data.getTime().minutes;
            }
            String str2 = str + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + obj;
            final SettingCellNotificationBinding settingCellNotificationBinding = this.binding;
            settingCellNotificationBinding.timeLabel.setText(str2);
            settingCellNotificationBinding.timePicker.setHour(data.getTime().hours);
            settingCellNotificationBinding.timePicker.setMinute(data.getTime().minutes / 15);
            settingCellNotificationBinding.timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$PushNotificationHolder$$ExternalSyntheticLambda0
                @Override // android.widget.TimePicker.OnTimeChangedListener
                public final void onTimeChanged(TimePicker timePicker, int i, int i2) {
                    SettingsViewAdapter.PushNotificationHolder.bind$lambda$0$0(SettingCellNotificationBinding.this, listener, timePicker, i, i2);
                }
            });
            settingCellNotificationBinding.notificationSwitch.setChecked(data.isEnabled());
            settingCellNotificationBinding.notificationSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$PushNotificationHolder$$ExternalSyntheticLambda1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SettingsViewAdapter.PushNotificationHolder.bind$lambda$0$1(SettingsViewAdapter.NotificationListener.this, this, compoundButton, z);
                }
            });
            settingCellNotificationBinding.pushTimeSetting.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter$PushNotificationHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingsViewAdapter.PushNotificationHolder.bind$lambda$0$2(SettingCellNotificationBinding.this, view);
                }
            });
            updatePushTimeSettingVisibility(data.isEnabled());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(SettingCellNotificationBinding settingCellNotificationBinding, NotificationListener notificationListener, TimePicker timePicker, int i, int i2) {
            int i3 = i2 * 15;
            settingCellNotificationBinding.timeLabel.setText((i > 9 ? Integer.valueOf(i) : AppEventsConstants.EVENT_PARAM_VALUE_NO + i) + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (i3 > 9 ? Integer.valueOf(i3) : AppEventsConstants.EVENT_PARAM_VALUE_NO + i3));
            notificationListener.onNotificationTimeChanged(new DailyNotificationTime(i, i3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(NotificationListener notificationListener, PushNotificationHolder pushNotificationHolder, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            notificationListener.onNotificationToggleChanged(z);
            pushNotificationHolder.updatePushTimeSettingVisibility(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$2(SettingCellNotificationBinding settingCellNotificationBinding, View view) {
            TimePicker timePicker = settingCellNotificationBinding.timePicker;
            TimePicker timePicker2 = settingCellNotificationBinding.timePicker;
            Intrinsics.checkNotNullExpressionValue(timePicker2, "timePicker");
            timePicker.setVisibility(timePicker2.getVisibility() == 8 ? 0 : 8);
        }

        private final void updatePushTimeSettingVisibility(boolean isEnabled) {
            if (isEnabled) {
                this.binding.pushTimeSetting.setVisibility(0);
            } else {
                this.binding.pushTimeSetting.setVisibility(8);
                this.binding.timePicker.setVisibility(8);
            }
        }

        /* compiled from: SettingsViewAdapter.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$PushNotificationHolder$Companion;", "", "<init>", "()V", "MINUTES_INTERVAL", "", "MINUTES", "", "", "getMINUTES", "()Ljava/util/List;", "HOURS", "getHOURS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final List<String> getMINUTES() {
                return PushNotificationHolder.MINUTES;
            }

            public final List<String> getHOURS() {
                return PushNotificationHolder.HOURS;
            }
        }
    }
}

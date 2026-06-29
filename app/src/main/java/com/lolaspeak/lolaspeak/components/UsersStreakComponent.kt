package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.StreakChallengeDayItemBinding;
import com.lolaspeak.lolaspeak.databinding.UsersStreakActivityDayBinding;
import com.lolaspeak.lolaspeak.databinding.UsersStreakComponentBinding;
import com.lolaspeak.lolaspeak.extensions.DateExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.profile.model.UserStreakState;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import io.sentry.Session;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UsersStreakComponent.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002#$B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0014\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010\u0016\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ:\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u001e\u001a\u00020\u0007J\u0010\u0010\u001f\u001a\u00020\u00102\b\b\u0001\u0010 \u001a\u00020\u0007J\u0006\u0010!\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0010R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/UsersStreakComponentBinding;", "activityDaysAdapter", "Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$ActivityDaysAdapter;", "onShareClickListener", "Lkotlin/Function0;", "", "onChangeIconClickListener", "displayMode", "Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$DisplayMode;", "setOnShareClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnChangeIconClickListener", "setData", "streaksCount", "freezeCount", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "showIconButton", "iconRes", "hideIconButton", "showChallengeStartedText", "DisplayMode", "ActivityDaysAdapter", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UsersStreakComponent extends FrameLayout {
    private final ActivityDaysAdapter activityDaysAdapter;
    private final UsersStreakComponentBinding binding;
    private DisplayMode displayMode;
    private Function0<Unit> onChangeIconClickListener;
    private Function0<Unit> onShareClickListener;

    /* compiled from: UsersStreakComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DisplayMode.values().length];
            try {
                iArr[DisplayMode.PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DisplayMode.ACHIEVEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UsersStreakComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UsersStreakComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsersStreakComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int dip2px;
        int dip2px2;
        int dip2px3;
        Intrinsics.checkNotNullParameter(context, "context");
        UsersStreakComponentBinding inflate = UsersStreakComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.displayMode = DisplayMode.PROFILE;
        BitmapShaderTextView challengeStartedTextView = inflate.challengeStartedTextView;
        Intrinsics.checkNotNullExpressionValue(challengeStartedTextView, "challengeStartedTextView");
        challengeStartedTextView.setVisibility(8);
        inflate.activityDaysRecyclerView.setLayoutManager(new GridLayoutManager(context, 7, 1, false));
        ActivityDaysAdapter activityDaysAdapter = new ActivityDaysAdapter();
        this.activityDaysAdapter = activityDaysAdapter;
        inflate.activityDaysRecyclerView.setAdapter(activityDaysAdapter);
        inflate.chooseIconButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.UsersStreakComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UsersStreakComponent.lambda$0$0(UsersStreakComponent.this, view);
            }
        });
        int[] UsersStreakComponent = R.styleable.UsersStreakComponent;
        Intrinsics.checkNotNullExpressionValue(UsersStreakComponent, "UsersStreakComponent");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, UsersStreakComponent, i, 0);
        int i2 = R.styleable.UsersStreakComponent_displayMode;
        DisplayMode displayMode = DisplayMode.PROFILE;
        int i3 = obtainStyledAttributes.getInt(i2, -1);
        this.displayMode = i3 >= 0 ? DisplayMode.values()[i3] : displayMode;
        obtainStyledAttributes.recycle();
        int i4 = WhenMappings.$EnumSwitchMapping$0[this.displayMode.ordinal()];
        if (i4 == 1) {
            inflate.getRoot().setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
            LinearLayout freezeContainer = inflate.freezeContainer;
            Intrinsics.checkNotNullExpressionValue(freezeContainer, "freezeContainer");
            freezeContainer.setVisibility(0);
            inflate.daysOnStreak.setTextSize(40.0f);
            LinearLayout shareStreakButtonCenter = inflate.shareStreakButtonCenter;
            Intrinsics.checkNotNullExpressionValue(shareStreakButtonCenter, "shareStreakButtonCenter");
            shareStreakButtonCenter.setVisibility(8);
            ImageView shareStreakButtonTop = inflate.shareStreakButtonTop;
            Intrinsics.checkNotNullExpressionValue(shareStreakButtonTop, "shareStreakButtonTop");
            shareStreakButtonTop.setVisibility(0);
            inflate.shareStreakButtonTop.setBackground(BackgroundFactory.INSTANCE.secondaryButton(context, 12.0f, 1.0f));
            inflate.shareStreakButtonTop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.UsersStreakComponent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UsersStreakComponent.lambda$0$2(UsersStreakComponent.this, view);
                }
            });
            dip2px = UIHelper.dip2px(context, 72.0f);
            dip2px2 = UIHelper.dip2px(context, -10.0f);
            dip2px3 = UIHelper.dip2px(context, 24.0f);
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            LinearLayout freezeContainer2 = inflate.freezeContainer;
            Intrinsics.checkNotNullExpressionValue(freezeContainer2, "freezeContainer");
            freezeContainer2.setVisibility(8);
            inflate.daysOnStreak.setTextSize(64.0f);
            ImageView shareStreakButtonTop2 = inflate.shareStreakButtonTop;
            Intrinsics.checkNotNullExpressionValue(shareStreakButtonTop2, "shareStreakButtonTop");
            shareStreakButtonTop2.setVisibility(8);
            dip2px = UIHelper.dip2px(context, 100.0f);
            dip2px2 = UIHelper.dip2px(context, -20.0f);
            dip2px3 = UIHelper.dip2px(context, 32.0f);
            LinearLayout shareStreakButtonCenter2 = inflate.shareStreakButtonCenter;
            Intrinsics.checkNotNullExpressionValue(shareStreakButtonCenter2, "shareStreakButtonCenter");
            shareStreakButtonCenter2.setVisibility(0);
            inflate.shareStreakButtonCenter.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.UsersStreakComponent$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UsersStreakComponent.lambda$0$3(UsersStreakComponent.this, view);
                }
            });
            LinearLayout shareStreakButtonCenter3 = inflate.shareStreakButtonCenter;
            Intrinsics.checkNotNullExpressionValue(shareStreakButtonCenter3, "shareStreakButtonCenter");
            LinearLayout linearLayout = shareStreakButtonCenter3;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = dip2px3;
                linearLayout.setLayoutParams(layoutParams2);
                TextView streakDaysChallengeText = inflate.streakDaysChallengeText;
                Intrinsics.checkNotNullExpressionValue(streakDaysChallengeText, "streakDaysChallengeText");
                TextView textView = streakDaysChallengeText;
                ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.topMargin = UIHelper.dip2px(context, 24.0f);
                textView.setLayoutParams(layoutParams4);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
        }
        ImageView flameIcon = inflate.flameIcon;
        Intrinsics.checkNotNullExpressionValue(flameIcon, "flameIcon");
        ImageView imageView = flameIcon;
        ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
        if (layoutParams5 != null) {
            layoutParams5.width = dip2px;
            layoutParams5.height = dip2px;
            imageView.setLayoutParams(layoutParams5);
            TextView daysOnStreak = inflate.daysOnStreak;
            Intrinsics.checkNotNullExpressionValue(daysOnStreak, "daysOnStreak");
            TextView textView2 = daysOnStreak;
            ViewGroup.LayoutParams layoutParams6 = textView2.getLayoutParams();
            if (layoutParams6 != null) {
                LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
                layoutParams7.topMargin = dip2px2;
                textView2.setLayoutParams(layoutParams7);
                RecyclerView activityDaysRecyclerView = inflate.activityDaysRecyclerView;
                Intrinsics.checkNotNullExpressionValue(activityDaysRecyclerView, "activityDaysRecyclerView");
                RecyclerView recyclerView = activityDaysRecyclerView;
                ViewGroup.LayoutParams layoutParams8 = recyclerView.getLayoutParams();
                if (layoutParams8 != null) {
                    LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) layoutParams8;
                    layoutParams9.topMargin = dip2px3;
                    recyclerView.setLayoutParams(layoutParams9);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public /* synthetic */ UsersStreakComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UsersStreakComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$DisplayMode;", "", "<init>", "(Ljava/lang/String;I)V", "PROFILE", "ACHIEVEMENT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DisplayMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DisplayMode[] $VALUES;
        public static final DisplayMode PROFILE = new DisplayMode("PROFILE", 0);
        public static final DisplayMode ACHIEVEMENT = new DisplayMode("ACHIEVEMENT", 1);

        private static final /* synthetic */ DisplayMode[] $values() {
            return new DisplayMode[]{PROFILE, ACHIEVEMENT};
        }

        public static EnumEntries<DisplayMode> getEntries() {
            return $ENTRIES;
        }

        public static DisplayMode valueOf(String str) {
            return (DisplayMode) Enum.valueOf(DisplayMode.class, str);
        }

        public static DisplayMode[] values() {
            return (DisplayMode[]) $VALUES.clone();
        }

        private DisplayMode(String str, int i) {
        }

        static {
            DisplayMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    static final void lambda$0$0(UsersStreakComponent usersStreakComponent, View view) {
        Function0<Unit> function0 = usersStreakComponent.onChangeIconClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    static final void lambda$0$2(UsersStreakComponent usersStreakComponent, View view) {
        Function0<Unit> function0 = usersStreakComponent.onShareClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    static final void lambda$0$3(UsersStreakComponent usersStreakComponent, View view) {
        Function0<Unit> function0 = usersStreakComponent.onShareClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setOnShareClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onShareClickListener = listener;
    }

    public final void setOnChangeIconClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onChangeIconClickListener = listener;
    }

    public final void setData(int streaksCount, int freezeCount, List<StreakData> streaks, final List<Integer> challengeStreaksDays, final int challengeStreaksProgress) {
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        final UsersStreakComponentBinding usersStreakComponentBinding = this.binding;
        usersStreakComponentBinding.daysOnStreak.setText(String.valueOf(streaksCount));
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_days_without_digit_capitalized, streaksCount);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        usersStreakComponentBinding.daysOnStreakTitle.setText(getResources().getString(R.string.screen_profile_progress_streak_title, quantityString));
        usersStreakComponentBinding.freezeTextView.setText(String.valueOf(freezeCount));
        this.activityDaysAdapter.submitList(streaks);
        usersStreakComponentBinding.challengeStreaksProgressView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.UsersStreakComponent$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                UsersStreakComponent.setData$lambda$0$0(challengeStreaksDays, this, usersStreakComponentBinding, challengeStreaksProgress);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$0$0(List list, UsersStreakComponent usersStreakComponent, UsersStreakComponentBinding usersStreakComponentBinding, int i) {
        int intValue;
        int i2;
        Integer num = (Integer) CollectionsKt.lastOrNull(list);
        if (num == null || (intValue = num.intValue()) == 0) {
            return;
        }
        Context context = usersStreakComponent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int dip2px = UIHelper.dip2px(context, 34.0f);
        GradientProgress challengeStreaksProgressView = usersStreakComponentBinding.challengeStreaksProgressView;
        Intrinsics.checkNotNullExpressionValue(challengeStreaksProgressView, "challengeStreaksProgressView");
        float f = intValue;
        GradientProgress.setProgress$default(challengeStreaksProgressView, (i / f) * 100, 0L, null, 6, null);
        usersStreakComponentBinding.challengeStreaksDaysContainerFront.removeAllViews();
        usersStreakComponentBinding.challengeStreaksDaysContainerBack.removeAllViews();
        int width = usersStreakComponentBinding.challengeStreaksProgressView.getWidth();
        LayoutInflater from = LayoutInflater.from(usersStreakComponent.getContext());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int intValue2 = ((Number) it.next()).intValue();
            Intrinsics.checkNotNullExpressionValue(usersStreakComponent.getContext(), "getContext(...)");
            float dip2px2 = (width * (intValue2 / f)) + UIHelper.dip2px(r6, intValue2 == 0 ? 0.0f : -6.0f);
            Intrinsics.checkNotNullExpressionValue(usersStreakComponent.getResources(), "getResources(...)");
            float layoutDirectionSign = dip2px2 * ResourcesExtKt.getLayoutDirectionSign(r6);
            StreakChallengeDayItemBinding inflate = StreakChallengeDayItemBinding.inflate(from, usersStreakComponentBinding.challengeStreaksDaysContainerFront, true);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            inflate.getRoot().setTranslationX(layoutDirectionSign);
            inflate.dayTextView.setText(String.valueOf(intValue2));
            View view = inflate.iconView;
            if (i < intValue2) {
                i2 = R.drawable.ic_gift_locked;
            } else {
                i2 = R.drawable.ic_gift_unlocked;
            }
            view.setBackgroundResource(i2);
            View view2 = new View(usersStreakComponent.getContext());
            view2.setTranslationX(layoutDirectionSign);
            view2.setLayoutParams(new FrameLayout.LayoutParams(dip2px, dip2px));
            view2.setBackgroundResource(R.drawable.ic_gift_background);
            usersStreakComponentBinding.challengeStreaksDaysContainerBack.addView(view2);
        }
    }

    public final void showIconButton(int iconRes) {
        LinearLayout chooseIconButton = this.binding.chooseIconButton;
        Intrinsics.checkNotNullExpressionValue(chooseIconButton, "chooseIconButton");
        chooseIconButton.setVisibility(0);
        this.binding.iconImageView.setImageResource(iconRes);
    }

    public final void hideIconButton() {
        LinearLayout chooseIconButton = this.binding.chooseIconButton;
        Intrinsics.checkNotNullExpressionValue(chooseIconButton, "chooseIconButton");
        chooseIconButton.setVisibility(8);
    }

    public final void showChallengeStartedText() {
        BitmapShaderTextView challengeStartedTextView = this.binding.challengeStartedTextView;
        Intrinsics.checkNotNullExpressionValue(challengeStartedTextView, "challengeStartedTextView");
        challengeStartedTextView.setVisibility(0);
        TextView streakDaysChallengeText = this.binding.streakDaysChallengeText;
        Intrinsics.checkNotNullExpressionValue(streakDaysChallengeText, "streakDaysChallengeText");
        TextView textView = streakDaysChallengeText;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams2.topMargin = UIHelper.dip2px(context, 24.0f);
            textView.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    /* compiled from: UsersStreakComponent.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0011H\u0016R\u0010\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$ActivityDaysAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "dateFormat", "Ljava/text/SimpleDateFormat;", "weekdayNames", "", "", "getWeekdayNames", "()Ljava/util/List;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "ActivityDayViewHolder", "ActivityDaysDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ActivityDaysAdapter extends ListAdapter<StreakData, RecyclerView.ViewHolder> {
        private final SimpleDateFormat dateFormat;

        public ActivityDaysAdapter() {
            super(new ActivityDaysDiffCallBack());
            this.dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> getWeekdayNames() {
            String str;
            String[] shortWeekdays = new DateFormatSymbols(new Locale(UserLanguageHelper.ENG_LANG_CODE)).getShortWeekdays();
            Intrinsics.checkNotNullExpressionValue(shortWeekdays, "getShortWeekdays(...)");
            String[] strArr = shortWeekdays;
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str2 : strArr) {
                if (str2 == null || str2.length() <= 1) {
                    str = "";
                } else {
                    str = str2.substring(0, 2);
                    Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                }
                arrayList.add(str);
            }
            return arrayList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            UsersStreakActivityDayBinding inflate = UsersStreakActivityDayBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ActivityDayViewHolder(this, inflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            StreakData item = getItem(position);
            Intrinsics.checkNotNull(item);
            ((ActivityDayViewHolder) holder).bind(item);
        }

        /* compiled from: UsersStreakComponent.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$ActivityDaysAdapter$ActivityDayViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/UsersStreakActivityDayBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$ActivityDaysAdapter;Lcom/lolaspeak/lolaspeak/databinding/UsersStreakActivityDayBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private final class ActivityDayViewHolder extends RecyclerView.ViewHolder {
            private final UsersStreakActivityDayBinding binding;
            final /* synthetic */ ActivityDaysAdapter this$0;

            /* compiled from: UsersStreakComponent.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ActivityDayViewHolder(ActivityDaysAdapter activityDaysAdapter, UsersStreakActivityDayBinding binding) {
                super(binding.getRoot());
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = activityDaysAdapter;
                this.binding = binding;
            }

            public final void bind(StreakData item) {
                int i;
                String str;
                Intrinsics.checkNotNullParameter(item, "item");
                ImageView imageView = this.binding.dayIcon;
                if (item.isFreeze()) {
                    i = R.drawable.users_streak_day_freeze_bg;
                } else {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[UserStreakState.INSTANCE.parse(item.getState()).ordinal()];
                    if (i2 == 1) {
                        i = R.drawable.users_streak_day_active_bg;
                    } else if (i2 == 2) {
                        i = R.drawable.users_streak_day_missed_bg;
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = R.drawable.users_streak_day_future_bg;
                    }
                }
                imageView.setImageResource(i);
                Date parse = this.this$0.dateFormat.parse(item.getDate());
                TextView textView = this.binding.dayLabel;
                if (parse != null) {
                    str = (CharSequence) this.this$0.getWeekdayNames().get(DateExtKt.getDayOfWeek(parse));
                }
                textView.setText(str);
                this.binding.dayLabel.setTextColor(this.itemView.getContext().getColor((parse == null || !DateExtKt.isToday(parse)) ? R.color.interface_int03 : R.color.interface_int01));
            }
        }

        /* compiled from: UsersStreakComponent.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/UsersStreakComponent$ActivityDaysAdapter$ActivityDaysDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class ActivityDaysDiffCallBack extends DiffUtil.ItemCallback<StreakData> {
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areItemsTheSame(StreakData oldItem, StreakData newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getDate(), newItem.getDate());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areContentsTheSame(StreakData oldItem, StreakData newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        }
    }

    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[UserStreakState.values().length];
        try {
            iArr[UserStreakState.ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UserStreakState.MISSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[UserStreakState.FUTURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
            }

}

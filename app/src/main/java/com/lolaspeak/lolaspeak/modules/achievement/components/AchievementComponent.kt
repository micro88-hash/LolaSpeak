package com.lolaspeak.lolaspeak.modules.achievement.components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.AchievementComponentBinding;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementComponent.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0016\u001a\u00020\u00102\b\b\u0001\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0007J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018J\u0018\u0010 \u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0007H\u0007J\u0010\u0010 \u001a\u00020\u00102\b\b\u0001\u0010\u0019\u001a\u00020\u0007J\u0014\u0010\"\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\b\u0010$\u001a\u00020\u0010H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/components/AchievementComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/AchievementComponentBinding;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "onShareClickListener", "Lkotlin/Function0;", "", "showShareButton", "show", "", "showTitle", "isNewAchievement", "setLogo", "image", "", "resId", "setKind", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "setLevel", "level", "setCourseLogo", "setResult", "totalAmount", "setOnShareClickListener", "listener", "onDetachedFromWindow", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementComponent extends ConstraintLayout {
    private final AchievementComponentBinding binding;
    private Function0<Unit> onShareClickListener;
    private ObjectAnimator starImageAnimator;

    /* compiled from: AchievementComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AchievementKind.values().length];
            try {
                iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AchievementComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AchievementComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        AchievementComponentBinding inflate = AchievementComponentBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(30000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.starImageAnimator = ofFloat;
        inflate.shareAchievementButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievement.components.AchievementComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AchievementComponent._init_$lambda$1(AchievementComponent.this, view);
            }
        });
    }

    public /* synthetic */ AchievementComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(AchievementComponent achievementComponent, View view) {
        Function0<Unit> function0 = achievementComponent.onShareClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showShareButton(boolean show) {
        this.binding.shareAchievementButton.setVisibility(show ? 0 : 8);
    }

    public final void showTitle(boolean isNewAchievement) {
        if (isNewAchievement) {
            this.binding.congratulationsText.setVisibility(0);
            this.binding.congratulationsSubtitle.setVisibility(0);
            this.binding.awardEarnedText.setVisibility(8);
        } else {
            this.binding.congratulationsText.setVisibility(8);
            this.binding.congratulationsSubtitle.setVisibility(8);
            this.binding.awardEarnedText.setVisibility(0);
        }
    }

    public final void setLogo(String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        ImageView achievementLogo = this.binding.achievementLogo;
        Intrinsics.checkNotNullExpressionValue(achievementLogo, "achievementLogo");
        DownloadImageTask.execute$default(new DownloadImageTask(achievementLogo), image, null, 2, null);
    }

    public final void setLogo(int resId) {
        this.binding.achievementLogo.setImageResource(resId);
    }

    public final void setKind(AchievementKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = 0;
        this.binding.achievementKindText.setVisibility(0);
        this.binding.courseLogo.setVisibility(8);
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                break;
            case 2:
                i = R.string.achievements_lord_of_time_title;
                break;
            case 3:
                i = R.string.achievements_pronunciation_guru_title;
                break;
            case 4:
                i = R.string.achievements_speaking_master_title;
                break;
            case 5:
                i = R.string.achievements_streak_power_title;
                break;
            case 6:
                i = R.string.achievements_word_wizard_title;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (i != 0) {
            this.binding.achievementKindText.setText(getResources().getString(i));
        } else {
            this.binding.achievementKindText.setVisibility(8);
        }
    }

    public final void setLevel(int level) {
        this.binding.achievementLevelText.setVisibility(0);
        this.binding.courseLogo.setVisibility(8);
        this.binding.achievementLevelText.setText(getResources().getString(R.string.achievements_level, Integer.valueOf(level)));
    }

    public final void setCourseLogo(String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.binding.achievementKindText.setVisibility(8);
        this.binding.achievementLevelText.setVisibility(8);
        this.binding.courseLogo.setVisibility(0);
        ImageView courseLogo = this.binding.courseLogo;
        Intrinsics.checkNotNullExpressionValue(courseLogo, "courseLogo");
        DownloadImageTask.execute$default(new DownloadImageTask(courseLogo), image, null, 2, null);
    }

    public final void setResult(AchievementKind kind, int totalAmount) {
        String str;
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                str = "";
                break;
            case 2:
                String quantityString = getResources().getQuantityString(R.plurals.common_plural_minutes, totalAmount, Integer.valueOf(totalAmount));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                str = getResources().getString(R.string.achievements_lord_of_time_result, quantityString);
                Intrinsics.checkNotNull(str);
                break;
            case 3:
                String quantityString2 = getResources().getQuantityString(R.plurals.common_plural_phrases, totalAmount, Integer.valueOf(totalAmount));
                Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                str = getResources().getString(R.string.achievements_pronunciation_guru_result, quantityString2);
                Intrinsics.checkNotNull(str);
                break;
            case 4:
                String quantityString3 = getResources().getQuantityString(R.plurals.common_plural_unique_words, totalAmount, Integer.valueOf(totalAmount));
                Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
                str = getResources().getString(R.string.achievements_speaking_master_result, quantityString3);
                Intrinsics.checkNotNull(str);
                break;
            case 5:
                String quantityString4 = getResources().getQuantityString(R.plurals.common_plural_days, totalAmount, Integer.valueOf(totalAmount));
                Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
                str = getResources().getString(R.string.achievements_streak_power_result, quantityString4);
                Intrinsics.checkNotNull(str);
                break;
            case 6:
                str = getResources().getQuantityString(R.plurals.common_plural_words_learned, totalAmount, Integer.valueOf(totalAmount));
                Intrinsics.checkNotNull(str);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.achievementResultText.setText(str);
    }

    public final void setResult(int resId) {
        this.binding.achievementResultText.setText(resId);
    }

    public final void setOnShareClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onShareClickListener = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.starImageAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.starImageAnimator = null;
    }
}

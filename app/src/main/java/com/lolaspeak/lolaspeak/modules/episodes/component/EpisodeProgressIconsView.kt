package com.lolaspeak.lolaspeak.modules.episodes.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.EpisodeProgressIconsViewBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeProgressIconsView.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J/\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/component/EpisodeProgressIconsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/EpisodeProgressIconsViewBinding;", "indicatorActive", "Landroid/graphics/drawable/Drawable;", "indicatorDisabled", "clean", "", "setTipsAreAvailable", "isAvailable", "", "activate", "practiceFinished", "quality", "pronunciationPassed", "tipsPassed", "(ZLjava/lang/Integer;ZZ)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeProgressIconsView extends LinearLayout {
    private final EpisodeProgressIconsViewBinding binding;
    private final Drawable indicatorActive;
    private final Drawable indicatorDisabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpisodeProgressIconsView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpisodeProgressIconsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeProgressIconsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        EpisodeProgressIconsViewBinding inflate = EpisodeProgressIconsViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.indicatorActive = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null);
        this.indicatorDisabled = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null);
    }

    public /* synthetic */ EpisodeProgressIconsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void clean() {
        EpisodeProgressIconsViewBinding episodeProgressIconsViewBinding = this.binding;
        episodeProgressIconsViewBinding.training.setImageResource(R.drawable.ic_training_disabled);
        episodeProgressIconsViewBinding.trainingIndicator.setBackground(this.indicatorDisabled);
        episodeProgressIconsViewBinding.pronunciation.setImageResource(R.drawable.ic_pronunciation_disabled);
        episodeProgressIconsViewBinding.pronunciationIndicator.setBackground(this.indicatorDisabled);
        episodeProgressIconsViewBinding.tips.setImageResource(R.drawable.ic_tips_disabled);
        episodeProgressIconsViewBinding.tipsIndicator.setBackground(this.indicatorDisabled);
        episodeProgressIconsViewBinding.action.setImageResource(R.drawable.ic_action_disabled);
        episodeProgressIconsViewBinding.actionIndicator.setBackground(this.indicatorDisabled);
    }

    public final void setTipsAreAvailable(boolean isAvailable) {
        LinearLayout tipsContainer = this.binding.tipsContainer;
        Intrinsics.checkNotNullExpressionValue(tipsContainer, "tipsContainer");
        tipsContainer.setVisibility(isAvailable ? 0 : 8);
    }

    public final void activate(boolean practiceFinished, Integer quality, boolean pronunciationPassed, boolean tipsPassed) {
        int i;
        int i2;
        int i3;
        int i4;
        EpisodeProgressIconsViewBinding episodeProgressIconsViewBinding = this.binding;
        ImageView imageView = episodeProgressIconsViewBinding.training;
        if (practiceFinished) {
            i = R.drawable.ic_training_completed;
        } else {
            i = R.drawable.ic_training_disabled;
        }
        imageView.setImageResource(i);
        episodeProgressIconsViewBinding.trainingIndicator.setBackground(practiceFinished ? this.indicatorActive : this.indicatorDisabled);
        ImageView imageView2 = episodeProgressIconsViewBinding.pronunciation;
        if (practiceFinished && pronunciationPassed) {
            i2 = R.drawable.ic_pronunciation_completed;
        } else {
            i2 = R.drawable.ic_pronunciation_disabled;
        }
        imageView2.setImageResource(i2);
        episodeProgressIconsViewBinding.pronunciationIndicator.setBackground((practiceFinished && pronunciationPassed) ? this.indicatorActive : this.indicatorDisabled);
        ImageView imageView3 = episodeProgressIconsViewBinding.tips;
        if (practiceFinished && tipsPassed) {
            i3 = R.drawable.ic_tips_completed;
        } else {
            i3 = R.drawable.ic_tips_disabled;
        }
        imageView3.setImageResource(i3);
        episodeProgressIconsViewBinding.tipsIndicator.setBackground((practiceFinished && tipsPassed) ? this.indicatorActive : this.indicatorDisabled);
        ImageView imageView4 = episodeProgressIconsViewBinding.action;
        if ((quality != null ? quality.intValue() : 0) >= 80) {
            i4 = R.drawable.ic_action_completed;
        } else {
            i4 = R.drawable.ic_action_disabled;
        }
        imageView4.setImageResource(i4);
        episodeProgressIconsViewBinding.actionIndicator.setBackground((quality != null ? quality.intValue() : 0) >= 80 ? this.indicatorActive : this.indicatorDisabled);
    }
}

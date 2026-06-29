package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.OscarModalComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import io.sentry.Session;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: OscarModalComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007J\u0014\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0002J \u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J.\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/components/OscarModalComponent;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/OscarModalComponentBinding;", "onEarnedLoscarClicked", "Lkotlin/Function0;", "", "updateBottomPadding", "bottomPadding", "setOnEarnedLoscarClickedListener", "listener", "showProgressView", "isWidget", "", "showUnlockedView", "hideAll", "progressCalculate", "count", "total", "hasOscar", "configure", "oscarModeUnlocked", "episodesOscarModeCountTotal", "episodesCountTotal", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OscarModalComponent extends LinearLayout {
    private final OscarModalComponentBinding binding;
    private Function0<Unit> onEarnedLoscarClicked;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OscarModalComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OscarModalComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OscarModalComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OscarModalComponentBinding inflate = OscarModalComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.oscarContainerProgressWidget.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.OscarModalComponent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OscarModalComponent.this.showProgressView(false);
            }
        });
        inflate.oscarContainerWidget.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.OscarModalComponent$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OscarModalComponent.this.showUnlockedView(false);
            }
        });
        inflate.closeOscarContainerProgressView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.OscarModalComponent$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OscarModalComponent.this.showProgressView(true);
            }
        });
        inflate.closeOscarContainerView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.OscarModalComponent$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OscarModalComponent.this.showUnlockedView(true);
            }
        });
        inflate.oscarContainerProgressWidgetContainer.setForeground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        inflate.oscarContainerWidgetContainer.setForeground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
    }

    public /* synthetic */ OscarModalComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void updateBottomPadding(int bottomPadding) {
        FrameLayout bottomSpacer = this.binding.bottomSpacer;
        Intrinsics.checkNotNullExpressionValue(bottomSpacer, "bottomSpacer");
        FrameLayout frameLayout = bottomSpacer;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = bottomPadding;
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void setOnEarnedLoscarClickedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onEarnedLoscarClicked = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showProgressView(boolean isWidget) {
        this.binding.bottomSpacer.setVisibility(0);
        if (isWidget) {
            this.binding.oscarContainerProgressWidget.setVisibility(0);
            this.binding.oscarContainerProgressView.setVisibility(8);
        } else {
            this.binding.oscarContainerProgressWidget.setVisibility(8);
            this.binding.oscarContainerProgressView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUnlockedView(boolean isWidget) {
        this.binding.bottomSpacer.setVisibility(0);
        if (isWidget) {
            this.binding.oscarContainerWidget.setVisibility(0);
            this.binding.oscarContainerView.setVisibility(8);
        } else {
            this.binding.oscarContainerWidget.setVisibility(8);
            this.binding.oscarContainerView.setVisibility(0);
        }
    }

    private final void hideAll() {
        this.binding.bottomSpacer.setVisibility(8);
        this.binding.oscarContainerProgressWidget.setVisibility(8);
        this.binding.oscarContainerWidget.setVisibility(8);
        this.binding.oscarContainerView.setVisibility(8);
        this.binding.oscarContainerProgressView.setVisibility(8);
    }

    private final int progressCalculate(int count, int total, boolean hasOscar) {
        if (hasOscar) {
            return 100;
        }
        if (total == 0) {
            return 0;
        }
        return (int) Math.min((count * 100.0d) / total, 100.0d);
    }

    public final void configure(boolean oscarModeUnlocked, int episodesOscarModeCountTotal, int episodesCountTotal, boolean hasOscar, boolean isWidget) {
        String str;
        String str2;
        String string;
        String str3;
        hideAll();
        int progressCalculate = progressCalculate(episodesOscarModeCountTotal, episodesCountTotal, hasOscar);
        this.binding.oscarProgress.setProgress(progressCalculate);
        this.binding.oscarProgressWidget.setProgress(progressCalculate);
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources)) {
            str = episodesCountTotal + DomExceptionUtils.SEPARATOR + episodesOscarModeCountTotal;
        } else {
            str = episodesOscarModeCountTotal + DomExceptionUtils.SEPARATOR + episodesCountTotal;
        }
        String string2 = getContext().getString(R.string.episode_info_oscar_mode_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_miniwidget);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_description_completed);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        TextView textView = this.binding.oscarContainerProgressWidgetDescription;
        if (progressCalculate == 100) {
            str2 = string4;
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(string3, Arrays.copyOf(new Object[]{str, string2}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            str2 = format;
        }
        textView.setText(str2);
        if (progressCalculate == 100) {
            string = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_title_bravo);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        String str4 = string;
        this.binding.oscarContainerProgressWidgetTitle.setText(str4);
        String string5 = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_description);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        TextView textView2 = this.binding.oscarContainerProgressViewDescription;
        if (progressCalculate == 100) {
            str3 = string4;
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(string5, Arrays.copyOf(new Object[]{str, string2}, 2));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            str3 = format2;
        }
        textView2.setText(str3);
        this.binding.oscarContainerProgressViewTitle.setText(str4);
        String string6 = getContext().getString(R.string.screen_episodes_modal_episode_oscar_unlocked_description);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        TextView textView3 = this.binding.oscarContainerViewDescription;
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String format3 = String.format(string6, Arrays.copyOf(new Object[]{string2}, 1));
        Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
        textView3.setText(format3);
        String string7 = getContext().getString(R.string.screen_episodes_modal_episode_oscar_unlocked_miniwidget);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        TextView textView4 = this.binding.oscarContainerWidgetDescription;
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String format4 = String.format(string7, Arrays.copyOf(new Object[]{string2}, 1));
        Intrinsics.checkNotNullExpressionValue(format4, "format(...)");
        textView4.setText(format4);
        if (oscarModeUnlocked && progressCalculate == 0) {
            showUnlockedView(isWidget);
        } else if (progressCalculate > 0) {
            showProgressView(isWidget);
        }
        if (progressCalculate == 100) {
            this.binding.oscarContainerProgressWidget.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.OscarModalComponent$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OscarModalComponent.configure$lambda$0(OscarModalComponent.this, view);
                }
            });
            this.binding.oscarContainerProgressView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.OscarModalComponent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OscarModalComponent.configure$lambda$1(OscarModalComponent.this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$0(OscarModalComponent oscarModalComponent, View view) {
        Function0<Unit> function0 = oscarModalComponent.onEarnedLoscarClicked;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$1(OscarModalComponent oscarModalComponent, View view) {
        Function0<Unit> function0 = oscarModalComponent.onEarnedLoscarClicked;
        if (function0 != null) {
            function0.invoke();
        }
    }
}

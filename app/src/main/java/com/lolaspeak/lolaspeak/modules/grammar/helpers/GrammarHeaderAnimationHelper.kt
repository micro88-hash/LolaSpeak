package com.lolaspeak.lolaspeak.modules.grammar.helpers;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout;
import com.lolaspeak.lolaspeak.databinding.FragmentGrammarBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarHeaderAnimationHelper.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ*\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0002J2\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0002J*\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0002J*\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/helpers/GrammarHeaderAnimationHelper;", "", "<init>", "()V", "DURATION", "", "animateHeaderCollapsedToExpanded", "", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentGrammarBinding;", "animateHeaderCollapsedToSearch", "animateHeaderExpandedToCollapsed", "animateHeaderExpandedToSearch", "animateHeaderSearchToCollapsed", "animatViewAlpha", "view", "Landroid/view/View;", "toAlpha", "", "duration", "startDelay", "animateViewMarginTop", "fromMargin", "", "toMargin", "animateViewScale", "toScale", "animateViewTranslationY", "toPosition", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarHeaderAnimationHelper {
    private static final long DURATION = 300;
    public static final GrammarHeaderAnimationHelper INSTANCE = new GrammarHeaderAnimationHelper();

    private GrammarHeaderAnimationHelper() {
    }

    public final void animateHeaderCollapsedToExpanded(FragmentGrammarBinding binding) {
        ConstraintLayout root;
        Context context;
        if (binding == null || (root = binding.getRoot()) == null || (context = root.getContext()) == null) {
            return;
        }
        float dip2px = UIHelper.dip2px(context, 48.0f);
        GrammarHeaderAnimationHelper grammarHeaderAnimationHelper = INSTANCE;
        FrameLayout currentGrammarLevelContainer = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer");
        animateViewTranslationY$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, dip2px, DURATION, 0L, 8, null);
        FrameLayout currentGrammarLevelContainer2 = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer2, "currentGrammarLevelContainer");
        animateViewScale$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer2, 2.0f, 225L, 0L, 8, null);
        FrameLayout currentGrammarLevelContainer3 = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer3, "currentGrammarLevelContainer");
        grammarHeaderAnimationHelper.animatViewAlpha(currentGrammarLevelContainer3, 0.0f, 0L, 225L);
        View chevronIconExpand = binding.chevronIconExpand;
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand");
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconExpand, 0.0f, 75L, 0L, 8, null);
        View chevronIconCollapse = binding.chevronIconCollapse;
        Intrinsics.checkNotNullExpressionValue(chevronIconCollapse, "chevronIconCollapse");
        grammarHeaderAnimationHelper.animatViewAlpha(chevronIconCollapse, 1.0f, 75L, 225L);
        NestedScrollableConstraintLayout grammarLevelPagerContainer = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer, "grammarLevelPagerContainer");
        grammarHeaderAnimationHelper.animatViewAlpha(grammarLevelPagerContainer, 1.0f, 0L, 225L);
        int dip2px2 = UIHelper.dip2px(context, -72.0f);
        int dip2px3 = UIHelper.dip2px(context, -12.0f);
        NestedScrollableConstraintLayout grammarLevelPagerContainer2 = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer2, "grammarLevelPagerContainer");
        animateViewMarginTop$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer2, dip2px2, dip2px3, 225L, 0L, 16, null);
        NestedScrollableConstraintLayout grammarLevelPagerContainer3 = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer3, "grammarLevelPagerContainer");
        grammarHeaderAnimationHelper.animateViewMarginTop(grammarLevelPagerContainer3, dip2px3, 0, 75L, 225L);
    }

    public final void animateHeaderCollapsedToSearch(FragmentGrammarBinding binding) {
        ConstraintLayout root;
        if (binding == null || (root = binding.getRoot()) == null || root.getContext() == null) {
            return;
        }
        GrammarHeaderAnimationHelper grammarHeaderAnimationHelper = INSTANCE;
        FrameLayout currentGrammarLevelContainer = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer");
        animatViewAlpha$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 0.0f, 150L, 0L, 8, null);
        TextView titleText = binding.titleText;
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText");
        animatViewAlpha$default(grammarHeaderAnimationHelper, titleText, 0.0f, 150L, 0L, 8, null);
        ImageButton searchOpenButton = binding.searchOpenButton;
        Intrinsics.checkNotNullExpressionValue(searchOpenButton, "searchOpenButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchOpenButton, 0.0f, 150L, 0L, 8, null);
        ImageButton profileButton = binding.profileButton;
        Intrinsics.checkNotNullExpressionValue(profileButton, "profileButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, profileButton, 0.0f, 150L, 0L, 8, null);
        View chevronIconExpand = binding.chevronIconExpand;
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand");
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconExpand, 0.0f, 150L, 0L, 8, null);
        EditText searchTextInput = binding.searchTextInput;
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchTextInput, 1.0f, 150L, 0L, 8, null);
        TextView searchCancelButton = binding.searchCancelButton;
        Intrinsics.checkNotNullExpressionValue(searchCancelButton, "searchCancelButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchCancelButton, 1.0f, 150L, 0L, 8, null);
    }

    public final void animateHeaderExpandedToCollapsed(FragmentGrammarBinding binding) {
        ConstraintLayout root;
        Context context;
        if (binding == null || (root = binding.getRoot()) == null || (context = root.getContext()) == null) {
            return;
        }
        GrammarHeaderAnimationHelper grammarHeaderAnimationHelper = INSTANCE;
        FrameLayout currentGrammarLevelContainer = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer");
        animateViewTranslationY$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 0.0f, DURATION, 0L, 8, null);
        FrameLayout currentGrammarLevelContainer2 = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer2, "currentGrammarLevelContainer");
        grammarHeaderAnimationHelper.animateViewScale(currentGrammarLevelContainer2, 1.0f, 225L, 75L);
        FrameLayout currentGrammarLevelContainer3 = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer3, "currentGrammarLevelContainer");
        animatViewAlpha$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer3, 1.0f, 0L, 0L, 8, null);
        View chevronIconExpand = binding.chevronIconExpand;
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand");
        grammarHeaderAnimationHelper.animatViewAlpha(chevronIconExpand, 1.0f, 75L, 225L);
        View chevronIconCollapse = binding.chevronIconCollapse;
        Intrinsics.checkNotNullExpressionValue(chevronIconCollapse, "chevronIconCollapse");
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconCollapse, 0.0f, 75L, 0L, 8, null);
        NestedScrollableConstraintLayout grammarLevelPagerContainer = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer, "grammarLevelPagerContainer");
        animatViewAlpha$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer, 0.0f, 0L, 0L, 8, null);
        int dip2px = UIHelper.dip2px(context, -72.0f);
        int dip2px2 = UIHelper.dip2px(context, -12.0f);
        NestedScrollableConstraintLayout grammarLevelPagerContainer2 = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer2, "grammarLevelPagerContainer");
        animateViewMarginTop$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer2, 0, dip2px2, 75L, 0L, 16, null);
        NestedScrollableConstraintLayout grammarLevelPagerContainer3 = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer3, "grammarLevelPagerContainer");
        grammarHeaderAnimationHelper.animateViewMarginTop(grammarLevelPagerContainer3, dip2px2, dip2px, 225L, 75L);
    }

    public final void animateHeaderExpandedToSearch(FragmentGrammarBinding binding) {
        ConstraintLayout root;
        Context context;
        if (binding == null || (root = binding.getRoot()) == null || (context = root.getContext()) == null) {
            return;
        }
        GrammarHeaderAnimationHelper grammarHeaderAnimationHelper = INSTANCE;
        TextView titleText = binding.titleText;
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText");
        animatViewAlpha$default(grammarHeaderAnimationHelper, titleText, 0.0f, 150L, 0L, 8, null);
        ImageButton searchOpenButton = binding.searchOpenButton;
        Intrinsics.checkNotNullExpressionValue(searchOpenButton, "searchOpenButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchOpenButton, 0.0f, 150L, 0L, 8, null);
        ImageButton profileButton = binding.profileButton;
        Intrinsics.checkNotNullExpressionValue(profileButton, "profileButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, profileButton, 0.0f, 150L, 0L, 8, null);
        FrameLayout currentGrammarLevelContainer = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer");
        animateViewTranslationY$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 0.0f, DURATION, 0L, 8, null);
        FrameLayout currentGrammarLevelContainer2 = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer2, "currentGrammarLevelContainer");
        grammarHeaderAnimationHelper.animateViewScale(currentGrammarLevelContainer2, 1.0f, 225L, 75L);
        View chevronIconCollapse = binding.chevronIconCollapse;
        Intrinsics.checkNotNullExpressionValue(chevronIconCollapse, "chevronIconCollapse");
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconCollapse, 0.0f, 75L, 0L, 8, null);
        NestedScrollableConstraintLayout grammarLevelPagerContainer = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer, "grammarLevelPagerContainer");
        animatViewAlpha$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer, 0.0f, 0L, 0L, 8, null);
        int dip2px = UIHelper.dip2px(context, -72.0f);
        int dip2px2 = UIHelper.dip2px(context, -12.0f);
        NestedScrollableConstraintLayout grammarLevelPagerContainer2 = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer2, "grammarLevelPagerContainer");
        animateViewMarginTop$default(grammarHeaderAnimationHelper, grammarLevelPagerContainer2, 0, dip2px2, 75L, 0L, 16, null);
        NestedScrollableConstraintLayout grammarLevelPagerContainer3 = binding.grammarLevelPagerContainer;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPagerContainer3, "grammarLevelPagerContainer");
        grammarHeaderAnimationHelper.animateViewMarginTop(grammarLevelPagerContainer3, dip2px2, dip2px, 225L, 75L);
        EditText searchTextInput = binding.searchTextInput;
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchTextInput, 1.0f, 150L, 0L, 8, null);
        TextView searchCancelButton = binding.searchCancelButton;
        Intrinsics.checkNotNullExpressionValue(searchCancelButton, "searchCancelButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchCancelButton, 1.0f, 150L, 0L, 8, null);
    }

    public final void animateHeaderSearchToCollapsed(FragmentGrammarBinding binding) {
        ConstraintLayout root;
        if (binding == null || (root = binding.getRoot()) == null || root.getContext() == null) {
            return;
        }
        GrammarHeaderAnimationHelper grammarHeaderAnimationHelper = INSTANCE;
        EditText searchTextInput = binding.searchTextInput;
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchTextInput, 0.0f, 150L, 0L, 8, null);
        TextView searchCancelButton = binding.searchCancelButton;
        Intrinsics.checkNotNullExpressionValue(searchCancelButton, "searchCancelButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchCancelButton, 0.0f, 150L, 0L, 8, null);
        FrameLayout currentGrammarLevelContainer = binding.currentGrammarLevelContainer;
        Intrinsics.checkNotNullExpressionValue(currentGrammarLevelContainer, "currentGrammarLevelContainer");
        animatViewAlpha$default(grammarHeaderAnimationHelper, currentGrammarLevelContainer, 1.0f, 150L, 0L, 8, null);
        TextView titleText = binding.titleText;
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText");
        animatViewAlpha$default(grammarHeaderAnimationHelper, titleText, 1.0f, 150L, 0L, 8, null);
        ImageButton searchOpenButton = binding.searchOpenButton;
        Intrinsics.checkNotNullExpressionValue(searchOpenButton, "searchOpenButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, searchOpenButton, 1.0f, 150L, 0L, 8, null);
        ImageButton profileButton = binding.profileButton;
        Intrinsics.checkNotNullExpressionValue(profileButton, "profileButton");
        animatViewAlpha$default(grammarHeaderAnimationHelper, profileButton, 1.0f, 150L, 0L, 8, null);
        View chevronIconExpand = binding.chevronIconExpand;
        Intrinsics.checkNotNullExpressionValue(chevronIconExpand, "chevronIconExpand");
        animatViewAlpha$default(grammarHeaderAnimationHelper, chevronIconExpand, 1.0f, 150L, 0L, 8, null);
    }

    static /* synthetic */ void animatViewAlpha$default(GrammarHeaderAnimationHelper grammarHeaderAnimationHelper, View view, float f, long j, long j2, int i, Object obj) {
        if ((i & 8) != 0) {
            j2 = 0;
        }
        grammarHeaderAnimationHelper.animatViewAlpha(view, f, j, j2);
    }

    private final void animatViewAlpha(final View view, final float toAlpha, long duration, long startDelay) {
        view.animate().alpha(toAlpha).setDuration(duration).setStartDelay(startDelay).setInterpolator(new LinearInterpolator()).withLayer().withStartAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.helpers.GrammarHeaderAnimationHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                GrammarHeaderAnimationHelper.animatViewAlpha$lambda$0(toAlpha, view);
            }
        }).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.helpers.GrammarHeaderAnimationHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                GrammarHeaderAnimationHelper.animatViewAlpha$lambda$1(toAlpha, view);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animatViewAlpha$lambda$0(float f, View view) {
        if (f > 0.0f) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animatViewAlpha$lambda$1(float f, View view) {
        if (f == 0.0f) {
            view.setVisibility(4);
        }
    }

    static /* synthetic */ void animateViewMarginTop$default(GrammarHeaderAnimationHelper grammarHeaderAnimationHelper, View view, int i, int i2, long j, long j2, int i3, Object obj) {
        grammarHeaderAnimationHelper.animateViewMarginTop(view, i, i2, j, (i3 & 16) != 0 ? 0L : j2);
    }

    private final void animateViewMarginTop(final View view, int fromMargin, int toMargin, long duration, long startDelay) {
        ValueAnimator ofInt = ValueAnimator.ofInt(fromMargin, toMargin);
        ofInt.setDuration(duration);
        ofInt.setStartDelay(startDelay);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.helpers.GrammarHeaderAnimationHelper$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                GrammarHeaderAnimationHelper.animateViewMarginTop$lambda$0$0(view, valueAnimator);
            }
        });
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateViewMarginTop$lambda$0$0(View view, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = intValue;
        view.setLayoutParams(marginLayoutParams);
    }

    static /* synthetic */ void animateViewScale$default(GrammarHeaderAnimationHelper grammarHeaderAnimationHelper, View view, float f, long j, long j2, int i, Object obj) {
        if ((i & 8) != 0) {
            j2 = 0;
        }
        grammarHeaderAnimationHelper.animateViewScale(view, f, j, j2);
    }

    private final void animateViewScale(View view, float toScale, long duration, long startDelay) {
        view.setPivotY(0.0f);
        view.animate().scaleX(toScale).scaleY(toScale).setDuration(duration).setStartDelay(startDelay).setInterpolator(new LinearInterpolator()).withLayer().start();
    }

    static /* synthetic */ void animateViewTranslationY$default(GrammarHeaderAnimationHelper grammarHeaderAnimationHelper, View view, float f, long j, long j2, int i, Object obj) {
        if ((i & 8) != 0) {
            j2 = 0;
        }
        grammarHeaderAnimationHelper.animateViewTranslationY(view, f, j, j2);
    }

    private final void animateViewTranslationY(View view, float toPosition, long duration, long startDelay) {
        view.animate().translationY(toPosition).setDuration(duration).setStartDelay(startDelay).setInterpolator(new LinearInterpolator()).withLayer().start();
    }
}

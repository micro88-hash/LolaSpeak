package com.lolaspeak.lolaspeak.helpers;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.media3.extractor.ts.PsExtractor;
import com.lolaspeak.lolaspeak.components.RoundedCompositeDrawable;
import io.sentry.ProfilingTraceData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundFactory.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b'\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\u000eJQ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002J8\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0002J\"\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010$\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010%\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010'\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010(\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010)\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010*\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010,\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010-\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010.\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010/\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00100\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00101\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00102\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00103\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00104\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00105\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00106\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u00107\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\u000e\u00108\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u00109\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010:\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010;\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\"\u0010<\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010=\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\"\u0010>\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t¨\u0006?"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/BackgroundFactory;", "", "<init>", "()V", "createRoundedCompositeDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "radiusDp", "", "strokeWidthDp", "borderResId", "", "fillResId", "(Landroid/content/Context;FFLjava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "topStartDp", "topEndDp", "bottomEndDp", "bottomStartDp", "(Landroid/content/Context;FFFFFLjava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "addIfNotNull", "", "Landroid/graphics/drawable/StateListDrawable;", "state", "", "drawable", "buildStateListDrawable", "normal", "pressed", "focused", "selected", "disabled", "primaryButton", "primaryButtonLoading", "secondaryButton", "highlightedButton", "gradientButton", "greenButton", "textInput", "segmentedProgressNormal", "segmentedProgressCurrent", "listItemNormal", "listItemGradientBorder", "listItemSelected", "listItemCorrect", "listItemIncorrect", "normalTextInput", "focusedTextInput", "cardViewNormal", "cardViewGreen", "paywallBadge", "grammarSpeakingCurrentTaskCorrect", "grammarSpeakingCurrentTaskIncorrect", "grammarSpeakingChatTask", "grammarSpeakingChatCorrect", "grammarSpeakingChatIncorrect", "chatBottomPanel", "chatPartnerMessage", "chatUserMessage", "chatInfoItem", "chatHintButton", "chatFreeSpeakingErrorAnswer", "chatTaskContainerNormal", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BackgroundFactory {
    public static final BackgroundFactory INSTANCE = new BackgroundFactory();

    private BackgroundFactory() {
    }

    private final Drawable createRoundedCompositeDrawable(Context context, float radiusDp, float strokeWidthDp, Integer borderResId, Integer fillResId) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3 = null;
        if (borderResId != null) {
            Drawable drawable4 = AppCompatResources.getDrawable(context, borderResId.intValue());
            drawable = drawable4 != null ? drawable4.mutate() : null;
        } else {
            drawable = null;
        }
        if (fillResId != null && (drawable2 = AppCompatResources.getDrawable(context, fillResId.intValue())) != null) {
            drawable3 = drawable2.mutate();
        }
        return new RoundedCompositeDrawable(context, radiusDp, strokeWidthDp, drawable, drawable3);
    }

    private final Drawable createRoundedCompositeDrawable(Context context, float topStartDp, float topEndDp, float bottomEndDp, float bottomStartDp, float strokeWidthDp, Integer borderResId, Integer fillResId) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3 = null;
        if (borderResId != null) {
            Drawable drawable4 = AppCompatResources.getDrawable(context, borderResId.intValue());
            drawable = drawable4 != null ? drawable4.mutate() : null;
        } else {
            drawable = null;
        }
        if (fillResId != null && (drawable2 = AppCompatResources.getDrawable(context, fillResId.intValue())) != null) {
            drawable3 = drawable2.mutate();
        }
        return new RoundedCompositeDrawable(context, topStartDp, topEndDp, bottomEndDp, bottomStartDp, strokeWidthDp, drawable, drawable3);
    }

    private final void addIfNotNull(StateListDrawable stateListDrawable, int[] iArr, Drawable drawable) {
        if (drawable != null) {
            stateListDrawable.addState(iArr, drawable);
        }
    }

    private final StateListDrawable buildStateListDrawable(Drawable normal, Drawable pressed, Drawable focused, Drawable selected, Drawable disabled) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        BackgroundFactory backgroundFactory = INSTANCE;
        backgroundFactory.addIfNotNull(stateListDrawable, new int[]{-16842910}, disabled);
        backgroundFactory.addIfNotNull(stateListDrawable, new int[]{R.attr.state_selected}, selected);
        backgroundFactory.addIfNotNull(stateListDrawable, new int[]{R.attr.state_pressed}, pressed);
        backgroundFactory.addIfNotNull(stateListDrawable, new int[]{R.attr.state_focused}, focused);
        stateListDrawable.addState(new int[0], normal);
        return stateListDrawable;
    }

    public static /* synthetic */ Drawable primaryButton$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.primaryButton(context, f, f2);
    }

    public final Drawable primaryButton(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_fill));
        Drawable createRoundedCompositeDrawable2 = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_fill));
        createRoundedCompositeDrawable2.setAlpha(204);
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_fill)));
    }

    public static /* synthetic */ Drawable primaryButtonLoading$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.primaryButtonLoading(context, f, f2);
    }

    public final Drawable primaryButtonLoading(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_fill));
        createRoundedCompositeDrawable.setAlpha(204);
        return createRoundedCompositeDrawable;
    }

    public static /* synthetic */ Drawable secondaryButton$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.secondaryButton(context, f, f2);
    }

    public final Drawable secondaryButton(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_fill));
        Drawable createRoundedCompositeDrawable2 = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_fill));
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM);
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_fill)));
    }

    public static /* synthetic */ Drawable highlightedButton$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.highlightedButton(context, f, f2);
    }

    public final Drawable highlightedButton(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_fill));
        Drawable createRoundedCompositeDrawable2 = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_fill));
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM);
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null);
    }

    public static /* synthetic */ Drawable gradientButton$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.gradientButton(context, f, f2);
    }

    public final Drawable gradientButton(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_fill));
        Drawable createRoundedCompositeDrawable2 = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_fill));
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM);
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null);
    }

    public static /* synthetic */ Drawable greenButton$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.greenButton(context, f, f2);
    }

    public final Drawable greenButton(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_fill));
        Drawable createRoundedCompositeDrawable2 = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_fill));
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM);
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null);
    }

    public static /* synthetic */ Drawable textInput$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.textInput(context, f, f2);
    }

    public final Drawable textInput(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return buildStateListDrawable(createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill)), null, createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_focused), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill)), createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_error), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill)), null);
    }

    public static /* synthetic */ Drawable segmentedProgressNormal$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 2.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.segmentedProgressNormal(context, f, f2);
    }

    public final Drawable segmentedProgressNormal(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_fill_normal));
    }

    public static /* synthetic */ Drawable segmentedProgressCurrent$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 2.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.segmentedProgressCurrent(context, f, f2);
    }

    public final Drawable segmentedProgressCurrent(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_border_current), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_fill_current));
    }

    public static /* synthetic */ Drawable listItemNormal$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.listItemNormal(context, f, f2);
    }

    public final Drawable listItemNormal(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_normal_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_normal_fill));
    }

    public static /* synthetic */ Drawable listItemGradientBorder$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.listItemGradientBorder(context, f, f2);
    }

    public final Drawable listItemGradientBorder(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_border_yellow_blue_pink), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_normal_fill));
    }

    public static /* synthetic */ Drawable listItemSelected$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.listItemSelected(context, f, f2);
    }

    public final Drawable listItemSelected(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill));
    }

    public static /* synthetic */ Drawable listItemCorrect$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.listItemCorrect(context, f, f2);
    }

    public final Drawable listItemCorrect(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_correct_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_correct_fill));
    }

    public static /* synthetic */ Drawable listItemIncorrect$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.listItemIncorrect(context, f, f2);
    }

    public final Drawable listItemIncorrect(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_incorrect_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_incorrect_fill));
    }

    public static /* synthetic */ Drawable normalTextInput$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.normalTextInput(context, f, f2);
    }

    public final Drawable normalTextInput(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill));
    }

    public static /* synthetic */ Drawable focusedTextInput$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.focusedTextInput(context, f, f2);
    }

    public final Drawable focusedTextInput(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_focused), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill));
    }

    public static /* synthetic */ Drawable cardViewNormal$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.cardViewNormal(context, f, f2);
    }

    public final Drawable cardViewNormal(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.estimated_result_item_bg));
    }

    public static /* synthetic */ Drawable cardViewGreen$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.cardViewGreen(context, f, f2);
    }

    public final Drawable cardViewGreen(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_green_fill));
    }

    public static /* synthetic */ Drawable paywallBadge$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 30.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.paywallBadge(context, f, f2);
    }

    public final Drawable paywallBadge(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.paywall_badge_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.paywall_badge_fill));
    }

    public static /* synthetic */ Drawable grammarSpeakingCurrentTaskCorrect$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.grammarSpeakingCurrentTaskCorrect(context, f, f2);
    }

    public final Drawable grammarSpeakingCurrentTaskCorrect(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_correct_border), null);
    }

    public static /* synthetic */ Drawable grammarSpeakingCurrentTaskIncorrect$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.grammarSpeakingCurrentTaskIncorrect(context, f, f2);
    }

    public final Drawable grammarSpeakingCurrentTaskIncorrect(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_incorrect_border), null);
    }

    public static /* synthetic */ Drawable grammarSpeakingChatTask$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 16.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.grammarSpeakingChatTask(context, f, f2);
    }

    public final Drawable grammarSpeakingChatTask(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_task_fill));
    }

    public static /* synthetic */ Drawable grammarSpeakingChatCorrect$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 16.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.grammarSpeakingChatCorrect(context, f, f2);
    }

    public final Drawable grammarSpeakingChatCorrect(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_correct_fill));
    }

    public static /* synthetic */ Drawable grammarSpeakingChatIncorrect$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 16.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.grammarSpeakingChatIncorrect(context, f, f2);
    }

    public final Drawable grammarSpeakingChatIncorrect(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_incorrect_fill));
    }

    public final Drawable chatBottomPanel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, 32.0f, 32.0f, 0.0f, 0.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_bottom_panel_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_bottom_panel_fill));
    }

    public final Drawable chatPartnerMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, 16.0f, 16.0f, 16.0f, 0.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_partner_message_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_partner_message_fill));
    }

    public final Drawable chatUserMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, 16.0f, 16.0f, 0.0f, 16.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_user_message_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_user_message_fill));
    }

    public final Drawable chatInfoItem(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, 16.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.bg_white), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_info_item_background));
    }

    public static /* synthetic */ Drawable chatHintButton$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 24.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.chatHintButton(context, f, f2);
    }

    public final Drawable chatHintButton(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable createRoundedCompositeDrawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_hint_button_fill));
        Drawable createRoundedCompositeDrawable2 = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_hint_button_fill));
        createRoundedCompositeDrawable2.setAlpha(242);
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null);
    }

    public static /* synthetic */ Drawable chatFreeSpeakingErrorAnswer$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 16.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.chatFreeSpeakingErrorAnswer(context, f, f2);
    }

    public final Drawable chatFreeSpeakingErrorAnswer(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.free_speaking_error_answer_border), null);
    }

    public static /* synthetic */ Drawable chatTaskContainerNormal$default(BackgroundFactory backgroundFactory, Context context, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 16.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return backgroundFactory.chatTaskContainerNormal(context, f, f2);
    }

    public final Drawable chatTaskContainerNormal(Context context, float radiusDp, float strokeWidthDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_task_container_normal_border), null);
    }
}

package com.lolaspeak.lolaspeak.modules.contentfilter.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.SpeakFilterComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterComponent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\fH\u0002J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001a\u0010\u0016\u001a\u00020\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/components/ContentFilterComponent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakFilterComponentBinding;", "onRemoveButtonClicked", "Lkotlin/Function0;", "", "onFilterButtonClicked", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "resetFilters", "setFilter", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "setOnRemoveButtonClickListener", "listener", "setOnFilterButtonClickListener", "onInterceptTouchEvent", "", "e", "Landroid/view/MotionEvent;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterComponent extends FrameLayout {
    private final SpeakFilterComponentBinding binding;
    private Function1<? super ContentFilterKind, Unit> onFilterButtonClicked;
    private Function0<Unit> onRemoveButtonClicked;

    /* compiled from: ContentFilterComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContentFilterKind.values().length];
            try {
                iArr[ContentFilterKind.LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentFilterKind.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContentFilterComponent(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentFilterComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        SpeakFilterComponentBinding inflate = SpeakFilterComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.removeFiltersButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContentFilterComponent._init_$lambda$0(ContentFilterComponent.this, view);
            }
        });
        inflate.levelButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContentFilterComponent._init_$lambda$1(ContentFilterComponent.this, view);
            }
        });
        inflate.categoryButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContentFilterComponent._init_$lambda$2(ContentFilterComponent.this, view);
            }
        });
        resetFilters();
    }

    public /* synthetic */ ContentFilterComponent(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(ContentFilterComponent contentFilterComponent, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        contentFilterComponent.resetFilters();
        Function0<Unit> function0 = contentFilterComponent.onRemoveButtonClicked;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(ContentFilterComponent contentFilterComponent, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        Function1<? super ContentFilterKind, Unit> function1 = contentFilterComponent.onFilterButtonClicked;
        if (function1 != null) {
            function1.invoke(ContentFilterKind.LEVEL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(ContentFilterComponent contentFilterComponent, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        Function1<? super ContentFilterKind, Unit> function1 = contentFilterComponent.onFilterButtonClicked;
        if (function1 != null) {
            function1.invoke(ContentFilterKind.CATEGORY);
        }
    }

    private final void resetFilters() {
        SpeakFilterComponentBinding speakFilterComponentBinding = this.binding;
        ImageButton removeFiltersButton = speakFilterComponentBinding.removeFiltersButton;
        Intrinsics.checkNotNullExpressionValue(removeFiltersButton, "removeFiltersButton");
        removeFiltersButton.setVisibility(8);
        ImageView levelChevron = speakFilterComponentBinding.levelChevron;
        Intrinsics.checkNotNullExpressionValue(levelChevron, "levelChevron");
        levelChevron.setVisibility(0);
        ImageView levelImage = speakFilterComponentBinding.levelImage;
        Intrinsics.checkNotNullExpressionValue(levelImage, "levelImage");
        levelImage.setVisibility(8);
        speakFilterComponentBinding.levelImage.setImageResource(R.color.transparent);
        LinearLayout linearLayout = speakFilterComponentBinding.levelButton;
        BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setBackground(backgroundFactory.listItemNormal(context, 16.0f, 1.0f));
        speakFilterComponentBinding.levelText.setText(R.string.screen_speak_filter_all_levels);
        ImageView categoryChevron = speakFilterComponentBinding.categoryChevron;
        Intrinsics.checkNotNullExpressionValue(categoryChevron, "categoryChevron");
        categoryChevron.setVisibility(0);
        ImageView categoryImage = speakFilterComponentBinding.categoryImage;
        Intrinsics.checkNotNullExpressionValue(categoryImage, "categoryImage");
        categoryImage.setVisibility(8);
        speakFilterComponentBinding.categoryImage.setImageResource(R.color.transparent);
        LinearLayout linearLayout2 = speakFilterComponentBinding.categoryButton;
        BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        linearLayout2.setBackground(backgroundFactory2.listItemNormal(context2, 16.0f, 1.0f));
        speakFilterComponentBinding.categoryText.setText(R.string.screen_speak_filter_all_categories);
    }

    public final void setFilter(ContentFilter contentFilter) {
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        SpeakFilterComponentBinding speakFilterComponentBinding = this.binding;
        ImageButton removeFiltersButton = speakFilterComponentBinding.removeFiltersButton;
        Intrinsics.checkNotNullExpressionValue(removeFiltersButton, "removeFiltersButton");
        removeFiltersButton.setVisibility(0);
        int i = WhenMappings.$EnumSwitchMapping$0[contentFilter.getKind().ordinal()];
        if (i == 1) {
            ImageView levelChevron = speakFilterComponentBinding.levelChevron;
            Intrinsics.checkNotNullExpressionValue(levelChevron, "levelChevron");
            levelChevron.setVisibility(8);
            ImageView levelImage = speakFilterComponentBinding.levelImage;
            Intrinsics.checkNotNullExpressionValue(levelImage, "levelImage");
            levelImage.setVisibility(0);
            speakFilterComponentBinding.levelImage.setImageResource(contentFilter.getImageResId());
            LinearLayout linearLayout = speakFilterComponentBinding.levelButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.setBackground(backgroundFactory.listItemSelected(context, 16.0f, 1.0f));
            speakFilterComponentBinding.levelText.setText(contentFilter.getTitleResId());
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ImageView categoryChevron = speakFilterComponentBinding.categoryChevron;
        Intrinsics.checkNotNullExpressionValue(categoryChevron, "categoryChevron");
        categoryChevron.setVisibility(8);
        ImageView categoryImage = speakFilterComponentBinding.categoryImage;
        Intrinsics.checkNotNullExpressionValue(categoryImage, "categoryImage");
        categoryImage.setVisibility(0);
        ImageView categoryImage2 = speakFilterComponentBinding.categoryImage;
        Intrinsics.checkNotNullExpressionValue(categoryImage2, "categoryImage");
        DownloadImageTask.execute$default(new DownloadImageTask(categoryImage2), contentFilter.getImageUrl(), null, 2, null);
        LinearLayout linearLayout2 = speakFilterComponentBinding.categoryButton;
        BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        linearLayout2.setBackground(backgroundFactory2.listItemSelected(context2, 16.0f, 1.0f));
        speakFilterComponentBinding.categoryText.setText(contentFilter.getTitleText());
    }

    public final void setOnRemoveButtonClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRemoveButtonClicked = listener;
    }

    public final void setOnFilterButtonClickListener(Function1<? super ContentFilterKind, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onFilterButtonClicked = listener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(e);
    }
}

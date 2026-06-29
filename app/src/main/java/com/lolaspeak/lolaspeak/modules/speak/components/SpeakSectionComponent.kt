package com.lolaspeak.lolaspeak.modules.speak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.SpeakSectionComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakSectionComponent.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0018\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017J\u0014\u0010\u001a\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001a\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/components/SpeakSectionComponent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakSectionComponentBinding;", "speakListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter;", "onAllClickListener", "Lkotlin/Function0;", "", "onItemClickListener", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "speakPracticeType", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "speakListItems", "", "setItems", "items", "setOnAllClickListener", "listener", "setOnItemClickListener", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakSectionComponent extends FrameLayout {
    private final SpeakSectionComponentBinding binding;
    private Function0<Unit> onAllClickListener;
    private Function1<? super SpeakListItem, Unit> onItemClickListener;
    private final SpeakListItemAdapter speakListItemAdapter;
    private List<SpeakListItem> speakListItems;
    private SpeakPracticeType speakPracticeType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpeakSectionComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpeakSectionComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeakSectionComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final SpeakSectionComponentBinding inflate = SpeakSectionComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.speakPracticeType = SpeakPracticeType.FREE_SPEAKING;
        this.speakListItems = CollectionsKt.emptyList();
        int[] SpeakSectionComponent = R.styleable.SpeakSectionComponent;
        Intrinsics.checkNotNullExpressionValue(SpeakSectionComponent, "SpeakSectionComponent");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SpeakSectionComponent, i, 0);
        int i2 = R.styleable.SpeakSectionComponent_speakPracticeType;
        SpeakPracticeType speakPracticeType = SpeakPracticeType.FREE_SPEAKING;
        int i3 = obtainStyledAttributes.getInt(i2, -1);
        this.speakPracticeType = i3 >= 0 ? SpeakPracticeType.values()[i3] : speakPracticeType;
        obtainStyledAttributes.recycle();
        inflate.iconImage.setImageResource(this.speakPracticeType.getIconRes());
        inflate.titleLabel.setText(this.speakPracticeType.getTitleRes());
        inflate.allButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(context, 16.0f, 1.0f));
        inflate.allButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakSectionComponent.lambda$1$0(SpeakSectionComponentBinding.this, this, view);
            }
        });
        inflate.itemsRecyclerView.setItemAnimator(null);
        inflate.itemsRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        inflate.itemsRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 16.0f), false, 5, null));
        SpeakListItemAdapter speakListItemAdapter = new SpeakListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeakSectionComponent.lambda$1$1(SpeakSectionComponentBinding.this, this, (SpeakListItem) obj);
            }
        });
        this.speakListItemAdapter = speakListItemAdapter;
        inflate.itemsRecyclerView.setAdapter(speakListItemAdapter);
    }

    public /* synthetic */ SpeakSectionComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    static final void lambda$1$0(SpeakSectionComponentBinding speakSectionComponentBinding, SpeakSectionComponent speakSectionComponent, View view) {
        TextView allButton = speakSectionComponentBinding.allButton;
        Intrinsics.checkNotNullExpressionValue(allButton, "allButton");
        ViewExtKt.performHapticFeedback(allButton);
        Function0<Unit> function0 = speakSectionComponent.onAllClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    static final Unit lambda$1$1(SpeakSectionComponentBinding speakSectionComponentBinding, SpeakSectionComponent speakSectionComponent, SpeakListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView itemsRecyclerView = speakSectionComponentBinding.itemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(itemsRecyclerView, "itemsRecyclerView");
        ViewExtKt.performHapticFeedback(itemsRecyclerView);
        Function1<? super SpeakListItem, Unit> function1 = speakSectionComponent.onItemClickListener;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public final void setItems(List<SpeakListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (Intrinsics.areEqual(this.speakListItems, items)) {
            return;
        }
        this.speakListItems = items;
        this.speakListItemAdapter.submitList(items, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SpeakSectionComponent.setItems$lambda$0(SpeakSectionComponent.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$0(final SpeakSectionComponent speakSectionComponent) {
        speakSectionComponent.binding.itemsRecyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SpeakSectionComponent.setItems$lambda$0$0(SpeakSectionComponent.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$0$0(SpeakSectionComponent speakSectionComponent) {
        speakSectionComponent.binding.itemsRecyclerView.smoothScrollToPosition(0);
    }

    public final void setOnAllClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAllClickListener = listener;
    }

    public final void setOnItemClickListener(Function1<? super SpeakListItem, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }
}

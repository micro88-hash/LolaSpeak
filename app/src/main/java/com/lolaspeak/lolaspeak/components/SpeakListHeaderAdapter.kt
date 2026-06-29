package com.lolaspeak.lolaspeak.components;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter;
import com.lolaspeak.lolaspeak.databinding.SpeakListHeaderBinding;
import com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakListHeaderAdapter.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB;\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/SpeakListHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCloseClickListener", "Lkotlin/Function0;", "", "onRemoveFilterClickListener", "onFilterButtonClickListener", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "practiceKind", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "isFilterVisible", "", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "setData", "setFilter", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "ViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SpeakListHeaderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private ContentFilter contentFilter;
    private boolean isFilterVisible;
    private final Function0<Unit> onCloseClickListener;
    private final Function1<ContentFilterKind, Unit> onFilterButtonClickListener;
    private final Function0<Unit> onRemoveFilterClickListener;
    private SpeakPracticeType practiceKind;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpeakListHeaderAdapter(Function0<Unit> onCloseClickListener, Function0<Unit> onRemoveFilterClickListener, Function1<? super ContentFilterKind, Unit> onFilterButtonClickListener) {
        Intrinsics.checkNotNullParameter(onCloseClickListener, "onCloseClickListener");
        Intrinsics.checkNotNullParameter(onRemoveFilterClickListener, "onRemoveFilterClickListener");
        Intrinsics.checkNotNullParameter(onFilterButtonClickListener, "onFilterButtonClickListener");
        this.onCloseClickListener = onCloseClickListener;
        this.onRemoveFilterClickListener = onRemoveFilterClickListener;
        this.onFilterButtonClickListener = onFilterButtonClickListener;
    }

    public /* synthetic */ SpeakListHeaderAdapter(Function0 function0, Function0 function02, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? new Function0() { // from class: com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function02, (i & 4) != 0 ? new Function1() { // from class: com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$1;
                _init_$lambda$1 = SpeakListHeaderAdapter._init_$lambda$1((ContentFilterKind) obj);
                return _init_$lambda$1;
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(ContentFilterKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void setData(SpeakPracticeType practiceKind, boolean isFilterVisible) {
        Intrinsics.checkNotNullParameter(practiceKind, "practiceKind");
        this.practiceKind = practiceKind;
        this.isFilterVisible = isFilterVisible;
        notifyItemChanged(0);
    }

    public final void setFilter(ContentFilter contentFilter) {
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        this.contentFilter = contentFilter;
        notifyItemChanged(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SpeakListHeaderBinding inflate = SpeakListHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((ViewHolder) holder).bind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpeakListHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/SpeakListHeaderAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakListHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/components/SpeakListHeaderAdapter;Lcom/lolaspeak/lolaspeak/databinding/SpeakListHeaderBinding;)V", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final SpeakListHeaderBinding binding;
        final /* synthetic */ SpeakListHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final SpeakListHeaderAdapter speakListHeaderAdapter, SpeakListHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = speakListHeaderAdapter;
            this.binding = binding;
            binding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SpeakListHeaderAdapter.ViewHolder._init_$lambda$0(SpeakListHeaderAdapter.this, view);
                }
            });
            binding.contentFilterComponent.setOnFilterButtonClickListener(new Function1() { // from class: com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit _init_$lambda$1;
                    _init_$lambda$1 = SpeakListHeaderAdapter.ViewHolder._init_$lambda$1(SpeakListHeaderAdapter.this, (ContentFilterKind) obj);
                    return _init_$lambda$1;
                }
            });
            binding.contentFilterComponent.setOnRemoveButtonClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter$ViewHolder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit _init_$lambda$2;
                    _init_$lambda$2 = SpeakListHeaderAdapter.ViewHolder._init_$lambda$2(SpeakListHeaderAdapter.this);
                    return _init_$lambda$2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(SpeakListHeaderAdapter speakListHeaderAdapter, View view) {
            speakListHeaderAdapter.onCloseClickListener.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(SpeakListHeaderAdapter speakListHeaderAdapter, ContentFilterKind it) {
            Intrinsics.checkNotNullParameter(it, "it");
            speakListHeaderAdapter.onFilterButtonClickListener.invoke(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(SpeakListHeaderAdapter speakListHeaderAdapter) {
            speakListHeaderAdapter.contentFilter = null;
            speakListHeaderAdapter.onRemoveFilterClickListener.invoke();
            return Unit.INSTANCE;
        }

        public final void bind() {
            SpeakListHeaderBinding speakListHeaderBinding = this.binding;
            SpeakListHeaderAdapter speakListHeaderAdapter = this.this$0;
            if (speakListHeaderAdapter.practiceKind != null) {
                speakListHeaderBinding.iconImage.setVisibility(0);
                ImageView imageView = speakListHeaderBinding.iconImage;
                SpeakPracticeType speakPracticeType = speakListHeaderAdapter.practiceKind;
                Intrinsics.checkNotNull(speakPracticeType);
                imageView.setImageResource(speakPracticeType.getIconRes());
                TextView textView = speakListHeaderBinding.titleLabel;
                SpeakPracticeType speakPracticeType2 = speakListHeaderAdapter.practiceKind;
                Intrinsics.checkNotNull(speakPracticeType2);
                textView.setText(speakPracticeType2.getTitleRes());
            } else {
                speakListHeaderBinding.iconImage.setVisibility(8);
                speakListHeaderBinding.titleLabel.setText("");
            }
            speakListHeaderBinding.contentFilterComponent.setVisibility(speakListHeaderAdapter.isFilterVisible ? 0 : 8);
            if (speakListHeaderAdapter.contentFilter != null) {
                ContentFilterComponent contentFilterComponent = speakListHeaderBinding.contentFilterComponent;
                ContentFilter contentFilter = speakListHeaderAdapter.contentFilter;
                Intrinsics.checkNotNull(contentFilter);
                contentFilterComponent.setFilter(contentFilter);
            }
        }
    }
}

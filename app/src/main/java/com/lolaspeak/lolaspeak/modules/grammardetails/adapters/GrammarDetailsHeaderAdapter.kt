package com.lolaspeak.lolaspeak.modules.grammardetails.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.GrammarDetailsHeaderBinding;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsHeaderAdapter;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsHeaderAdapter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dBi\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u001c\u0010\u0019\u001a\u00020\u00112\n\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsHeaderAdapter$HeaderViewHolder;", "titleRes", "", "originalText", "", "recognizedText", "correctedText", "incorrectMeaning", "", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "onCloseClicked", "Lkotlin/Function0;", "", "onFavoritesClicked", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "HeaderViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsHeaderAdapter extends RecyclerView.Adapter<HeaderViewHolder> {
    private final String correctedText;
    private final List<WordIndex> improvedIndices;
    private final boolean incorrectMeaning;
    private final List<WordIndex> mistakeIndices;
    private final Function0<Unit> onCloseClicked;
    private final Function0<Unit> onFavoritesClicked;
    private final String originalText;
    private final String recognizedText;
    private final int titleRes;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public GrammarDetailsHeaderAdapter(int i, String originalText, String recognizedText, String correctedText, boolean z, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, Function0<Unit> onCloseClicked, Function0<Unit> onFavoritesClicked) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        Intrinsics.checkNotNullParameter(onFavoritesClicked, "onFavoritesClicked");
        this.titleRes = i;
        this.originalText = originalText;
        this.recognizedText = recognizedText;
        this.correctedText = correctedText;
        this.incorrectMeaning = z;
        this.mistakeIndices = mistakeIndices;
        this.improvedIndices = improvedIndices;
        this.onCloseClicked = onCloseClicked;
        this.onFavoritesClicked = onFavoritesClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HeaderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarDetailsHeaderBinding inflate = GrammarDetailsHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new HeaderViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HeaderViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind();
    }

    /* compiled from: GrammarDetailsHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsHeaderAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarDetailsHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsHeaderAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarDetailsHeaderBinding;)V", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class HeaderViewHolder extends RecyclerView.ViewHolder {
        private final GrammarDetailsHeaderBinding binding;
        final /* synthetic */ GrammarDetailsHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(final GrammarDetailsHeaderAdapter grammarDetailsHeaderAdapter, GrammarDetailsHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarDetailsHeaderAdapter;
            this.binding = binding;
            binding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsHeaderAdapter$HeaderViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrammarDetailsHeaderAdapter.HeaderViewHolder._init_$lambda$0(GrammarDetailsHeaderAdapter.this, view);
                }
            });
            binding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsHeaderAdapter$HeaderViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrammarDetailsHeaderAdapter.HeaderViewHolder._init_$lambda$1(GrammarDetailsHeaderAdapter.this, view);
                }
            });
            if (this.itemView.getContext() != null) {
                TextView textView = binding.favoritesButton;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(GrammarDetailsHeaderAdapter grammarDetailsHeaderAdapter, View view) {
            grammarDetailsHeaderAdapter.onCloseClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(GrammarDetailsHeaderAdapter grammarDetailsHeaderAdapter, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            grammarDetailsHeaderAdapter.onFavoritesClicked.invoke();
        }

        public final void bind() {
            Context context = this.binding.getRoot().getContext();
            if (context == null) {
                return;
            }
            this.binding.titleLabel.setText(this.this$0.titleRes);
            TextView favoritesButton = this.binding.favoritesButton;
            Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
            favoritesButton.setVisibility(this.this$0.originalText.length() > 0 ? 0 : 8);
            TextView originalTextView = this.binding.originalTextView;
            Intrinsics.checkNotNullExpressionValue(originalTextView, "originalTextView");
            originalTextView.setVisibility(this.this$0.originalText.length() > 0 ? 0 : 8);
            this.binding.originalTextView.setText(this.this$0.originalText);
            if (this.this$0.incorrectMeaning) {
                this.binding.recognizedTextView.setText(this.this$0.recognizedText);
                this.binding.recognizedTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label01));
                this.binding.correctedTextView.setText(this.this$0.correctedText);
                this.binding.correctedTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_green));
                return;
            }
            TextView recognizedTextView = this.binding.recognizedTextView;
            Intrinsics.checkNotNullExpressionValue(recognizedTextView, "recognizedTextView");
            TextViewExtKt.setText(recognizedTextView, this.this$0.recognizedText, this.this$0.mistakeIndices, R.color.warnings_red);
            TextView correctedTextView = this.binding.correctedTextView;
            Intrinsics.checkNotNullExpressionValue(correctedTextView, "correctedTextView");
            TextViewExtKt.setText(correctedTextView, this.this$0.correctedText, this.this$0.improvedIndices, R.color.warnings_green);
        }
    }
}

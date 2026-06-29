package com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingTopicHeaderBinding;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryHeaderAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryHeaderAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\u0005J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCloseClickListener", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "imageUrl", "", "titleText", "isMyItems", "", "setData", "image", "text", "setIsMyItems", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "ViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryHeaderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private String imageUrl;
    private boolean isMyItems;
    private final Function0<Unit> onCloseClickListener;
    private String titleText;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public FreeSpeakingCategoryHeaderAdapter(Function0<Unit> onCloseClickListener) {
        Intrinsics.checkNotNullParameter(onCloseClickListener, "onCloseClickListener");
        this.onCloseClickListener = onCloseClickListener;
        this.imageUrl = "";
        this.titleText = "";
    }

    public final void setData(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        this.imageUrl = image;
        this.titleText = text;
        this.isMyItems = false;
        notifyItemChanged(0);
    }

    public final void setIsMyItems() {
        this.imageUrl = "";
        this.titleText = "";
        this.isMyItems = true;
        notifyItemChanged(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FreeSpeakingTopicHeaderBinding inflate = FreeSpeakingTopicHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((ViewHolder) holder).bind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingCategoryHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryHeaderAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingTopicHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryHeaderAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingTopicHeaderBinding;)V", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingTopicHeaderBinding binding;
        final /* synthetic */ FreeSpeakingCategoryHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter, FreeSpeakingTopicHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingCategoryHeaderAdapter;
            this.binding = binding;
            binding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryHeaderAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreeSpeakingCategoryHeaderAdapter.ViewHolder._init_$lambda$0(FreeSpeakingCategoryHeaderAdapter.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter, View view) {
            freeSpeakingCategoryHeaderAdapter.onCloseClickListener.invoke();
        }

        public final void bind() {
            FreeSpeakingTopicHeaderBinding freeSpeakingTopicHeaderBinding = this.binding;
            FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter = this.this$0;
            if (!freeSpeakingCategoryHeaderAdapter.isMyItems) {
                if (freeSpeakingCategoryHeaderAdapter.imageUrl.length() > 0) {
                    freeSpeakingTopicHeaderBinding.iconImage.setVisibility(0);
                    ImageView iconImage = freeSpeakingTopicHeaderBinding.iconImage;
                    Intrinsics.checkNotNullExpressionValue(iconImage, "iconImage");
                    DownloadImageTask.execute$default(new DownloadImageTask(iconImage), freeSpeakingCategoryHeaderAdapter.imageUrl, null, 2, null);
                } else {
                    freeSpeakingTopicHeaderBinding.iconImage.setVisibility(8);
                }
                freeSpeakingTopicHeaderBinding.titleLabel.setText(freeSpeakingCategoryHeaderAdapter.titleText);
                return;
            }
            freeSpeakingTopicHeaderBinding.iconImage.setVisibility(0);
            freeSpeakingTopicHeaderBinding.iconImage.setImageResource(R.drawable.my_topics_free_speaking_logo);
            freeSpeakingTopicHeaderBinding.titleLabel.setText(R.string.chats_list_my_topics);
        }
    }
}

package com.lolaspeak.lolaspeak.modules.contentfilter.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.ContentFilterItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.contentfilter.adapters.ContentFilterAdapter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/adapters/ContentFilterAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemClickListener", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "ContentFilterViewHolder", "ContentFilterDiffCallback", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterAdapter extends ListAdapter<ContentFilter, RecyclerView.ViewHolder> {
    private final Function1<ContentFilter, Unit> itemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContentFilterAdapter(Function1<? super ContentFilter, Unit> itemClickListener) {
        super(new ContentFilterDiffCallback());
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.itemClickListener = itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ContentFilterItemBinding inflate = ContentFilterItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ContentFilterViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ContentFilter item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ContentFilterViewHolder) holder).bind(item);
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getCurrentList().size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContentFilterAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/adapters/ContentFilterAdapter$ContentFilterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ContentFilterItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/contentfilter/adapters/ContentFilterAdapter;Lcom/lolaspeak/lolaspeak/databinding/ContentFilterItemBinding;)V", "bind", "", "data", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ContentFilterViewHolder extends RecyclerView.ViewHolder {
        private final ContentFilterItemBinding binding;
        final /* synthetic */ ContentFilterAdapter this$0;

        /* compiled from: ContentFilterAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentFilterViewHolder(ContentFilterAdapter contentFilterAdapter, ContentFilterItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = contentFilterAdapter;
            this.binding = binding;
            View view = this.itemView;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        }

        public final void bind(final ContentFilter data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int dip2px = UIHelper.dip2px(context, 32.0f);
            int dip2px2 = UIHelper.dip2px(context, 40.0f);
            ContentFilterItemBinding contentFilterItemBinding = this.binding;
            final ContentFilterAdapter contentFilterAdapter = this.this$0;
            contentFilterItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.contentfilter.adapters.ContentFilterAdapter$ContentFilterViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ContentFilterAdapter.ContentFilterViewHolder.bind$lambda$0$0(ContentFilterAdapter.this, data, view);
                }
            });
            int i = WhenMappings.$EnumSwitchMapping$0[data.getKind().ordinal()];
            if (i == 1) {
                ImageView filterImage = contentFilterItemBinding.filterImage;
                Intrinsics.checkNotNullExpressionValue(filterImage, "filterImage");
                ImageView imageView = filterImage;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = dip2px2;
                    layoutParams.height = dip2px2;
                    imageView.setLayoutParams(layoutParams);
                    contentFilterItemBinding.filterImage.setImageResource(data.getImageResId());
                    contentFilterItemBinding.filterText.setText(data.getTitleResId());
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ImageView filterImage2 = contentFilterItemBinding.filterImage;
            Intrinsics.checkNotNullExpressionValue(filterImage2, "filterImage");
            ImageView imageView2 = filterImage2;
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = dip2px;
                layoutParams2.height = dip2px;
                imageView2.setLayoutParams(layoutParams2);
                ImageView filterImage3 = contentFilterItemBinding.filterImage;
                Intrinsics.checkNotNullExpressionValue(filterImage3, "filterImage");
                DownloadImageTask.execute$default(new DownloadImageTask(filterImage3), data.getImageUrl(), null, 2, null);
                contentFilterItemBinding.filterText.setText(data.getTitleText());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(ContentFilterAdapter contentFilterAdapter, ContentFilter contentFilter, View view) {
            contentFilterAdapter.itemClickListener.invoke(contentFilter);
        }
    }

    /* compiled from: ContentFilterAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/adapters/ContentFilterAdapter$ContentFilterDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ContentFilterDiffCallback extends DiffUtil.ItemCallback<ContentFilter> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(ContentFilter oldItem, ContentFilter newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(ContentFilter oldItem, ContentFilter newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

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


    public static final /* synthetic */ class WhenMappings1 {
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

}

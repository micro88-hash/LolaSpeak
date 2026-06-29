package com.lolaspeak.lolaspeak.modules.readingchats.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.ChatPartnerItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPartnersAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001d\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPartnersAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "ChatPartnerDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPartnersAdapter extends ListAdapter<ChatPartnerItem, RecyclerView.ViewHolder> {
    private final Function1<ChatPartnerItem, Unit> onItemClicked;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatPartnersAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ChatPartnersAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = ChatPartnersAdapter._init_$lambda$0((ChatPartnerItem) obj);
                return _init_$lambda$0;
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ChatPartnerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatPartnersAdapter(Function1<? super ChatPartnerItem, Unit> onItemClicked) {
        super(new ChatPartnerDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ChatPartnerItemBinding inflate = ChatPartnerItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChatPartnerItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ChatPartnersAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPartnersAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatPartnerItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPartnersAdapter;Lcom/lolaspeak/lolaspeak/databinding/ChatPartnerItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final ChatPartnerItemBinding binding;
        final /* synthetic */ ChatPartnersAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChatPartnersAdapter chatPartnersAdapter, ChatPartnerItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = chatPartnersAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = binding.bottomLine;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(backgroundFactory.segmentedProgressCurrent(context, 3.0f, 1.0f));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ChatPartnersAdapter chatPartnersAdapter, ChatPartnerItem chatPartnerItem, View view) {
            chatPartnersAdapter.onItemClicked.invoke(chatPartnerItem);
        }

        public final void bind(final ChatPartnerItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final ChatPartnersAdapter chatPartnersAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ChatPartnersAdapter.ViewHolder.bind$lambda$0(ChatPartnersAdapter.this, item, view2);
                }
            });
            ChatPartnerItemBinding chatPartnerItemBinding = this.binding;
            if (item.getSelected()) {
                chatPartnerItemBinding.partnerLogoGradient.setVisibility(0);
                chatPartnerItemBinding.bottomLine.setVisibility(0);
            } else {
                chatPartnerItemBinding.partnerLogoGradient.setVisibility(4);
                chatPartnerItemBinding.bottomLine.setVisibility(8);
            }
            ImageView logoView = chatPartnerItemBinding.logoView;
            Intrinsics.checkNotNullExpressionValue(logoView, "logoView");
            DownloadImageTask.execute$default(new DownloadImageTask(logoView), item.getCover(), false, null, 4, null);
            chatPartnerItemBinding.partnerNameView.setText(item.getName());
            chatPartnerItemBinding.partnerDescriptionView.setText(item.getDescription());
            chatPartnerItemBinding.progressView.setVisibility(item.getStarted() ? 0 : 8);
            chatPartnerItemBinding.progressView.setDashCount(item.getChats().size());
            chatPartnerItemBinding.progressView.setProgress(item.getCompletedChatsCount());
        }
    }

    /* compiled from: ChatPartnersAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPartnersAdapter$ChatPartnerDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ChatPartnerDiffCallBack extends DiffUtil.ItemCallback<ChatPartnerItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(ChatPartnerItem oldItem, ChatPartnerItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(ChatPartnerItem oldItem, ChatPartnerItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}

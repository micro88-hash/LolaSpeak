package com.lolaspeak.lolaspeak.modules.readingchats.adapters;

import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.ChatPreviewItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPreviewAdapter;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: ChatPreviewAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001bB@\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\u0014\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u001c\u0010\u0018\u001a\u00020\u000e2\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPreviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPreviewAdapter$ViewHolder;", "data", "", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "currentDifficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "onClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "<init>", "(Ljava/util/List;Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;Lkotlin/jvm/functions/Function1;)V", "setCurrentDifficulty", "difficulty", "update", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "ViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPreviewAdapter extends RecyclerView.Adapter<ViewHolder> {
    private ChatDifficulty currentDifficulty;
    private List<ChatPreviewItem> data;
    private final Function1<Integer, Unit> onClick;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatPreviewAdapter(List<ChatPreviewItem> data, ChatDifficulty currentDifficulty, Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(currentDifficulty, "currentDifficulty");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.data = data;
        this.currentDifficulty = currentDifficulty;
        this.onClick = onClick;
    }

    public final void setCurrentDifficulty(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        this.currentDifficulty = difficulty;
        notifyItemRangeChanged(0, this.data.size());
    }

    public final void update(List<ChatPreviewItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        notifyItemRangeChanged(0, data.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ChatPreviewItemBinding inflate = ChatPreviewItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChatPreviewItem chatPreviewItem = (ChatPreviewItem) CollectionsKt.getOrNull(this.data, position);
        if (chatPreviewItem != null) {
            holder.bind(chatPreviewItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    /* compiled from: ChatPreviewAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPreviewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/media3/common/Player$Listener;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatPreviewItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPreviewAdapter;Lcom/lolaspeak/lolaspeak/databinding/ChatPreviewItemBinding;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "bind", "", "playVideo", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "hideTextureView", "onIsPlayingChanged", "isPlaying", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder implements Player.Listener {
        private final ChatPreviewItemBinding binding;
        private ChatPreviewItem item;
        final /* synthetic */ ChatPreviewAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChatPreviewAdapter chatPreviewAdapter, ChatPreviewItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = chatPreviewAdapter;
            this.binding = binding;
        }

        public final void bind(ChatPreviewItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            ChatPreviewItemBinding chatPreviewItemBinding = this.binding;
            final ChatPreviewAdapter chatPreviewAdapter = this.this$0;
            chatPreviewItemBinding.chatPreviewLogoContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPreviewAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatPreviewAdapter.ViewHolder.bind$lambda$0$0(ChatPreviewAdapter.this, this, view);
                }
            });
            ImageView chatPreviewLogo = chatPreviewItemBinding.chatPreviewLogo;
            Intrinsics.checkNotNullExpressionValue(chatPreviewLogo, "chatPreviewLogo");
            DownloadImageTask.execute$default(new DownloadImageTask(chatPreviewLogo), item.getPreviewFirstFrame(), null, 2, null);
            chatPreviewItemBinding.chatPreviewTitle.setText(item.getTitle());
            if (item.getIsStarted(chatPreviewAdapter.currentDifficulty)) {
                int roundToInt = MathKt.roundToInt(item.getQuality(chatPreviewAdapter.currentDifficulty));
                TextView textView = chatPreviewItemBinding.chatPreviewProgress;
                Resources resources = this.itemView.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                textView.setText((ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(roundToInt) : new StringBuilder().append(roundToInt).append("%")).toString());
            } else {
                chatPreviewItemBinding.chatPreviewProgress.setText("");
            }
            if (item.getIsCompleted(chatPreviewAdapter.currentDifficulty)) {
                chatPreviewItemBinding.completedTick.setVisibility(0);
                chatPreviewItemBinding.chatPreviewProgress.setVisibility(0);
            } else {
                chatPreviewItemBinding.completedTick.setVisibility(4);
                chatPreviewItemBinding.chatPreviewProgress.setVisibility(4);
            }
            if (item.getAvailable()) {
                chatPreviewItemBinding.itemLock.setVisibility(4);
            } else {
                chatPreviewItemBinding.itemLock.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(ChatPreviewAdapter chatPreviewAdapter, ViewHolder viewHolder, View view) {
            chatPreviewAdapter.onClick.invoke(Integer.valueOf(viewHolder.getBindingAdapterPosition()));
        }

        public final void playVideo(ExoPlayer player) {
            ChatPreviewItem chatPreviewItem = this.item;
            if (chatPreviewItem != null) {
                if (player != null) {
                    player.addListener(this);
                }
                if (player != null) {
                    player.setVideoTextureView(this.binding.chatPreviewVideoTexture);
                }
                if (player != null) {
                    player.setMediaItem(MediaItem.fromUri(Uri.parse(chatPreviewItem.getPreview())));
                }
                if (player != null) {
                    player.prepare();
                }
                if (player != null) {
                    player.play();
                }
            }
        }

        public final void hideTextureView(ExoPlayer player) {
            if (player != null) {
                player.removeListener(this);
            }
            this.binding.chatPreviewVideoTexture.setVisibility(8);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onIsPlayingChanged(boolean isPlaying) {
            if (isPlaying) {
                this.binding.chatPreviewVideoTexture.setVisibility(0);
            }
        }
    }
}

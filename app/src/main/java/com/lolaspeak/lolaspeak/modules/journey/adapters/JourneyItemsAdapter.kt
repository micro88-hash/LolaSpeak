package com.lolaspeak.lolaspeak.modules.journey.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.share.internal.ShareConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.JourneyLargeItemViewBinding;
import com.lolaspeak.lolaspeak.databinding.JourneyNormalItemViewBinding;
import com.lolaspeak.lolaspeak.databinding.JourneyUnitNewViewBinding;
import com.lolaspeak.lolaspeak.databinding.JourneyUnitViewBinding;
import com.lolaspeak.lolaspeak.extensions.DateExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyItemsAdapter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0006\u001d\u001e\u001f !\"B3\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "onItemClick", "Lkotlin/Function1;", "", "onFilterClick", "Lkotlin/Function0;", "<init>", "(Landroidx/media3/exoplayer/ExoPlayer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", "position", "onBindViewHolder", "holder", "onViewRecycled", "playCoverVideo", "textureView", "Landroid/view/TextureView;", "MEDIA_URI", "Landroid/net/Uri;", "stopCoverVideo", "JourneyUnitViewHolder", "JourneyNewUnitViewHolder", "JourneyNormalItemViewHolder", "JourneyLargeItemViewHolder", "JourneyItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyItemsAdapter extends ListAdapter<JourneyItem, RecyclerView.ViewHolder> {
    private static final int TYPE_LARGE_ITEM = 3;
    private static final int TYPE_NORMAL_ITEM = 2;
    private static final int TYPE_UNIT = 0;
    private static final int TYPE_UNIT_NEW = 1;
    private final Function0<Unit> onFilterClick;
    private final Function1<JourneyItem, Unit> onItemClick;
    private final ExoPlayer player;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JourneyItemsAdapter(ExoPlayer exoPlayer, Function1<? super JourneyItem, Unit> onItemClick, Function0<Unit> onFilterClick) {
        super(new JourneyItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onFilterClick, "onFilterClick");
        this.player = exoPlayer;
        this.onItemClick = onItemClick;
        this.onFilterClick = onFilterClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            JourneyUnitViewBinding inflate = JourneyUnitViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new JourneyUnitViewHolder(this, inflate);
        }
        if (viewType == 1) {
            JourneyUnitNewViewBinding inflate2 = JourneyUnitNewViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new JourneyNewUnitViewHolder(this, inflate2);
        }
        if (viewType == 3) {
            JourneyLargeItemViewBinding inflate3 = JourneyLargeItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new JourneyLargeItemViewHolder(this, inflate3);
        }
        JourneyNormalItemViewBinding inflate4 = JourneyNormalItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
        return new JourneyNormalItemViewHolder(this, inflate4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        JourneyItem journeyItem = getCurrentList().get(position);
        if (journeyItem.getType() == JourneyItemType.UNIT) {
            return 0;
        }
        if (journeyItem.getType() == JourneyItemType.UNIT_NEW) {
            return 1;
        }
        if (journeyItem.getState() == JourneyItemState.CURRENT || journeyItem.getState() == JourneyItemState.LOCKED) {
            return ((journeyItem.getLargePreviewVideo().length() > 0 && journeyItem.getLargePreviewImage().length() > 0) || journeyItem.getType() == JourneyItemType.PHRASES || journeyItem.getType() == JourneyItemType.FREE_SPEAKING || journeyItem.getType() == JourneyItemType.WORDS || journeyItem.getType() == JourneyItemType.WORDS_IN_PROGRESS) ? 3 : 2;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        JourneyItem item = getItem(position);
        if (holder instanceof JourneyUnitViewHolder) {
            Intrinsics.checkNotNull(item);
            ((JourneyUnitViewHolder) holder).bind(item);
            return;
        }
        if (holder instanceof JourneyNewUnitViewHolder) {
            Intrinsics.checkNotNull(item);
            ((JourneyNewUnitViewHolder) holder).bind(item);
        } else if (holder instanceof JourneyNormalItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((JourneyNormalItemViewHolder) holder).bind(item);
        } else if (holder instanceof JourneyLargeItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((JourneyLargeItemViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof JourneyLargeItemViewHolder) {
            ((JourneyLargeItemViewHolder) holder).stopLockedContentTimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playCoverVideo(TextureView textureView, Uri uri) {
        stopCoverVideo();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setVideoTextureView(textureView);
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.setMediaItem(MediaItem.fromUri(uri));
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.prepare();
        }
        ExoPlayer exoPlayer4 = this.player;
        if (exoPlayer4 != null) {
            exoPlayer4.play();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopCoverVideo() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
    }

    /* compiled from: JourneyItemsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter$JourneyUnitViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneyUnitViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneyUnitViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class JourneyUnitViewHolder extends RecyclerView.ViewHolder {
        private final JourneyUnitViewBinding binding;
        final /* synthetic */ JourneyItemsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JourneyUnitViewHolder(JourneyItemsAdapter journeyItemsAdapter, JourneyUnitViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeyItemsAdapter;
            this.binding = binding;
        }

        public final void bind(JourneyItem item) {
            int dip2px;
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            JourneyUnitViewBinding journeyUnitViewBinding = this.binding;
            if (item.getUnitNumber() == 1 && item.getSectionNumber() == 1) {
                journeyUnitViewBinding.lineView.setVisibility(8);
                journeyUnitViewBinding.trailImageView.setVisibility(8);
            } else {
                journeyUnitViewBinding.lineView.setVisibility(0);
                ImageView lineView = journeyUnitViewBinding.lineView;
                Intrinsics.checkNotNullExpressionValue(lineView, "lineView");
                ImageView imageView = lineView;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    if (item.getTrailType() == JourneyItemTrailType.TO_RIGHT) {
                        dip2px = UIHelper.dip2px(context, 65.0f);
                    } else {
                        dip2px = UIHelper.dip2px(context, 88.0f);
                    }
                    layoutParams.height = dip2px;
                    imageView.setLayoutParams(layoutParams);
                    journeyUnitViewBinding.trailImageView.setVisibility(item.getTrailType() == JourneyItemTrailType.TO_RIGHT ? 0 : 8);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            journeyUnitViewBinding.unitTextView.setText("Unit " + item.getUnitNumber());
            journeyUnitViewBinding.unitTextView.setTextColor(context.getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(item.getSectionNumber())));
            if (item.getState() == JourneyItemState.FUTURE) {
                journeyUnitViewBinding.lineView.setImageResource(R.drawable.journey_unit_line_locked);
            } else {
                journeyUnitViewBinding.lineView.setImageResource(R.drawable.journey_unit_line_available);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JourneyItemsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter$JourneyNewUnitViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneyUnitNewViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneyUnitNewViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class JourneyNewUnitViewHolder extends RecyclerView.ViewHolder {
        private final JourneyUnitNewViewBinding binding;
        final /* synthetic */ JourneyItemsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JourneyNewUnitViewHolder(JourneyItemsAdapter journeyItemsAdapter, JourneyUnitNewViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeyItemsAdapter;
            this.binding = binding;
        }

        public final void bind(JourneyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            JourneyUnitNewViewBinding journeyUnitNewViewBinding = this.binding;
            final JourneyItemsAdapter journeyItemsAdapter = this.this$0;
            if (item.getUnitNumber() == 1) {
                journeyUnitNewViewBinding.topLineView.setVisibility(8);
            } else {
                journeyUnitNewViewBinding.topLineView.setVisibility(0);
            }
            journeyUnitNewViewBinding.unitNumberTextView.setText(String.valueOf(item.getUnitNumber()));
            journeyUnitNewViewBinding.unitNameTextView.setText(item.getUnitName());
            if (item.getState() == JourneyItemState.FUTURE) {
                journeyUnitNewViewBinding.trailImageView.setImageResource(R.drawable.journey_item_line_locked);
                journeyUnitNewViewBinding.topLineView.setImageResource(R.drawable.journey_item_line_locked);
                journeyUnitNewViewBinding.bottomLineView.setImageResource(R.drawable.journey_item_line_locked);
                journeyUnitNewViewBinding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label04));
                journeyUnitNewViewBinding.unitNumberTextView.setBackgroundResource(R.drawable.journey_unit_ring_locked);
                journeyUnitNewViewBinding.unitNameTextView.setTextColor(context.getColor(R.color.text_label04));
            } else {
                if (item.getTrailType() == JourneyItemTrailType.TO_RIGHT) {
                    journeyUnitNewViewBinding.trailImageView.setImageResource(R.drawable.journey_item_curve_right_available);
                } else {
                    journeyUnitNewViewBinding.trailImageView.setImageResource(R.drawable.journey_item_line_available);
                }
                journeyUnitNewViewBinding.topLineView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getTopLineResource(item.getSectionNumber()));
                journeyUnitNewViewBinding.bottomLineView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getBottomLineResource(item.getSectionNumber()));
                journeyUnitNewViewBinding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label01));
                journeyUnitNewViewBinding.unitNumberTextView.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getUnitRingResource(item.getSectionNumber()));
                journeyUnitNewViewBinding.unitNameTextView.setTextColor(context.getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(item.getSectionNumber())));
            }
            journeyUnitNewViewBinding.changeFilterButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter$JourneyNewUnitViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyItemsAdapter.JourneyNewUnitViewHolder.bind$lambda$0$0(JourneyItemsAdapter.this, view);
                }
            });
            if (item.getShowChangeFilter()) {
                journeyUnitNewViewBinding.noLessonsTextView.setVisibility(0);
                journeyUnitNewViewBinding.changeFilterButton.setVisibility(0);
                ImageView trailImageView = journeyUnitNewViewBinding.trailImageView;
                Intrinsics.checkNotNullExpressionValue(trailImageView, "trailImageView");
                ImageView imageView = trailImageView;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = UIHelper.dip2px(context, 2.0f);
                    layoutParams.height = UIHelper.dip2px(context, 48.0f);
                    imageView.setLayoutParams(layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                journeyUnitNewViewBinding.noLessonsTextView.setVisibility(8);
                journeyUnitNewViewBinding.changeFilterButton.setVisibility(8);
                ImageView trailImageView2 = journeyUnitNewViewBinding.trailImageView;
                Intrinsics.checkNotNullExpressionValue(trailImageView2, "trailImageView");
                ImageView imageView2 = trailImageView2;
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -2;
                    imageView2.setLayoutParams(layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            if (item.getTrailType() == JourneyItemTrailType.TO_RIGHT) {
                journeyUnitNewViewBinding.trailImageView.setVisibility(8);
            } else {
                journeyUnitNewViewBinding.trailImageView.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(JourneyItemsAdapter journeyItemsAdapter, View view) {
            journeyItemsAdapter.onFilterClick.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JourneyItemsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter$JourneyNormalItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneyNormalItemViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneyNormalItemViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class JourneyNormalItemViewHolder extends RecyclerView.ViewHolder {
        private final JourneyNormalItemViewBinding binding;
        final /* synthetic */ JourneyItemsAdapter this$0;

        /* compiled from: JourneyItemsAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[JourneyItemTrailType.values().length];
                try {
                    iArr[JourneyItemTrailType.STRAIGHT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[JourneyItemTrailType.TO_LEFT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[JourneyItemTrailType.TO_RIGHT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[JourneyItemTrailType.NONE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JourneyNormalItemViewHolder(JourneyItemsAdapter journeyItemsAdapter, JourneyNormalItemViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeyItemsAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(JourneyItemsAdapter journeyItemsAdapter, JourneyItem journeyItem, View view) {
            journeyItemsAdapter.onItemClick.invoke(journeyItem);
        }

        public final void bind(final JourneyItem item) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final JourneyItemsAdapter journeyItemsAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter$JourneyNormalItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    JourneyItemsAdapter.JourneyNormalItemViewHolder.bind$lambda$0(JourneyItemsAdapter.this, item, view2);
                }
            });
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            JourneyNormalItemViewBinding journeyNormalItemViewBinding = this.binding;
            journeyNormalItemViewBinding.trailImageView.setVisibility(item.getTrailType() == JourneyItemTrailType.NONE ? 8 : 0);
            int i3 = WhenMappings.$EnumSwitchMapping$0[item.getTrailType().ordinal()];
            if (i3 == 1) {
                ImageView imageView = journeyNormalItemViewBinding.trailImageView;
                if (item.getState() == JourneyItemState.FUTURE) {
                    i = R.drawable.journey_item_line_locked;
                } else {
                    i = R.drawable.journey_item_line_available;
                }
                imageView.setImageResource(i);
            } else if (i3 == 2) {
                journeyNormalItemViewBinding.trailImageView.setImageResource(R.drawable.journey_item_curve_left);
            } else if (i3 == 3) {
                ImageView imageView2 = journeyNormalItemViewBinding.trailImageView;
                if (item.getState() == JourneyItemState.FUTURE) {
                    i2 = R.drawable.journey_item_curve_right_locked;
                } else {
                    i2 = R.drawable.journey_item_curve_right_available;
                }
                imageView2.setImageResource(i2);
            } else if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            journeyNormalItemViewBinding.typeTextView.setText(item.getType().getTitleTextRes());
            if (item.getState() == JourneyItemState.CURRENT || item.getState() == JourneyItemState.LOCKED) {
                journeyNormalItemViewBinding.itemBorder.setVisibility(0);
                LinearLayout typeContainer = journeyNormalItemViewBinding.typeContainer;
                Intrinsics.checkNotNullExpressionValue(typeContainer, "typeContainer");
                LinearLayout linearLayout = typeContainer;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.setMarginStart(UIHelper.dip2px(context, 16.0f));
                    linearLayout.setLayoutParams(layoutParams2);
                    CardView itemImageContainer = journeyNormalItemViewBinding.itemImageContainer;
                    Intrinsics.checkNotNullExpressionValue(itemImageContainer, "itemImageContainer");
                    CardView cardView = itemImageContainer;
                    ViewGroup.LayoutParams layoutParams3 = cardView.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    ConstraintLayout.LayoutParams layoutParams5 = layoutParams4;
                    layoutParams5.width = UIHelper.dip2px(context, 100.0f);
                    layoutParams5.height = UIHelper.dip2px(context, 100.0f);
                    layoutParams5.setMarginStart(UIHelper.dip2px(context, 48.0f));
                    cardView.setLayoutParams(layoutParams4);
                    journeyNormalItemViewBinding.itemImageContainer.setRadius(UIHelper.dip2px(context, 50.0f));
                    if (item.getState() == JourneyItemState.LOCKED) {
                        journeyNormalItemViewBinding.startButtonLockIcon.setVisibility(0);
                        journeyNormalItemViewBinding.startButtonText.setText(R.string.screen_journey_unlock);
                    } else {
                        journeyNormalItemViewBinding.startButtonLockIcon.setVisibility(8);
                        journeyNormalItemViewBinding.startButtonText.setText(R.string.personalizing_button_start);
                    }
                    journeyNormalItemViewBinding.startButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
                    journeyNormalItemViewBinding.startButton.setVisibility(0);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            } else {
                journeyNormalItemViewBinding.itemBorder.setVisibility(8);
                LinearLayout typeContainer2 = journeyNormalItemViewBinding.typeContainer;
                Intrinsics.checkNotNullExpressionValue(typeContainer2, "typeContainer");
                LinearLayout linearLayout2 = typeContainer2;
                ViewGroup.LayoutParams layoutParams6 = linearLayout2.getLayoutParams();
                if (layoutParams6 != null) {
                    ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
                    layoutParams7.setMarginStart(UIHelper.dip2px(context, 26.0f));
                    linearLayout2.setLayoutParams(layoutParams7);
                    CardView itemImageContainer2 = journeyNormalItemViewBinding.itemImageContainer;
                    Intrinsics.checkNotNullExpressionValue(itemImageContainer2, "itemImageContainer");
                    CardView cardView2 = itemImageContainer2;
                    ViewGroup.LayoutParams layoutParams8 = cardView2.getLayoutParams();
                    if (layoutParams8 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams8;
                    ConstraintLayout.LayoutParams layoutParams10 = layoutParams9;
                    layoutParams10.width = UIHelper.dip2px(context, 64.0f);
                    layoutParams10.height = UIHelper.dip2px(context, 64.0f);
                    layoutParams10.setMarginStart(UIHelper.dip2px(context, 40.0f));
                    cardView2.setLayoutParams(layoutParams9);
                    journeyNormalItemViewBinding.itemImageContainer.setRadius(UIHelper.dip2px(context, 32.0f));
                    journeyNormalItemViewBinding.startButton.setVisibility(8);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            if (item.getState() == JourneyItemState.COMPLETED || item.getState() == JourneyItemState.COMPLETED_LOCKED) {
                journeyNormalItemViewBinding.completedTick.setVisibility(0);
                journeyNormalItemViewBinding.logoBorder.setVisibility(0);
            } else {
                journeyNormalItemViewBinding.completedTick.setVisibility(8);
                journeyNormalItemViewBinding.logoBorder.setVisibility(8);
            }
            journeyNormalItemViewBinding.itemImageView.setImageResource(item.getType().getIcon32Res());
            journeyNormalItemViewBinding.itemImageBackground.setBackgroundResource(item.getType().getBackgroundRes());
            if (item.getState() == JourneyItemState.FUTURE || item.getState() == JourneyItemState.COMPLETED_LOCKED) {
                journeyNormalItemViewBinding.itemImageBackground.setVisibility(8);
                journeyNormalItemViewBinding.itemImageView.setAlpha(0.5f);
                journeyNormalItemViewBinding.typeTextView.setTextColor(context.getColor(R.color.text_label04));
            } else {
                journeyNormalItemViewBinding.itemImageBackground.setVisibility(0);
                journeyNormalItemViewBinding.itemImageView.setAlpha(1.0f);
                journeyNormalItemViewBinding.typeTextView.setTextColor(context.getColor(R.color.text_label01));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JourneyItemsAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter$JourneyLargeItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneyLargeItemViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneyLargeItemViewBinding;)V", "timer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "stopLockedContentTimer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class JourneyLargeItemViewHolder extends RecyclerView.ViewHolder {
        private final JourneyLargeItemViewBinding binding;
        final /* synthetic */ JourneyItemsAdapter this$0;
        private final CountDownTimerHelper timer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JourneyLargeItemViewHolder(JourneyItemsAdapter journeyItemsAdapter, JourneyLargeItemViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeyItemsAdapter;
            this.binding = binding;
            this.timer = new CountDownTimerHelper();
            if (this.itemView.getContext() != null) {
                LinearLayout linearLayout = binding.startButton;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                linearLayout.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(JourneyItemsAdapter journeyItemsAdapter, JourneyItem journeyItem, View view) {
            journeyItemsAdapter.onItemClick.invoke(journeyItem);
        }

        public final void bind(final JourneyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final JourneyItemsAdapter journeyItemsAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter$JourneyLargeItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    JourneyItemsAdapter.JourneyLargeItemViewHolder.bind$lambda$0(JourneyItemsAdapter.this, item, view2);
                }
            });
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int dip2px = UIHelper.dip2px(context, 14.0f);
            int dip2px2 = UIHelper.dip2px(context, 75.0f);
            final JourneyLargeItemViewBinding journeyLargeItemViewBinding = this.binding;
            JourneyItemsAdapter journeyItemsAdapter2 = this.this$0;
            journeyLargeItemViewBinding.trailImageView.setVisibility(item.getTrailType() == JourneyItemTrailType.NONE ? 8 : 0);
            journeyLargeItemViewBinding.itemImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ImageView itemImageView = journeyLargeItemViewBinding.itemImageView;
            Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView");
            ImageView imageView = itemImageView;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                imageView.setLayoutParams(marginLayoutParams);
                if (item.getType() == JourneyItemType.PHRASES) {
                    TextureView videoTexture = journeyLargeItemViewBinding.videoTexture;
                    Intrinsics.checkNotNullExpressionValue(videoTexture, "videoTexture");
                    TextureView textureView = videoTexture;
                    ViewGroup.LayoutParams layoutParams2 = textureView.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = marginLayoutParams2;
                    marginLayoutParams3.setMarginStart(dip2px);
                    marginLayoutParams3.setMarginEnd(dip2px);
                    marginLayoutParams3.topMargin = dip2px;
                    marginLayoutParams3.bottomMargin = dip2px;
                    textureView.setLayoutParams(marginLayoutParams2);
                    journeyLargeItemViewBinding.itemImageView.setImageResource(R.color.transparent);
                    Uri build = new Uri.Builder().scheme("android.resource").path(String.valueOf(R.raw.pronunciation_cover_video)).build();
                    TextureView videoTexture2 = journeyLargeItemViewBinding.videoTexture;
                    Intrinsics.checkNotNullExpressionValue(videoTexture2, "videoTexture");
                    Intrinsics.checkNotNull(build);
                    journeyItemsAdapter2.playCoverVideo(videoTexture2, build);
                } else if (item.getType() == JourneyItemType.WORDS || item.getType() == JourneyItemType.WORDS_IN_PROGRESS) {
                    TextureView videoTexture3 = journeyLargeItemViewBinding.videoTexture;
                    Intrinsics.checkNotNullExpressionValue(videoTexture3, "videoTexture");
                    TextureView textureView2 = videoTexture3;
                    ViewGroup.LayoutParams layoutParams3 = textureView2.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = marginLayoutParams4;
                    marginLayoutParams5.setMarginStart(dip2px);
                    marginLayoutParams5.setMarginEnd(dip2px);
                    marginLayoutParams5.topMargin = dip2px;
                    marginLayoutParams5.bottomMargin = dip2px;
                    textureView2.setLayoutParams(marginLayoutParams4);
                    journeyLargeItemViewBinding.itemImageView.setImageResource(R.color.transparent);
                    Uri build2 = new Uri.Builder().scheme("android.resource").path(String.valueOf(R.raw.words_cover_video)).build();
                    TextureView videoTexture4 = journeyLargeItemViewBinding.videoTexture;
                    Intrinsics.checkNotNullExpressionValue(videoTexture4, "videoTexture");
                    Intrinsics.checkNotNull(build2);
                    journeyItemsAdapter2.playCoverVideo(videoTexture4, build2);
                } else if (item.getType() == JourneyItemType.FREE_SPEAKING) {
                    journeyLargeItemViewBinding.itemImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    ImageView itemImageView2 = journeyLargeItemViewBinding.itemImageView;
                    Intrinsics.checkNotNullExpressionValue(itemImageView2, "itemImageView");
                    ImageView imageView2 = itemImageView2;
                    ViewGroup.LayoutParams layoutParams4 = imageView2.getLayoutParams();
                    if (layoutParams4 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        marginLayoutParams6.topMargin = dip2px2;
                        imageView2.setLayoutParams(marginLayoutParams6);
                        TextureView videoTexture5 = journeyLargeItemViewBinding.videoTexture;
                        Intrinsics.checkNotNullExpressionValue(videoTexture5, "videoTexture");
                        TextureView textureView3 = videoTexture5;
                        ViewGroup.LayoutParams layoutParams5 = textureView3.getLayoutParams();
                        if (layoutParams5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        ViewGroup.MarginLayoutParams marginLayoutParams8 = marginLayoutParams7;
                        marginLayoutParams8.setMarginStart(0);
                        marginLayoutParams8.setMarginEnd(0);
                        marginLayoutParams8.topMargin = 0;
                        marginLayoutParams8.bottomMargin = 0;
                        textureView3.setLayoutParams(marginLayoutParams7);
                        journeyItemsAdapter2.stopCoverVideo();
                        ImageView itemImageView3 = journeyLargeItemViewBinding.itemImageView;
                        Intrinsics.checkNotNullExpressionValue(itemImageView3, "itemImageView");
                        DownloadImageTask.execute$default(new DownloadImageTask(itemImageView3), item.getLargePreviewImage(), null, 2, null);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                } else {
                    TextureView videoTexture6 = journeyLargeItemViewBinding.videoTexture;
                    Intrinsics.checkNotNullExpressionValue(videoTexture6, "videoTexture");
                    TextureView textureView4 = videoTexture6;
                    ViewGroup.LayoutParams layoutParams6 = textureView4.getLayoutParams();
                    if (layoutParams6 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    ViewGroup.MarginLayoutParams marginLayoutParams10 = marginLayoutParams9;
                    marginLayoutParams10.setMarginStart(0);
                    marginLayoutParams10.setMarginEnd(0);
                    marginLayoutParams10.topMargin = 0;
                    marginLayoutParams10.bottomMargin = 0;
                    textureView4.setLayoutParams(marginLayoutParams9);
                    ImageView itemImageView4 = journeyLargeItemViewBinding.itemImageView;
                    Intrinsics.checkNotNullExpressionValue(itemImageView4, "itemImageView");
                    DownloadImageTask.execute$default(new DownloadImageTask(itemImageView4), item.getLargePreviewImage(), false, null, 4, null);
                    TextureView videoTexture7 = journeyLargeItemViewBinding.videoTexture;
                    Intrinsics.checkNotNullExpressionValue(videoTexture7, "videoTexture");
                    journeyItemsAdapter2.playCoverVideo(videoTexture7, Uri.parse(item.getLargePreviewVideo()));
                }
                journeyLargeItemViewBinding.typeTextView.setText(item.getType().getTitleTextRes());
                journeyLargeItemViewBinding.typeTextView.setTextColor(context.getColor(item.getType().getTitleColorRes()));
                journeyLargeItemViewBinding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(item.getType().getIcon24Res(), 0, 0, 0);
                this.timer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter$JourneyLargeItemViewHolder$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        Unit bind$lambda$1$6;
                        bind$lambda$1$6 = JourneyItemsAdapter.JourneyLargeItemViewHolder.bind$lambda$1$6(JourneyLargeItemViewBinding.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                        return bind$lambda$1$6;
                    }
                });
                if (item.getState() == JourneyItemState.LOCKED) {
                    journeyLargeItemViewBinding.startButtonLockIcon.setVisibility(0);
                    journeyLargeItemViewBinding.startButtonText.setText(R.string.screen_journey_unlock);
                    journeyLargeItemViewBinding.timerTextView.setVisibility(0);
                    this.timer.start(DateExtKt.getStartOfDay(DateExtKt.getTomorrow(new Date())).getTime() - System.currentTimeMillis(), 1800000L);
                } else {
                    journeyLargeItemViewBinding.startButtonLockIcon.setVisibility(8);
                    journeyLargeItemViewBinding.startButtonText.setText(R.string.personalizing_button_start);
                    journeyLargeItemViewBinding.timerTextView.setVisibility(8);
                    stopLockedContentTimer();
                }
                if (getBindingAdapterPosition() == 1 && item.getSectionNumber() == 1) {
                    journeyLargeItemViewBinding.starsImage.setVisibility(0);
                    journeyLargeItemViewBinding.completionsText.setVisibility(0);
                    return;
                } else {
                    journeyLargeItemViewBinding.starsImage.setVisibility(8);
                    journeyLargeItemViewBinding.completionsText.setVisibility(8);
                    return;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$1$6(JourneyLargeItemViewBinding journeyLargeItemViewBinding, String hours, String minutes, String seconds, boolean z) {
            Intrinsics.checkNotNullParameter(hours, "hours");
            Intrinsics.checkNotNullParameter(minutes, "minutes");
            Intrinsics.checkNotNullParameter(seconds, "seconds");
            journeyLargeItemViewBinding.timerTextView.setText(hours + " : " + minutes + " : " + seconds);
            return Unit.INSTANCE;
        }

        public final void stopLockedContentTimer() {
            this.timer.stop();
        }
    }

    /* compiled from: JourneyItemsAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter$JourneyItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class JourneyItemDiffCallBack extends DiffUtil.ItemCallback<JourneyItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(JourneyItem oldItem, JourneyItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getPosition() == newItem.getPosition();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(JourneyItem oldItem, JourneyItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[JourneyItemTrailType.values().length];
        try {
            iArr[JourneyItemTrailType.STRAIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[JourneyItemTrailType.TO_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[JourneyItemTrailType.TO_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[JourneyItemTrailType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[JourneyItemTrailType.values().length];
        try {
            iArr[JourneyItemTrailType.STRAIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[JourneyItemTrailType.TO_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[JourneyItemTrailType.TO_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[JourneyItemTrailType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}

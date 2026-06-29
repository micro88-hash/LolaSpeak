package com.lolaspeak.lolaspeak.modules.leaderboard.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.LeaderboardUserItemBinding;
import com.lolaspeak.lolaspeak.databinding.LeaderboardZoneItemBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardUserItemAdapter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0010\u0011\u0012\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "LeaderboardLeagueZoneViewHolder", "LeaderboardLeagueUserViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardUserItemAdapter extends ListAdapter<LeaderboardUserItem, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_USER = 0;
    private static final int ITEM_TYPE_ZONE = 1;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int promotionStartColor = Color.argb(0, 97, 153, 107);
    private static final int promotionEndColor = Color.argb(40, 97, 153, 107);
    private static final int demotionStartColor = Color.argb(40, 255, 47, 47);
    private static final int demotionEndColor = Color.argb(0, 255, 47, 47);

    public LeaderboardUserItemAdapter() {
        super(new ItemDiffCallBack());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            LeaderboardZoneItemBinding inflate = LeaderboardZoneItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new LeaderboardLeagueZoneViewHolder(this, inflate);
        }
        LeaderboardUserItemBinding inflate2 = LeaderboardUserItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new LeaderboardLeagueUserViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).isZoneItem() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LeaderboardUserItem item = getItem(position);
        if (holder instanceof LeaderboardLeagueZoneViewHolder) {
            Intrinsics.checkNotNull(item);
            ((LeaderboardLeagueZoneViewHolder) holder).bind(item);
        } else if (holder instanceof LeaderboardLeagueUserViewHolder) {
            Intrinsics.checkNotNull(item);
            ((LeaderboardLeagueUserViewHolder) holder).bind(item);
        }
    }

    /* compiled from: LeaderboardUserItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter$LeaderboardLeagueZoneViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LeaderboardZoneItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/LeaderboardZoneItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class LeaderboardLeagueZoneViewHolder extends RecyclerView.ViewHolder {
        private final LeaderboardZoneItemBinding binding;
        final /* synthetic */ LeaderboardUserItemAdapter this$0;

        /* compiled from: LeaderboardUserItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LeaderboardZone.values().length];
                try {
                    iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LeaderboardZone.DEMOTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LeaderboardZone.MIDDLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LeaderboardLeagueZoneViewHolder(LeaderboardUserItemAdapter leaderboardUserItemAdapter, LeaderboardZoneItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = leaderboardUserItemAdapter;
            this.binding = binding;
        }

        public final void bind(LeaderboardUserItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int dip2px = UIHelper.dip2px(context, 20.0f);
            LeaderboardZoneItemBinding leaderboardZoneItemBinding = this.binding;
            leaderboardZoneItemBinding.gradientBackgroundView.setBackground(LeaderboardUserItemAdapter.INSTANCE.getGradientBackground(item));
            int i = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()];
            if (i == 1) {
                leaderboardZoneItemBinding.zoneNameView.setVisibility(0);
                leaderboardZoneItemBinding.zoneNameView.setText(R.string.screen_leaderboard_promotion_zone);
                leaderboardZoneItemBinding.zoneNameView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_dot_8, 0, 0, 0);
                leaderboardZoneItemBinding.gradientBackgroundView.setVisibility(0);
                View gradientBackgroundView = leaderboardZoneItemBinding.gradientBackgroundView;
                Intrinsics.checkNotNullExpressionValue(gradientBackgroundView, "gradientBackgroundView");
                ViewGroup.LayoutParams layoutParams = gradientBackgroundView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = dip2px;
                gradientBackgroundView.setLayoutParams(marginLayoutParams);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                leaderboardZoneItemBinding.zoneNameView.setVisibility(8);
                leaderboardZoneItemBinding.gradientBackgroundView.setVisibility(8);
                return;
            }
            leaderboardZoneItemBinding.zoneNameView.setVisibility(0);
            leaderboardZoneItemBinding.zoneNameView.setText(R.string.screen_leaderboard_demotion_zone);
            leaderboardZoneItemBinding.zoneNameView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_dot_8, 0, 0, 0);
            leaderboardZoneItemBinding.gradientBackgroundView.setVisibility(0);
            View gradientBackgroundView2 = leaderboardZoneItemBinding.gradientBackgroundView;
            Intrinsics.checkNotNullExpressionValue(gradientBackgroundView2, "gradientBackgroundView");
            ViewGroup.LayoutParams layoutParams2 = gradientBackgroundView2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
            ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams3;
            marginLayoutParams4.topMargin = dip2px;
            marginLayoutParams4.bottomMargin = 0;
            gradientBackgroundView2.setLayoutParams(marginLayoutParams3);
        }
    }

    /* compiled from: LeaderboardUserItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter$LeaderboardLeagueUserViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LeaderboardUserItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/LeaderboardUserItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class LeaderboardLeagueUserViewHolder extends RecyclerView.ViewHolder {
        private final LeaderboardUserItemBinding binding;
        final /* synthetic */ LeaderboardUserItemAdapter this$0;

        /* compiled from: LeaderboardUserItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LeaderboardZone.values().length];
                try {
                    iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LeaderboardZone.MIDDLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LeaderboardZone.DEMOTION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LeaderboardLeagueUserViewHolder(LeaderboardUserItemAdapter leaderboardUserItemAdapter, LeaderboardUserItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = leaderboardUserItemAdapter;
            this.binding = binding;
        }

        public final void bind(LeaderboardUserItem item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            LeaderboardUserItemBinding leaderboardUserItemBinding = this.binding;
            leaderboardUserItemBinding.gradientBackgroundView.setBackground(LeaderboardUserItemAdapter.INSTANCE.getGradientBackground(item));
            if (item.getAvatar().length() > 0) {
                ShapeableImageView avatarView = leaderboardUserItemBinding.avatarView;
                Intrinsics.checkNotNullExpressionValue(avatarView, "avatarView");
                DownloadImageTask.execute$default(new DownloadImageTask(avatarView), item.getAvatar(), null, 2, null);
            } else {
                leaderboardUserItemBinding.avatarView.setImageResource(R.color.semitransparent_black);
            }
            leaderboardUserItemBinding.placeTextView.setText(String.valueOf(item.getPosition()));
            leaderboardUserItemBinding.xpTextView.setText(context.getResources().getString(R.string.screen_leaderboard_xp, Integer.valueOf(item.getXp())));
            int position = item.getPosition();
            if (1 <= position && position < 4) {
                leaderboardUserItemBinding.placeIcon.setVisibility(0);
                int position2 = item.getPosition();
                if (position2 == 1) {
                    leaderboardUserItemBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_1_place_32);
                    leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_1_place);
                } else if (position2 == 2) {
                    leaderboardUserItemBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_2_place_32);
                    leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_2_place);
                } else if (position2 == 3) {
                    leaderboardUserItemBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_3_place_32);
                    leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_3_place);
                }
                leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label01));
            } else {
                leaderboardUserItemBinding.placeIcon.setVisibility(8);
                leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_item);
                int i2 = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()];
                if (i2 == 1) {
                    leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_green));
                } else if (i2 == 2) {
                    leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label01));
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_red));
                }
            }
            if (item.getMe()) {
                leaderboardUserItemBinding.nameTextView.setText(context.getResources().getString(R.string.screen_leaderboard_you, item.getName()));
                leaderboardUserItemBinding.nameTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label07));
                ShapeableImageView shapeableImageView = leaderboardUserItemBinding.itemBackgroundImage;
                int i3 = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()];
                if (i3 == 1) {
                    i = R.drawable.bg_leaderboard_me_promotion;
                } else if (i3 == 2) {
                    i = R.drawable.bg_leaderboard_me_middle;
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = R.drawable.bg_leaderboard_me_demotion;
                }
                shapeableImageView.setImageResource(i);
                return;
            }
            leaderboardUserItemBinding.nameTextView.setText(item.getName());
            leaderboardUserItemBinding.nameTextView.setTextColor(ContextCompat.getColor(context, R.color.m_white_08));
        }
    }

    /* compiled from: LeaderboardUserItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<LeaderboardUserItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(LeaderboardUserItem oldItem, LeaderboardUserItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(LeaderboardUserItem oldItem, LeaderboardUserItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    /* compiled from: LeaderboardUserItemAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter$Companion;", "", "<init>", "()V", "ITEM_TYPE_USER", "", "ITEM_TYPE_ZONE", "promotionStartColor", "promotionEndColor", "demotionStartColor", "demotionEndColor", "interpolateColor", "startColor", "endColor", "fraction", "", "getGradientBackground", "Landroid/graphics/drawable/GradientDrawable;", "item", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* compiled from: LeaderboardUserItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LeaderboardZone.values().length];
                try {
                    iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LeaderboardZone.DEMOTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final int interpolateColor(int startColor, int endColor, float fraction) {
            int red = Color.red(startColor);
            int green = Color.green(startColor);
            int blue = Color.blue(startColor);
            int alpha = Color.alpha(startColor);
            int red2 = Color.red(endColor);
            int green2 = Color.green(endColor);
            return Color.argb((int) (alpha + ((Color.alpha(endColor) - alpha) * fraction)), (int) (red + ((red2 - red) * fraction)), (int) (green + ((green2 - green) * fraction)), (int) (blue + ((Color.blue(endColor) - blue) * fraction)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GradientDrawable getGradientBackground(LeaderboardUserItem item) {
            int i;
            int i2;
            int i3 = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()];
            if (i3 == 1) {
                i = LeaderboardUserItemAdapter.promotionStartColor;
                i2 = LeaderboardUserItemAdapter.promotionEndColor;
            } else {
                if (i3 != 2) {
                    return null;
                }
                i = LeaderboardUserItemAdapter.demotionStartColor;
                i2 = LeaderboardUserItemAdapter.demotionEndColor;
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{interpolateColor(i, i2, item.getTopColorFraction()), interpolateColor(i, i2, item.getBottomColorFraction())});
            gradientDrawable.setCornerRadius(0.0f);
            gradientDrawable.setDither(true);
            return gradientDrawable;
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LeaderboardZone.values().length];
        try {
            iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LeaderboardZone.DEMOTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LeaderboardZone.MIDDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LeaderboardZone.values().length];
        try {
            iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LeaderboardZone.MIDDLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LeaderboardZone.DEMOTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

    public static final /* synthetic */ class WhenMappings2 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LeaderboardZone.values().length];
        try {
            iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LeaderboardZone.DEMOTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LeaderboardZone.values().length];
        try {
            iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LeaderboardZone.DEMOTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LeaderboardZone.MIDDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

    public static final /* synthetic */ class WhenMappings2 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LeaderboardZone.values().length];
        try {
            iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LeaderboardZone.MIDDLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LeaderboardZone.DEMOTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

    public static final /* synthetic */ class WhenMappings3 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LeaderboardZone.values().length];
        try {
            iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LeaderboardZone.DEMOTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}

package com.lolaspeak.lolaspeak.modules.episodes.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.EpisodesRecyclerHeaderBinding;
import com.lolaspeak.lolaspeak.databinding.EpisodesRecyclerRowBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview;
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: EpisodesViewAdapter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0003\u001e\u001f Bx\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006\u00126\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0007J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0016J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/adapters/EpisodesViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mData", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "onClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "onLockedItemClick", "Lkotlin/Function2;", "", "episodeName", "onMoreClick", "Lkotlin/Function0;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "updateData", "data", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemViewType", "getItemCount", "ItemViewHolder", "HeaderViewHolder", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodesViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;
    private CourseData mData;
    private final Function1<Integer, Unit> onClick;
    private final Function2<Integer, String, Unit> onLockedItemClick;
    private final Function0<Unit> onMoreClick;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EpisodesViewAdapter(CourseData mData, Function1<? super Integer, Unit> onClick, Function2<? super Integer, ? super String, Unit> onLockedItemClick, Function0<Unit> onMoreClick) {
        Intrinsics.checkNotNullParameter(mData, "mData");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLockedItemClick, "onLockedItemClick");
        Intrinsics.checkNotNullParameter(onMoreClick, "onMoreClick");
        this.mData = mData;
        this.onClick = onClick;
        this.onLockedItemClick = onLockedItemClick;
        this.onMoreClick = onMoreClick;
    }

    public final void updateData(CourseData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            EpisodesRecyclerHeaderBinding inflate = EpisodesRecyclerHeaderBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new HeaderViewHolder(this, inflate);
        }
        EpisodesRecyclerRowBinding inflate2 = EpisodesRecyclerRowBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new ItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ItemViewHolder) {
            ((ItemViewHolder) holder).bind();
        } else if (holder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) holder).bind();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.getEpisodes().size() + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EpisodesViewAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0002J \u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0003J0\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/adapters/EpisodesViewAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/EpisodesRecyclerRowBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/episodes/adapters/EpisodesViewAdapter;Lcom/lolaspeak/lolaspeak/databinding/EpisodesRecyclerRowBinding;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "disabledBackground", "bind", "", "reset", "initialize", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/EpisodePreview;", "position", "", "isNext", "", "configureNumericLine", "isFirstInList", "isLastInList", "isAvailable", "nextItemIsAvailable", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ItemViewHolder extends RecyclerView.ViewHolder {
        private final EpisodesRecyclerRowBinding binding;
        private final Drawable disabledBackground;
        private final Drawable normalBackground;
        final /* synthetic */ EpisodesViewAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(EpisodesViewAdapter episodesViewAdapter, EpisodesRecyclerRowBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = episodesViewAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.disabledBackground = BackgroundFactory.secondaryButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
            if (this.itemView.getContext() != null) {
                FrameLayout frameLayout = binding.nextButton;
                BackgroundFactory backgroundFactory3 = BackgroundFactory.INSTANCE;
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                frameLayout.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null));
            }
        }

        public final void bind() {
            boolean z;
            boolean z2;
            int bindingAdapterPosition = getBindingAdapterPosition();
            int i = bindingAdapterPosition - 1;
            reset();
            initialize(this.this$0.mData.getEpisodes().get(i), i, i == this.this$0.mData.getNextEpisodePosition());
            boolean available = this.this$0.mData.getEpisodes().get(i).getAvailable();
            boolean available2 = i < this.this$0.mData.getEpisodes().size() - 1 ? this.this$0.mData.getEpisodes().get(bindingAdapterPosition).getAvailable() : false;
            boolean z3 = i == 0;
            if (i == this.this$0.mData.getEpisodes().size() - 1) {
                z = available2;
                z2 = true;
            } else {
                z = available2;
                z2 = false;
            }
            configureNumericLine(bindingAdapterPosition, z3, z2, available, z);
        }

        private final void reset() {
            Context context = this.binding.getRoot().getContext();
            if (context != null) {
                this.binding.getRoot().setEnabled(false);
                this.binding.episodeRowBackground.setEnabled(false);
                this.binding.episodeRowBackground.setBackground(this.disabledBackground);
                this.binding.episodeProgressIconsView.clean();
                this.binding.episodePoster.setImageResource(0);
                this.binding.episodeTitle.setText("");
                this.binding.episodeDuration.setText("");
                this.binding.episodeTitle.setTextColor(context.getColor(R.color.text_label04));
                this.binding.getRoot().setEnabled(false);
            }
        }

        private final void initialize(final EpisodePreview episode, final int position, boolean isNext) {
            if (episode.getAvailable()) {
                this.binding.episodeRowBackground.setEnabled(true);
                this.binding.episodeRowBackground.setBackground(this.normalBackground);
                EpisodePreviewProgress progress = episode.getProgress();
                if (progress == null) {
                    this.binding.episodeProgressIconsView.activate(false, null, false, false);
                } else {
                    this.binding.episodeProgressIconsView.activate(progress.getTrainingQuality() != null, progress.getOscarQuality() != null ? Integer.valueOf((int) progress.getOscarQuality().floatValue()) : null, progress.getPronunciationQuality() != null, progress.getTipsPassed() >= episode.getTipsCount());
                }
                Context context = this.binding.getRoot().getContext();
                if (context != null) {
                    this.binding.episodeTitle.setTextColor(context.getColor(R.color.text_label01));
                }
                ConstraintLayout root = this.binding.getRoot();
                final EpisodesViewAdapter episodesViewAdapter = this.this$0;
                root.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter$ItemViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EpisodesViewAdapter.ItemViewHolder.initialize$lambda$0(EpisodesViewAdapter.this, position, view);
                    }
                });
                FrameLayout nextButton = this.binding.nextButton;
                Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
                nextButton.setVisibility(isNext ? 0 : 8);
            } else {
                this.binding.episodeRowBackground.setEnabled(false);
                this.binding.episodeRowBackground.setBackground(this.disabledBackground);
                ConstraintLayout root2 = this.binding.getRoot();
                final EpisodesViewAdapter episodesViewAdapter2 = this.this$0;
                root2.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter$ItemViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EpisodesViewAdapter.ItemViewHolder.initialize$lambda$1(EpisodesViewAdapter.this, position, episode, view);
                    }
                });
                this.binding.nextButton.setVisibility(8);
            }
            this.binding.getRoot().setEnabled(true);
            ImageView episodePoster = this.binding.episodePoster;
            Intrinsics.checkNotNullExpressionValue(episodePoster, "episodePoster");
            new DownloadImageTask(episodePoster).execute(episode.getCover(), null);
            this.binding.episodeTitle.setText(episode.getName());
            this.binding.episodeDuration.setText(UIHelper.formatSecondsTo_mm_ss(MathKt.roundToInt(episode.getDuration())) + " " + this.itemView.getResources().getString(R.string.common_minutes_short));
            this.binding.episodeProgressIconsView.setTipsAreAvailable(episode.getTipsCount() > 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void initialize$lambda$0(EpisodesViewAdapter episodesViewAdapter, int i, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            episodesViewAdapter.onClick.invoke(Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void initialize$lambda$1(EpisodesViewAdapter episodesViewAdapter, int i, EpisodePreview episodePreview, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            episodesViewAdapter.onLockedItemClick.invoke(Integer.valueOf(i), episodePreview.getName());
        }

        public final void configureNumericLine(int position, boolean isFirstInList, boolean isLastInList, boolean isAvailable, boolean nextItemIsAvailable) {
            View topNumericLine = this.binding.topNumericLine;
            Intrinsics.checkNotNullExpressionValue(topNumericLine, "topNumericLine");
            topNumericLine.setVisibility(!isFirstInList ? 0 : 8);
            View bottomNumericLine = this.binding.bottomNumericLine;
            Intrinsics.checkNotNullExpressionValue(bottomNumericLine, "bottomNumericLine");
            bottomNumericLine.setVisibility(isLastInList ? 8 : 0);
            if (isAvailable) {
                this.binding.topNumericLine.setBackgroundResource(R.drawable.ic_border_gradient);
                this.binding.numericLabel.setBackgroundResource(R.drawable.ic_episode_unlocked);
                this.binding.numericLabel.setText(String.valueOf(position));
            } else {
                this.binding.topNumericLine.setBackgroundResource(R.color.interface_int04);
                this.binding.numericLabel.setBackgroundResource(R.drawable.ic_episode_locked);
                this.binding.numericLabel.setText("");
            }
            if (nextItemIsAvailable) {
                this.binding.bottomNumericLine.setBackgroundColor(Color.parseColor("#FF343F60"));
            } else {
                this.binding.bottomNumericLine.setBackgroundResource(R.color.interface_int04);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EpisodesViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/adapters/EpisodesViewAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/EpisodesRecyclerHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/episodes/adapters/EpisodesViewAdapter;Lcom/lolaspeak/lolaspeak/databinding/EpisodesRecyclerHeaderBinding;)V", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class HeaderViewHolder extends RecyclerView.ViewHolder {
        private final EpisodesRecyclerHeaderBinding binding;
        final /* synthetic */ EpisodesViewAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(EpisodesViewAdapter episodesViewAdapter, EpisodesRecyclerHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = episodesViewAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                TextView textView = binding.moreAboutCourseButton;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setBackground(backgroundFactory.listItemNormal(context, 16.0f, 1.0f));
            }
        }

        public final void bind() {
            ImageView coursePoster = this.binding.coursePoster;
            Intrinsics.checkNotNullExpressionValue(coursePoster, "coursePoster");
            new DownloadImageTask(coursePoster).execute(this.this$0.mData.getOverviewCoverImage_375_280(), null);
            ImageView courseTitleImage = this.binding.courseTitleImage;
            Intrinsics.checkNotNullExpressionValue(courseTitleImage, "courseTitleImage");
            new DownloadImageTask(courseTitleImage).execute(this.this$0.mData.getOverviewTitleImage_280_120(), null);
            TextView textView = this.binding.moreAboutCourseButton;
            final EpisodesViewAdapter episodesViewAdapter = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter$HeaderViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EpisodesViewAdapter.HeaderViewHolder.bind$lambda$0(EpisodesViewAdapter.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(EpisodesViewAdapter episodesViewAdapter, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            episodesViewAdapter.onMoreClick.invoke();
        }
    }
}

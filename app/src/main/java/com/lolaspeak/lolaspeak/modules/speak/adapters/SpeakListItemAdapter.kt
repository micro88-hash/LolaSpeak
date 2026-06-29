package com.lolaspeak.lolaspeak.modules.speak.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.CourseSpeakListItemBinding;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingSpeakListItemBinding;
import com.lolaspeak.lolaspeak.databinding.PronunciationSpeakListItemBinding;
import com.lolaspeak.lolaspeak.databinding.ReadingChatSpeakListItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakListItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0012\u0013\u0014\u0015\u0016B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "FreeSpeakingItemViewHolder", "ReadingChatItemViewHolder", "CourseItemViewHolder", "PronunciationItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakListItemAdapter extends ListAdapter<SpeakListItem, RecyclerView.ViewHolder> {
    private final Function1<SpeakListItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SpeakListItemAdapter(Function1<? super SpeakListItem, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == SpeakPracticeType.FREE_SPEAKING.ordinal()) {
            FreeSpeakingSpeakListItemBinding inflate = FreeSpeakingSpeakListItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new FreeSpeakingItemViewHolder(this, inflate);
        }
        if (viewType == SpeakPracticeType.READING_CHATS.ordinal()) {
            ReadingChatSpeakListItemBinding inflate2 = ReadingChatSpeakListItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new ReadingChatItemViewHolder(this, inflate2);
        }
        if (viewType == SpeakPracticeType.EXPERIENCES.ordinal()) {
            CourseSpeakListItemBinding inflate3 = CourseSpeakListItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new CourseItemViewHolder(this, inflate3);
        }
        if (viewType == SpeakPracticeType.PRONUNCIATION.ordinal()) {
            PronunciationSpeakListItemBinding inflate4 = PronunciationSpeakListItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new PronunciationItemViewHolder(this, inflate4);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SpeakListItem item = getItem(position);
        if (holder instanceof FreeSpeakingItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((FreeSpeakingItemViewHolder) holder).bind(item);
            return;
        }
        if (holder instanceof ReadingChatItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((ReadingChatItemViewHolder) holder).bind(item);
        } else if (holder instanceof CourseItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((CourseItemViewHolder) holder).bind(item);
        } else if (holder instanceof PronunciationItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((PronunciationItemViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).getType().ordinal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpeakListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter$FreeSpeakingItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingSpeakListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingSpeakListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class FreeSpeakingItemViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingSpeakListItemBinding binding;
        final /* synthetic */ SpeakListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeSpeakingItemViewHolder(SpeakListItemAdapter speakListItemAdapter, FreeSpeakingSpeakListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = speakListItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SpeakListItemAdapter speakListItemAdapter, SpeakListItem speakListItem, View view) {
            speakListItemAdapter.onItemClicked.invoke(speakListItem);
        }

        public final void bind(final SpeakListItem item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SpeakListItemAdapter speakListItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter$FreeSpeakingItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SpeakListItemAdapter.FreeSpeakingItemViewHolder.bind$lambda$0(SpeakListItemAdapter.this, item, view2);
                }
            });
            ShapeableImageView coverImage = this.binding.coverImage;
            Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
            DownloadImageTask.execute$default(new DownloadImageTask(coverImage), item.getCoverImage(), null, 2, null);
            ShapeableImageView shapeableImageView = this.binding.coverImage;
            int position = item.getPosition() % 3;
            if (position == 0) {
                i = R.drawable.free_speaking_speak_list_item_bg_1;
            } else if (position == 1) {
                i = R.drawable.free_speaking_speak_list_item_bg_2;
            } else {
                i = R.drawable.free_speaking_speak_list_item_bg_3;
            }
            shapeableImageView.setBackgroundResource(i);
            this.binding.titleLabel.setText(item.getTitle());
            View completedIcon = this.binding.completedIcon;
            Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon");
            completedIcon.setVisibility(item.getCompleted() && item.getAvailable() ? 0 : 8);
            View lockedIcon = this.binding.lockedIcon;
            Intrinsics.checkNotNullExpressionValue(lockedIcon, "lockedIcon");
            lockedIcon.setVisibility(item.getAvailable() ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpeakListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter$ReadingChatItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ReadingChatSpeakListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/ReadingChatSpeakListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ReadingChatItemViewHolder extends RecyclerView.ViewHolder {
        private final ReadingChatSpeakListItemBinding binding;
        final /* synthetic */ SpeakListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReadingChatItemViewHolder(SpeakListItemAdapter speakListItemAdapter, ReadingChatSpeakListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = speakListItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = binding.backgroundView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(backgroundFactory.normalTextInput(context, 44.0f, 1.0f));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SpeakListItemAdapter speakListItemAdapter, SpeakListItem speakListItem, View view) {
            speakListItemAdapter.onItemClicked.invoke(speakListItem);
        }

        public final void bind(final SpeakListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SpeakListItemAdapter speakListItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter$ReadingChatItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SpeakListItemAdapter.ReadingChatItemViewHolder.bind$lambda$0(SpeakListItemAdapter.this, item, view2);
                }
            });
            ImageView logoView = this.binding.logoView;
            Intrinsics.checkNotNullExpressionValue(logoView, "logoView");
            DownloadImageTask.execute$default(new DownloadImageTask(logoView), item.getCoverImage(), null, 2, null);
            this.binding.partnerNameView.setText(item.getTitle());
            this.binding.topicTitleView.setText(item.getSubtitle());
            View completedIcon = this.binding.completedIcon;
            Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon");
            completedIcon.setVisibility(item.getCompleted() && item.getAvailable() ? 0 : 8);
            View lockedIcon = this.binding.lockedIcon;
            Intrinsics.checkNotNullExpressionValue(lockedIcon, "lockedIcon");
            lockedIcon.setVisibility(item.getAvailable() ? 8 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpeakListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter$CourseItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/CourseSpeakListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/CourseSpeakListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class CourseItemViewHolder extends RecyclerView.ViewHolder {
        private final CourseSpeakListItemBinding binding;
        final /* synthetic */ SpeakListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CourseItemViewHolder(SpeakListItemAdapter speakListItemAdapter, CourseSpeakListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = speakListItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SpeakListItemAdapter speakListItemAdapter, SpeakListItem speakListItem, View view) {
            speakListItemAdapter.onItemClicked.invoke(speakListItem);
        }

        public final void bind(final SpeakListItem item) {
            String str;
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SpeakListItemAdapter speakListItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter$CourseItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SpeakListItemAdapter.CourseItemViewHolder.bind$lambda$0(SpeakListItemAdapter.this, item, view2);
                }
            });
            ImageView titleImage = this.binding.titleImage;
            Intrinsics.checkNotNullExpressionValue(titleImage, "titleImage");
            DownloadImageTask.execute$default(new DownloadImageTask(titleImage), item.getTitleImage(), null, 2, null);
            ImageView poster = this.binding.poster;
            Intrinsics.checkNotNullExpressionValue(poster, "poster");
            DownloadImageTask.execute$default(new DownloadImageTask(poster), item.getCoverImage(), null, 2, null);
            View completedIcon = this.binding.completedIcon;
            Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon");
            completedIcon.setVisibility(item.getCompleted() ? 0 : 8);
            FrameLayout oscarContainer = this.binding.oscarContainer;
            Intrinsics.checkNotNullExpressionValue(oscarContainer, "oscarContainer");
            oscarContainer.setVisibility(item.getHasLoscar() ? 0 : 8);
            String quantityString = this.itemView.getContext().getResources().getQuantityString(R.plurals.screen_courses_row_episodes, item.getTotalCount());
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            TextView textView = this.binding.progressLabel;
            Resources resources = this.itemView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            if (ResourcesExtKt.isRtl(resources)) {
                str = item.getTotalCount() + DomExceptionUtils.SEPARATOR + item.getCompletedCount() + " " + quantityString;
            } else {
                str = item.getCompletedCount() + DomExceptionUtils.SEPARATOR + item.getTotalCount() + " " + quantityString;
            }
            textView.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpeakListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter$PronunciationItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PronunciationSpeakListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/PronunciationSpeakListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class PronunciationItemViewHolder extends RecyclerView.ViewHolder {
        private final PronunciationSpeakListItemBinding binding;
        final /* synthetic */ SpeakListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PronunciationItemViewHolder(SpeakListItemAdapter speakListItemAdapter, PronunciationSpeakListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = speakListItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SpeakListItemAdapter speakListItemAdapter, SpeakListItem speakListItem, View view) {
            speakListItemAdapter.onItemClicked.invoke(speakListItem);
        }

        public final void bind(final SpeakListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SpeakListItemAdapter speakListItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter$PronunciationItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SpeakListItemAdapter.PronunciationItemViewHolder.bind$lambda$0(SpeakListItemAdapter.this, item, view2);
                }
            });
            ShapeableImageView coverImage = this.binding.coverImage;
            Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
            DownloadImageTask.execute$default(new DownloadImageTask(coverImage), item.getCoverImage(), null, 2, null);
            this.binding.titleLabel.setText(item.getTitle());
            View completedIcon = this.binding.completedIcon;
            Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon");
            completedIcon.setVisibility(item.getCompleted() && item.getAvailable() ? 0 : 8);
            View lockedIcon = this.binding.lockedIcon;
            Intrinsics.checkNotNullExpressionValue(lockedIcon, "lockedIcon");
            lockedIcon.setVisibility(item.getAvailable() ? 8 : 0);
        }
    }

    /* compiled from: SpeakListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/adapters/SpeakListItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<SpeakListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(SpeakListItem oldItem, SpeakListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(SpeakListItem oldItem, SpeakListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}

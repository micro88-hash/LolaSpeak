package com.lolaspeak.lolaspeak.modules.courselist.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.SpeakCourseListItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.courselist.adapters.CourseListItemAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.speak.Course;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CourseListItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/adapters/CourseListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CourseListItemAdapter extends ListAdapter<Course, RecyclerView.ViewHolder> {
    private final Function1<Course, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CourseListItemAdapter(Function1<? super Course, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SpeakCourseListItemBinding inflate = SpeakCourseListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Course item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CourseListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/adapters/CourseListItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakCourseListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/courselist/adapters/CourseListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/SpeakCourseListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final SpeakCourseListItemBinding binding;
        final /* synthetic */ CourseListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CourseListItemAdapter courseListItemAdapter, SpeakCourseListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = courseListItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = binding.progressBackgroundView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(backgroundFactory.normalTextInput(context, 6.0f, 1.0f));
            }
        }

        public final void bind(final Course item) {
            String str;
            Intrinsics.checkNotNullParameter(item, "item");
            SpeakCourseListItemBinding speakCourseListItemBinding = this.binding;
            final CourseListItemAdapter courseListItemAdapter = this.this$0;
            speakCourseListItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.courselist.adapters.CourseListItemAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseListItemAdapter.ViewHolder.bind$lambda$0$0(CourseListItemAdapter.this, item, view);
                }
            });
            String titleImage = item.getTitleImage();
            if (titleImage != null && titleImage.length() != 0) {
                ImageView titleImage2 = speakCourseListItemBinding.titleImage;
                Intrinsics.checkNotNullExpressionValue(titleImage2, "titleImage");
                DownloadImageTask.execute$default(new DownloadImageTask(titleImage2), item.getTitleImage(), null, 2, null);
            }
            String coverImage = item.getCoverImage();
            if (coverImage != null && coverImage.length() != 0) {
                ImageView poster = speakCourseListItemBinding.poster;
                Intrinsics.checkNotNullExpressionValue(poster, "poster");
                DownloadImageTask.execute$default(new DownloadImageTask(poster), item.getCoverImage(), null, 2, null);
            }
            speakCourseListItemBinding.completedIcon.setVisibility(item.getCompleted() ? 0 : 8);
            speakCourseListItemBinding.oscarContainer.setVisibility(item.getHasLoscar() ? 0 : 8);
            String quantityString = speakCourseListItemBinding.getRoot().getContext().getResources().getQuantityString(R.plurals.screen_courses_row_episodes, item.getEpisodesCount());
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            TextView textView = speakCourseListItemBinding.progressLabel;
            Resources resources = speakCourseListItemBinding.getRoot().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            if (ResourcesExtKt.isRtl(resources)) {
                str = item.getEpisodesCount() + DomExceptionUtils.SEPARATOR + item.getCompletedEpisodesCount() + " " + quantityString;
            } else {
                str = item.getCompletedEpisodesCount() + DomExceptionUtils.SEPARATOR + item.getEpisodesCount() + " " + quantityString;
            }
            textView.setText(str);
            float completedEpisodesCount = (item.getCompletedEpisodesCount() / item.getEpisodesCount()) * 100;
            if (Float.isNaN(completedEpisodesCount)) {
                completedEpisodesCount = 0.0f;
            }
            GradientProgress progressBar = speakCourseListItemBinding.progressBar;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            GradientProgress.setProgress$default(progressBar, completedEpisodesCount, 0L, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(CourseListItemAdapter courseListItemAdapter, Course course, View view) {
            courseListItemAdapter.onItemClicked.invoke(course);
        }
    }

    /* compiled from: CourseListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/adapters/CourseListItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<Course> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(Course oldItem, Course newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(Course oldItem, Course newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}

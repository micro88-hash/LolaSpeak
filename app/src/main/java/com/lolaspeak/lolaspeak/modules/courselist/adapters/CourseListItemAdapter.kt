package com.lolaspeak.lolaspeak.modules.courselist.adapters

import android.content.Context
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.SpeakCourseListItemBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.courselist.adapters.CourseListItemAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import kotlin.Unit
import kotlin.jvm.functions.Function1
class CourseListItemAdapter {
    private var xi: ,
    fun CourseListItemAdapter(onItemClicked: Function1<Course, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: SpeakCourseListItemBinding = SpeakCourseListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: Course = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(courseListItemAdapter: CourseListItemAdapter, binding: SpeakCourseListItemBinding): public {
        super(binding.getRoot())
        this$0 = courseListItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = binding.progressBackgroundView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.normalTextInput(context, 6.0f, 1.0f))
    }
    fun bind(item: Course): Unit {
        String str
        val speakCourseListItemBinding: SpeakCourseListItemBinding = binding
        val courseListItemAdapter: CourseListItemAdapter = this$0
        speakCourseListItemBinding.getRoot().setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        CourseListItemAdapter.ViewHolder.bind$lambda$0$0(CourseListItemAdapter.this, item, view)
        })
        val titleImage: String = item.getTitleImage()
        if (titleImage != null && titleImage.length() != 0) {
        val titleImage2: ImageView = speakCourseListItemBinding.titleImage
        Intrinsics.checkNotNullExpressionValue(titleImage2, "titleImage")
        DownloadImageTask.execute$default(DownloadImageTask(titleImage2), item.getTitleImage(), null, 2, null)
        val coverImage: String = item.getCoverImage()
        if (coverImage != null && coverImage.length() != 0) {
        val poster: ImageView = speakCourseListItemBinding.poster
        Intrinsics.checkNotNullExpressionValue(poster, "poster")
        DownloadImageTask.execute$default(DownloadImageTask(poster), item.getCoverImage(), null, 2, null)
        speakCourseListItemBinding.completedIcon.setVisibility(item.getCompleted() ? 0 : 8)
        speakCourseListItemBinding.oscarContainer.setVisibility(item.getHasLoscar() ? 0 : 8)
        val quantityString: String = speakCourseListItemBinding.getRoot().getContext().getResources().getQuantityString(R.plurals.screen_courses_row_episodes, item.getEpisodesCount())
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val textView: TextView = speakCourseListItemBinding.progressLabel
        val resources: Resources = speakCourseListItemBinding.getRoot().getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        str = item.getEpisodesCount() + DomExceptionUtils.SEPARATOR + item.getCompletedEpisodesCount() + " " + quantityString
        } else {
        str = item.getCompletedEpisodesCount() + DomExceptionUtils.SEPARATOR + item.getEpisodesCount() + " " + quantityString
        textView.setText(str)
        val completedEpisodesCount: Float = (item.getCompletedEpisodesCount() / item.getEpisodesCount()) * 100
        if (Float.isNaN(completedEpisodesCount)) {
        completedEpisodesCount = 0.0f
        val progressBar: GradientProgress = speakCourseListItemBinding.progressBar
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar")
        GradientProgress.setProgress$default(progressBar, completedEpisodesCount, 0L, null, 4, null)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}

package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerItemBinding
import com.lolaspeak.lolaspeak.databinding.WatchYoutubeItemBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.util.ArrayList
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class WatchPackItemAdapter : ItemViewHolder {
    private var xi: ,
    private val ITEM_TYPE_YOUTUBE_VIDEO: Int
    private var onWatchPackClicked: Unit>
    private var onWatchVideoClicked: Unit>
    private val onYoutubePackClicked: Function0<Unit>
    private var onYoutubeVideoClicked: Unit>
    private val viewPool: RecycledViewPool
    fun WatchPackItemAdapter(onWatchPackClicked: Function2<Integer, String, Unit>, onWatchVideoClicked: Function1<WatchPackItemVideo, Unit>, onYoutubePackClicked: Function0<Unit>, onYoutubeVideoClicked: Function1<YoutubeVideo, Unit>): public {
        super(WatchPackItemDiffCallBack())
        onWatchPackClicked = onWatchPackClicked
        onWatchVideoClicked = onWatchVideoClicked
        onYoutubePackClicked = onYoutubePackClicked
        onYoutubeVideoClicked = onYoutubeVideoClicked
        viewPool = RecyclerView.RecycledViewPool()
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 1) {
        val inflate: WatchYoutubeItemBinding = WatchYoutubeItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return YoutubeViewHolder(this, inflate)
        val inflate2: WatchRecyclerItemBinding = WatchRecyclerItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return WatchPackItemViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WatchPackItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ItemViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return getCurrentList().get(position).getType() == WatchPackItemType.YOUTUBE ? 1 : 0
    }
    fun ItemViewHolder(itemView: View): public {
        super(itemView)
    }
    fun WatchPackItemViewHolder(r4: WatchPackItemAdapter, r5: WatchRecyclerItemBinding): public {
        /*
        r3 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
        r3.this$0 = r4
        val r0: ConstraintLayout = r5.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r3.<init>(r0)
        r3.binding = r5
        val r0: RecyclerView = r5.videoRecyclerView
        val r1: RecyclerView$RecycledViewPool = com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.access$getViewPool$p(r4)
        r0.setRecycledViewPool(r1)
        val r0: RecyclerView = r5.videoRecyclerView
        r1 = 0
        r0.setItemAnimator(r1)
        val r0: WatchPackItemVideoAdapter = com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter
        val r1: WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda1 = com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda1
        r1.<init>()
        val r2: WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda2 = com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda2
        r2.<init>()
        r0.<init>(r1, r2)
        r3.videoAdapter = r0
        val r3: RecyclerView = r5.videoRecyclerView
        val r0: RecyclerView$Adapter = (androidx.recyclerview.widget.RecyclerView.Adapter) r0
        r3.setAdapter(r0)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.WatchPackItemViewHolder.<init>(com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter, com.lolaspeak.lolaspeak.databinding.WatchRecyclerItemBinding):void")
    }
    fun YoutubeViewHolder(r2: WatchPackItemAdapter, r3: WatchYoutubeItemBinding): public {
        /*
        r1 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        r1.this$0 = r2
        val r2: ConstraintLayout = r3.getRoot()
        val r0: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        val r2: View = (android.view.View) r2
        r1.<init>(r2)
        r1.binding = r3
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.YoutubeViewHolder.<init>(com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter, com.lolaspeak.lolaspeak.databinding.WatchYoutubeItemBinding):void")
    }
    fun bind(item: WatchPackItem): Unit {
        val constraintLayout: ConstraintLayout = binding.titleContainer
        val watchPackItemAdapter: WatchPackItemAdapter = this$0
        constraintLayout.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackItemAdapter.YoutubeViewHolder.bind$lambda$0(WatchPackItemAdapter.this, view)
        })
        binding.statsLabel.setText(String.valueOf(item.getTotalCount()))
        if (item.getYoutubeVideo() != null) {
        val imageView: ImageView = binding.videoCoverImage
        val watchPackItemAdapter2: WatchPackItemAdapter = this$0
        imageView.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        WatchPackItemAdapter.YoutubeViewHolder.bind$lambda$1(WatchPackItemAdapter.this, item, view)
        })
        val videoCoverImage: ImageView = binding.videoCoverImage
        Intrinsics.checkNotNullExpressionValue(videoCoverImage, "videoCoverImage")
        DownloadImageTask.execute$default(DownloadImageTask(videoCoverImage), item.getYoutubeVideo().getImage(), null, 2, null)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WatchPackItem, newItem: WatchPackItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}

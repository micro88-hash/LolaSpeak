package com.lolaspeak.lolaspeak.modules.watch.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchPack
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class RecommendedVideosAdapter : LoopingPagerAdapter<RecommendedWatchVideo> {
    private var k: ,
    fun RecommendedVideosAdapter(itemList: List<RecommendedWatchVideo>, onStartClicked: Function1<RecommendedWatchVideo, Unit>): public {
        super(itemList, true)
        onStartClicked = onStartClicked
    }
    fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        val inflate: RecommendedWatchVideoItemBinding = RecommendedWatchVideoItemBinding.inflate(LayoutInflater.from(container.getContext()), container, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val linearLayout: LinearLayout = inflate.startButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = container.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        linearLayout.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        val root: ConstraintLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun bindView(convertView: View, listPosition: Int, viewType: Int): Unit {
        val RecommendedWatchVideo recommendedWatchVideo
        int i
        int i2
        String str
        val itemList: List<RecommendedWatchVideo> = getItemList()
        if (itemList == null || (recommendedWatchVideo = itemList.get(listPosition)) == null) {
        return
        val bind: RecommendedWatchVideoItemBinding = RecommendedWatchVideoItemBinding.bind(convertView)
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)")
        val coverImage: ImageView = bind.coverImage
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage")
        DownloadImageTask.execute$default(DownloadImageTask(coverImage), recommendedWatchVideo.getCoverImage(), null, 2, null)
        bind.startButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        RecommendedVideosAdapter.bindView$lambda$0$0$0(RecommendedVideosAdapter.this, recommendedWatchVideo, view)
        })
        val textView: TextView = bind.startButtonText
        if (!recommendedWatchVideo.getAvailable()) {
        i = R.string.screen_journey_unlock
        } else if (recommendedWatchVideo.getViewed()) {
        i = R.string.screen_watch_header_play_again
        } else {
        i = R.string.screen_watch_header_play
        textView.setText(i)
        val imageView: ImageView = bind.startButtonLockIcon
        if (recommendedWatchVideo.getAvailable()) {
        i2 = R.drawable.ic_play_black_24
        } else {
        i2 = R.drawable.ic_journey_star
        imageView.setImageResource(i2)
        bind.watchVideoTitle.setText(recommendedWatchVideo.getName())
        val textView2: TextView = bind.watchPackTitle
        val pack: RecommendedWatchPack = recommendedWatchVideo.getPack()
        if (pack == null || (str = pack.getTitle()) == null) {
        str = ""
        textView2.setText(str)
    }
}

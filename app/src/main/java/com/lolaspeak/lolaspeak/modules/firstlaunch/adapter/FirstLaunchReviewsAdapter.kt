package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.databinding.FirstLaunchReviewItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.List
class FirstLaunchReviewsAdapter : LoopingPagerAdapter<FirstLaunchListItem> {
    private var xi: ,
    fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        val inflate: FirstLaunchReviewItemBinding = FirstLaunchReviewItemBinding.inflate(LayoutInflater.from(container.getContext()), container, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val root: LinearLayout = inflate.getRoot()
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = container.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        root.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        val root2: LinearLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)")
        return root2
    }
    fun bindView(convertView: View, listPosition: Int, viewType: Int): Unit {
        FirstLaunchListItem firstLaunchListItem
        val itemList: List<FirstLaunchListItem> = getItemList()
        if (itemList == null || (firstLaunchListItem = itemList.get(listPosition)) == null) {
        return
        val bind: FirstLaunchReviewItemBinding = FirstLaunchReviewItemBinding.bind(convertView)
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)")
        bind.avatar.setImageResource(0)
        val avatar: ImageView = bind.avatar
        Intrinsics.checkNotNullExpressionValue(avatar, "avatar")
        DownloadImageTask.execute$default(DownloadImageTask(avatar), firstLaunchListItem.getIconUrl(), null, 2, null)
        bind.name.setText(firstLaunchListItem.getLabel())
        bind.text.setText(firstLaunchListItem.getValue())
    }
}

package com.lolaspeak.lolaspeak.modules.chatpractice.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding
import com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding
import com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding
import com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding
import com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding
import com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding
import com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.GoalsAchievedViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState
import java.util.Collection
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class ChatMessageAdapter {
    private var k: ,
    private val ITEM_TYPE_GOALS_ACHIEVED: Int
    private val ITEM_TYPE_PARTNER_GENERIC_MESSAGE: Int
    private val ITEM_TYPE_PICTURE: Int
    private val ITEM_TYPE_TEXT: Int
    private val ITEM_TYPE_USER_GENERIC_MESSAGE: Int
    private val ITEM_TYPE_VIDEO_LOOP: Int
    private val ITEM_TYPE_WATCH_VIDEO: Int
    private var currentPlaybackSpeed: ChatMessagePlaybackSpeed
    private val dp16: Int
    private val dp160: Int
    private val dp24: Int
    private val dp40: Int
    private val dp64: Int
    private val dp8: Int
    private val dp96: Int
    private var isEnabled: Boolean
    private var onAnimationCompleted: Unit>
    private var onAudioPlay: Unit>
    private val onAutoplayItemStarted: Function0<Unit>
    private var onFavoritesClicked: Unit>
    private val onFreeSpeakingPartnerAudioCompleted: Function0<Unit>
    private var onGrammarClicked: Unit>
    private var onMessagePlaybackCompleted: Unit>
    private var onPlaybackSpeedChanged: Unit>
    private var onTranslationRequested: Unit>
    private var onTtsPlayRequested: Unit>
    private val onTtsStopRequested: Function0<Unit>
    private var onVideoClicked: Unit>
    private val onVideoPause: Function0<Unit>
    private val onVideoPlay: Function0<Unit>
    private var onWatchVideoPlay: Unit>
    fun ChatMessageAdapter(context: Context, onAudioPlay: Function1<Integer, Unit>, onVideoClicked: Function1<Integer, Unit>, onMessagePlaybackCompleted: Function1<Integer, Unit>, onVideoPlay: Function0<Unit>, onVideoPause: Function0<Unit>, onFavoritesClicked: Function1<Integer, Unit>, onGrammarClicked: Function1<Integer, Unit>, onTranslationRequested: Function1<Integer, Unit>, onAutoplayItemStarted: Function0<Unit>, onAnimationCompleted: Function2<Integer, MessageViewState, Unit>, onWatchVideoPlay: Function1<Integer, Unit>, onPlaybackSpeedChanged: Function1<ChatMessagePlaybackSpeed, Unit>, onTtsPlayRequested: Function1<String, Unit>, onTtsStopRequested: Function0<Unit>, onFreeSpeakingPartnerAudioCompleted: Function0<Unit>): public {
        super(ChatMessageDiffCallBack())
        onAudioPlay = onAudioPlay
        onVideoClicked = onVideoClicked
        onMessagePlaybackCompleted = onMessagePlaybackCompleted
        onVideoPlay = onVideoPlay
        onVideoPause = onVideoPause
        onFavoritesClicked = onFavoritesClicked
        onGrammarClicked = onGrammarClicked
        onTranslationRequested = onTranslationRequested
        onAutoplayItemStarted = onAutoplayItemStarted
        onAnimationCompleted = onAnimationCompleted
        onWatchVideoPlay = onWatchVideoPlay
        onPlaybackSpeedChanged = onPlaybackSpeedChanged
        onTtsPlayRequested = onTtsPlayRequested
        onTtsStopRequested = onTtsStopRequested
        onFreeSpeakingPartnerAudioCompleted = onFreeSpeakingPartnerAudioCompleted
        dp8 = UIHelper.dip2px(context, 8.0f)
        dp16 = UIHelper.dip2px(context, 16.0f)
        dp24 = UIHelper.dip2px(context, 24.0f)
        dp40 = UIHelper.dip2px(context, 40.0f)
        dp64 = UIHelper.dip2px(context, 64.0f)
        dp96 = UIHelper.dip2px(context, 96.0f)
        dp160 = UIHelper.dip2px(context, 160.0f)
        isEnabled = true
        currentPlaybackSpeed = ChatMessagePlaybackSpeed.NORMAL
    }
    fun getDp8(): Int {
        return dp8
    }
    fun getDp16(): Int {
        return dp16
    }
    fun getDp24(): Int {
        return dp24
    }
    fun getDp40(): Int {
        return dp40
    }
    fun getDp64(): Int {
        return dp64
    }
    fun getDp96(): Int {
        return dp96
    }
    fun getDp160(): Int {
        return dp160
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        switch (viewType) {
        case 2:
        val inflate: ChatWatchVideoItemBinding = ChatWatchVideoItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WatchVideoViewHolder(inflate, this)
        case 3:
        val inflate2: ChatMessageTextItemBinding = ChatMessageTextItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return ChatMessageTextViewHolder(inflate2, this)
        case 4:
        val inflate3: ChatPictureItemBinding = ChatPictureItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return PictureViewHolder(inflate3, this)
        case 5:
        val inflate4: ChatVideoLoopItemBinding = ChatVideoLoopItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        return VideoLoopViewHolder(inflate4, this)
        case 6:
        val inflate5: ChatGoalsAchievedItemBinding = ChatGoalsAchievedItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)")
        return GoalsAchievedViewHolder(inflate5, this)
        case 7:
        val inflate6: ChatFreeSpeakingPartnerMessageBinding = ChatFreeSpeakingPartnerMessageBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)")
        return FreeSpeakingPartnerViewHolder(inflate6, this)
        default:
        val inflate7: ChatMessageGenericItemBinding = ChatMessageGenericItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)")
        return ChatMessageGenericViewHolder(inflate7, this)
    }
    fun getItemViewType(position: Int): Int {
        val chatMessageItem: ChatMessageItem = getCurrentList().get(position)
        if (chatMessageItem.isUserPhrase()) {
        return 0
        if (chatMessageItem.getContentType() == ChatPhraseContentType.WATCH_VIDEO) {
        return 2
        if (chatMessageItem.getContentType() == ChatPhraseContentType.TEXT) {
        return 3
        if (chatMessageItem.getContentType() == ChatPhraseContentType.PICTURE) {
        return 4
        if (chatMessageItem.getContentType() == ChatPhraseContentType.VIDEO_LOOP) {
        return 5
        if (chatMessageItem.getContentType() == ChatPhraseContentType.GOALS_ACHIEVED) {
        return 6
        return chatMessageItem.getContentType() == ChatPhraseContentType.FREE_SPEAKING ? 7 : 1
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: ChatMessageItem = getItem(position)
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)")
        ((ChatItemViewHolder) holder).bind(item)
    }
    fun getIsEnabled(): Boolean {
        return isEnabled
    }
    fun setEnabled(z: Boolean): Unit {
        isEnabled = z
    }
    fun getCurrentPlaybackSpeed(): ChatMessagePlaybackSpeed {
        return currentPlaybackSpeed
    }
    fun setCurrentPlaybackSpeed(chatMessagePlaybackSpeed: ChatMessagePlaybackSpeed): Unit {
        currentPlaybackSpeed = chatMessagePlaybackSpeed
    }
    fun getHasMaximizedVideos(): Boolean {
        val currentList: List<ChatMessageItem> = getCurrentList()
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)")
        val list: List<ChatMessageItem> = currentList
        if ((list instanceof Collection) && list.isEmpty()) {
        return false
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((ChatMessageItem) it.next()).getCurrentState() == MessageViewState.LARGE_VIDEO_PLAYER) {
        return true
        return false
    }
    fun ChatItemViewHolder(itemView: View): public {
        super(itemView)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: ChatMessageItem, newItem: ChatMessageItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}

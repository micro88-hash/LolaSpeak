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

class ChatMessageAdapter(
    context: Context,
    val onAudioPlay: (Int) -> Unit,
    val onVideoClicked: (Int) -> Unit,
    val onMessagePlaybackCompleted: (Int) -> Unit,
    val onVideoPlay: () -> Unit,
    val onVideoPause: () -> Unit,
    val onFavoritesClicked: (Int) -> Unit,
    val onGrammarClicked: (Int) -> Unit,
    val onTranslationRequested: (Int) -> Unit,
    val onAutoplayItemStarted: () -> Unit,
    val onAnimationCompleted: (Int, MessageViewState) -> Unit,
    val onWatchVideoPlay: (Int) -> Unit,
    val onPlaybackSpeedChanged: (ChatMessagePlaybackSpeed) -> Unit,
    val onTtsPlayRequested: (String) -> Unit,
    val onTtsStopRequested: () -> Unit,
    val onFreeSpeakingPartnerAudioCompleted: () -> Unit,
) : ListAdapter<ChatMessageItem, RecyclerView.ViewHolder>(ChatMessageDiffCallBack()) {

    val dp8 = UIHelper.dip2px(context, 8f)
    val dp16 = UIHelper.dip2px(context, 16f)
    val dp24 = UIHelper.dip2px(context, 24f)
    val dp40 = UIHelper.dip2px(context, 40f)
    val dp64 = UIHelper.dip2px(context, 64f)
    val dp96 = UIHelper.dip2px(context, 96f)
    val dp160 = UIHelper.dip2px(context, 160f)

    var isEnabled = true
    var currentPlaybackSpeed = ChatMessagePlaybackSpeed.NORMAL

    val interactionsEnabled: Boolean
        get() = currentList.none { it.autoplay } && isEnabled

    val hasMaximizedVideos: Boolean
        get() = currentList.any { it.currentState == MessageViewState.LARGE_VIDEO_PLAYER }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            ITEM_TYPE_WATCH_VIDEO -> WatchVideoViewHolder(
                ChatWatchVideoItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_TEXT -> ChatMessageTextViewHolder(
                ChatMessageTextItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_PICTURE -> PictureViewHolder(
                ChatPictureItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_VIDEO_LOOP -> VideoLoopViewHolder(
                ChatVideoLoopItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_GOALS_ACHIEVED -> GoalsAchievedViewHolder(
                ChatGoalsAchievedItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_FREE_SPEAKING_PARTNER -> FreeSpeakingPartnerViewHolder(
                ChatFreeSpeakingPartnerMessageBinding.inflate(inflater, parent, false),
                this,
            )
            else -> ChatMessageGenericViewHolder(
                ChatMessageGenericItemBinding.inflate(inflater, parent, false),
                this,
            )
        }
    }

    override fun getItemViewType(position: Int): Int {
        val item = currentList[position]
        if (item.isUserPhrase) return ITEM_TYPE_USER_GENERIC_MESSAGE
        return when (item.contentType) {
            ChatPhraseContentType.WATCH_VIDEO -> ITEM_TYPE_WATCH_VIDEO
            ChatPhraseContentType.TEXT -> ITEM_TYPE_TEXT
            ChatPhraseContentType.PICTURE -> ITEM_TYPE_PICTURE
            ChatPhraseContentType.VIDEO_LOOP -> ITEM_TYPE_VIDEO_LOOP
            ChatPhraseContentType.GOALS_ACHIEVED -> ITEM_TYPE_GOALS_ACHIEVED
            ChatPhraseContentType.FREE_SPEAKING -> ITEM_TYPE_FREE_SPEAKING_PARTNER
            else -> ITEM_TYPE_PARTNER_GENERIC_MESSAGE
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ChatItemViewHolder).bind(getItem(position))
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)
        if (holder is ChatMessageGenericViewHolder && holder.isPlayingVideo) {
            holder.itemView.post {
                onMessagePlaybackCompleted(holder.bindingAdapterPosition)
            }
        }
        if (holder is StopPlayingChatItemViewHolder) {
            holder.stopPlaying(-1)
        }
        if (holder is VideoLoopViewHolder) {
            holder.pauseVideo()
        }
        if (holder is EnabledStateChatItemViewHolder) {
            holder.setEnabledState(true)
        }
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        if (holder is VideoLoopViewHolder) {
            holder.playVideo()
        }
        if (holder is ShowAudioOnlyChatItemViewHolder) {
            holder.updateShowAudioOnlyState()
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        when (holder) {
            is VideoLoopViewHolder -> holder.releaseResources()
            is PictureViewHolder -> holder.releaseResources()
        }
    }

    abstract class ChatItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        abstract fun bind(item: ChatMessageItem)
    }

    interface StopPlayingChatItemViewHolder {
        fun stopPlaying(excludingIndex: Int)
    }

    interface EnabledStateChatItemViewHolder {
        fun setEnabledState(enabled: Boolean)
    }

    interface TranslatableChatItemViewHolder {
        fun onTranslationReady()
    }

    interface ShowAudioOnlyChatItemViewHolder {
        fun updateShowAudioOnlyState()
    }

    interface TextToSpeechItemViewHolder {
        fun onTtsCompleted()
    }

    private class ChatMessageDiffCallBack : DiffUtil.ItemCallback<ChatMessageItem>() {
        override fun areItemsTheSame(oldItem: ChatMessageItem, newItem: ChatMessageItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: ChatMessageItem,
            newItem: ChatMessageItem,
        ): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val ITEM_TYPE_USER_GENERIC_MESSAGE = 0
        private const val ITEM_TYPE_PARTNER_GENERIC_MESSAGE = 1
        private const val ITEM_TYPE_WATCH_VIDEO = 2
        private const val ITEM_TYPE_TEXT = 3
        private const val ITEM_TYPE_PICTURE = 4
        private const val ITEM_TYPE_VIDEO_LOOP = 5
        private const val ITEM_TYPE_GOALS_ACHIEVED = 6
        private const val ITEM_TYPE_FREE_SPEAKING_PARTNER = 7
    }
}

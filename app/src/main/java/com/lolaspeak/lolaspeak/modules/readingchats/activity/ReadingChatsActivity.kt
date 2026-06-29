package com.lolaspeak.lolaspeak.modules.readingchats.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewGroupKt
import androidx.fragment.app.FragmentResultListener
import androidx.lifecycle.Lifecycle
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout
import com.lolaspeak.lolaspeak.databinding.ActivityReadingChatsBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.TouchClickListener
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.readingchats.ReadingChatsConfigurator
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPreviewAdapter
import com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector
import com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem
import com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
import com.r0adkll.slidr.Slidr
import com.skydoves.balloon.BalloonAlign
import java.io.Serializable
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class ReadingChatsActivity : LocalizedActivity implements ReadingChatsActivityInput {
    private var k: ,
    private var chatPartnersAdapter: ChatPartnersAdapter
    private var chatPreviewAdapter: ChatPreviewAdapter
    private var interactor: ReadingChatsInteractorInput
    private var player: ExoPlayer
    private var router: ReadingChatsRouterInput
    fun stopVideo(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.clearVideoSurface()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.stop()
        val activityReadingChatsBinding: ActivityReadingChatsBinding = binding
        if (activityReadingChatsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding = null
        val chatPreviewPager: ViewPager2 = activityReadingChatsBinding.chatPreviewPager
        Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager")
        val view: View = ViewGroupKt.get(chatPreviewPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val recyclerView: RecyclerView = (RecyclerView) view
        val chatPreviewAdapter: ChatPreviewAdapter = chatPreviewAdapter
        val itemCount: Int = chatPreviewAdapter != null ? chatPreviewAdapter.getItemCount() : 0
        for (int i = 0 i < itemCount i++) {
        val findViewHolderForAdapterPosition: ViewHolder = recyclerView.findViewHolderForAdapterPosition(i)
        val viewHolder: ViewHolder = findViewHolderForAdapterPosition instanceof ChatPreviewAdapter.ViewHolder ? (ChatPreviewAdapter.ViewHolder) findViewHolderForAdapterPosition : null
        if (viewHolder != null) {
        viewHolder.hideTextureView(player)
    }
    fun playVideo(position: Int): Unit {
        val activityReadingChatsBinding: ActivityReadingChatsBinding = binding
        if (activityReadingChatsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding = null
        val chatPreviewPager: ViewPager2 = activityReadingChatsBinding.chatPreviewPager
        Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager")
        val view: View = ViewGroupKt.get(chatPreviewPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        val viewHolder: ViewHolder = findViewHolderForAdapterPosition instanceof ChatPreviewAdapter.ViewHolder ? (ChatPreviewAdapter.ViewHolder) findViewHolderForAdapterPosition : null
        if (viewHolder != null) {
        viewHolder.playVideo(player)
    }
    fun displayChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val readingChatsRouterInput: ReadingChatsRouterInput = router
        if (readingChatsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        readingChatsRouterInput = null
        readingChatsRouterInput.openChatPractice(chatId, chatDifficulty)
    }
    fun displaySelectedChatDifficulty(chatDifficulty: ChatDifficulty): Unit {
        val int i
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[chatDifficulty.ordinal()]
        if (i2 == 1) {
        i = R.drawable.chat_level_button_beginner
        } else if (i2 == 2) {
        i = R.drawable.chat_level_button_intermediate
        } else if (i2 == 3) {
        i = R.drawable.chat_level_button_advanced
        } else {
        if (i2 != 4) {
        throw NoWhenBranchMatchedException()
        i = R.drawable.chat_level_button_guided
        val activityReadingChatsBinding: ActivityReadingChatsBinding = binding
        val activityReadingChatsBinding2: ActivityReadingChatsBinding = null
        if (activityReadingChatsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding = null
        activityReadingChatsBinding.chatDifficultyButtonOverlay.setImageResource(i)
        val activityReadingChatsBinding3: ActivityReadingChatsBinding = binding
        if (activityReadingChatsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReadingChatsBinding2 = activityReadingChatsBinding3
        activityReadingChatsBinding2.chatDifficultyButtonOverlay.animate().alpha(1.0f).setDuration(400L).withLayer().withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        ReadingChatsActivity.displaySelectedChatDifficulty$lambda$0(ReadingChatsActivity.this, i)
        })
        val chatPreviewAdapter: ChatPreviewAdapter = chatPreviewAdapter
        if (chatPreviewAdapter != null) {
        chatPreviewAdapter.setCurrentDifficulty(chatDifficulty)
    }
    private var activityReadingChatsBinding: ActivityReadingChatsBinding
    private var activityReadingChatsBinding2: ActivityReadingChatsBinding
    private var activityReadingChatsBinding3: ActivityReadingChatsBinding
    private var activityReadingChatsBinding4: ActivityReadingChatsBinding
    fun displayChatDifficultySelector(difficulty: ChatDifficulty): Unit {
        val readingChatsRouterInput: ReadingChatsRouterInput = router
        if (readingChatsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        readingChatsRouterInput = null
        readingChatsRouterInput.openChatDifficultySelector(difficulty)
    }
    fun displayFeedbackModal(feedbackKind: FeedbackDialogKind, chatId: Int, chatDifficulty: String): Unit {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        val readingChatsRouterInput: ReadingChatsRouterInput = router
        if (readingChatsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        readingChatsRouterInput = null
        readingChatsRouterInput.openFeedbackModal(feedbackKind, chatId, chatDifficulty)
    }
    fun displayPaywall(): Unit {
        val readingChatsRouterInput: ReadingChatsRouterInput = router
        if (readingChatsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        readingChatsRouterInput = null
        readingChatsRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val readingChatsRouterInput: ReadingChatsRouterInput = router
        if (readingChatsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        readingChatsRouterInput = null
        readingChatsRouterInput.openWinbackOffer()
    }
    fun displayStartChatButton(buttonTextKey: Int, available: Boolean): Unit {
        val activityReadingChatsBinding: ActivityReadingChatsBinding = binding
        if (activityReadingChatsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding = null
        activityReadingChatsBinding.startChatButtonText.post(Runnable() {             override // java.lang.Runnable
        void run() {
        ReadingChatsActivity.displayStartChatButton$lambda$0(ReadingChatsActivity.this, buttonTextKey, available)
        })
    }
    private var activityReadingChatsBinding: ActivityReadingChatsBinding
    private var activityReadingChatsBinding2: ActivityReadingChatsBinding
    private var activityReadingChatsBinding3: ActivityReadingChatsBinding
    private var startChatButtonLockIcon: ImageView
    fun displayChatDifficultyTooltip(): Unit {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        val readingChatsActivity: ReadingChatsActivity = this
        val readingChatsActivity2: ReadingChatsActivity = this
        val activityReadingChatsBinding: ActivityReadingChatsBinding = binding
        if (activityReadingChatsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding = null
        val chatDifficultyButtonContainer: FrameLayout = activityReadingChatsBinding.chatDifficultyButtonContainer
        Intrinsics.checkNotNullExpressionValue(chatDifficultyButtonContainer, "chatDifficultyButtonContainer")
        ModalTextTooltip(readingChatsActivity, readingChatsActivity2, chatDifficultyButtonContainer, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.chats_list_difficulty_hint).show()
    }
    fun onResume(): Unit {
        super.onResume()
        val activityReadingChatsBinding: ActivityReadingChatsBinding = binding
        val readingChatsInteractorInput: ReadingChatsInteractorInput = null
        if (activityReadingChatsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding = null
        val partnersRecyclerView: RecyclerView = activityReadingChatsBinding.partnersRecyclerView
        Intrinsics.checkNotNullExpressionValue(partnersRecyclerView, "partnersRecyclerView")
        val recyclerView: RecyclerView = partnersRecyclerView
        val layoutParams: LayoutParams = recyclerView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = ContextExtKt.getFullScreenSize(this).getWidth()
        recyclerView.setLayoutParams(layoutParams)
        val activityReadingChatsBinding2: ActivityReadingChatsBinding = binding
        if (activityReadingChatsBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReadingChatsBinding2 = null
        playVideo(activityReadingChatsBinding2.chatPreviewPager.getCurrentItem())
        val readingChatsInteractorInput2: ReadingChatsInteractorInput = interactor
        if (readingChatsInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        readingChatsInteractorInput = readingChatsInteractorInput2
        readingChatsInteractorInput.onResume()
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    fun onPause(): Unit {
        super.onPause()
        stopVideo()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        player = null
    }
}

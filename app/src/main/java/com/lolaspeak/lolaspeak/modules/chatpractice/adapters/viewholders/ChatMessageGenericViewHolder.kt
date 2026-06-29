package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView;
import com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: ChatMessageGenericViewHolder.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001HB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020#H\u0002J\b\u0010+\u001a\u00020#H\u0002J\u0010\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020#H\u0002J\b\u00100\u001a\u00020#H\u0002J\u0010\u00101\u001a\u00020#2\u0006\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u00020\u0018H\u0002J\"\u00105\u001a\u00020#2\u0006\u00102\u001a\u0002032\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020#\u0018\u000107H\u0002J\b\u00108\u001a\u00020#H\u0002J\b\u00109\u001a\u00020#H\u0002J\u0010\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020\u0018H\u0002J&\u0010<\u001a\u00020#2\u0006\u0010;\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00182\f\u0010>\u001a\b\u0012\u0004\u0012\u00020#07H\u0002J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020\u0018H\u0016J\u0010\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020\u001aH\u0016J\b\u0010C\u001a\u00020#H\u0002J\b\u0010D\u001a\u00020#H\u0002J\b\u0010E\u001a\u00020#H\u0002J\b\u0010F\u001a\u00020#H\u0002J\b\u0010G\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\r\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/ChatMessageGenericViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$TranslatableChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$EnabledStateChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$StopPlayingChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ShowAudioOnlyChatItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatMessageGenericItemBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatMessageGenericItemBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "partnerBackground", "Landroid/graphics/drawable/Drawable;", "userBackground", "subtitlesViews", "", "Landroid/widget/TextView;", "Lkotlin/jvm/internal/EnhancedNullability;", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "currentAlignedTextItem", "Lcom/lolaspeak/lolaspeak/networking/model/common/AlignedTextItem;", "currentSubtitlesLine", "", "isPlayingVideo", "", "()Z", "isAudioPlaying", "audioPlayer", "Landroid/media/MediaPlayer;", "mainHandler", "Landroid/os/Handler;", "translationButtonHold", "onTranslationReady", "", "onVideoCompleted", "onPlayVideoClick", "bind", "onPositionChanged", "position", "", "onSpeedButtonClick", "onCloseButtonClick", "applyMessagePlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "playItemVideo", "resetSubtitles", "setViewState", "state", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;", "getMediaPlayerMinimizedPositionX", "animateViewState", "complete", "Lkotlin/Function0;", "showTextMessageContainer", "hideTextMessageContainer", "animateSubtitlesSizeTo", "targetSize", "animatePlayerSizeTo", "targetX", "doOnEnd", "stopPlaying", "excludingIndex", "setEnabledState", "enabled", "toggleUserAudio", "playAudio", "stopAudio", "updateMediaButtonState", "updateShowAudioOnlyState", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatMessageGenericViewHolder extends ChatMessageAdapter.ChatItemViewHolder implements ChatMessageAdapter.TranslatableChatItemViewHolder, ChatMessageAdapter.EnabledStateChatItemViewHolder, ChatMessageAdapter.StopPlayingChatItemViewHolder, ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder {
    private static final float INITIAL_PLAYER_SIZE = 64.0f;
    private static final float LARGE_PLAYER_X = 12.0f;
    private static final float MINIMIZED_PLAYER_SIZE = 64.0f;
    private static final float SUBTITLES_CONTAINER_SIZE = 86.0f;
    private final ChatMessageAdapter adapter;
    private MediaPlayer audioPlayer;
    private final ChatMessageGenericItemBinding binding;
    private AlignedTextItem currentAlignedTextItem;
    private int currentSubtitlesLine;
    private boolean isAudioPlaying;
    private ChatMessageItem item;
    private final Handler mainHandler;
    private final Drawable partnerBackground;
    private final List<TextView> subtitlesViews;
    private boolean translationButtonHold;
    private final Drawable userBackground;

    /* compiled from: ChatMessageGenericViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MessageViewState.values().length];
            try {
                iArr[MessageViewState.LARGE_VIDEO_PLAYER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MessageViewState.MINIMIZED_VIDEO_PLAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChatMessageGenericViewHolder(final com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding r7, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r8) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    public final boolean isPlayingVideo() {
        if (this.binding.mediaPlayer.isPlaying()) {
            return true;
        }
        ChatMessageItem chatMessageItem = this.item;
        return (chatMessageItem != null ? chatMessageItem.getCurrentState() : null) == MessageViewState.LARGE_VIDEO_PLAYER;
    }

    static final Unit lambda$0$0(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        RoundMediaPlayer mediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
        Intrinsics.checkNotNullExpressionValue(mediaPlayer, "mediaPlayer");
        ViewExtKt.performHapticFeedback(mediaPlayer);
        chatMessageGenericViewHolder.onVideoCompleted();
        return Unit.INSTANCE;
    }

    static final void lambda$0$1(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, View view) {
        LinearLayout playMediaButton = chatMessageGenericItemBinding.playMediaButton;
        Intrinsics.checkNotNullExpressionValue(playMediaButton, "playMediaButton");
        ViewExtKt.performHapticFeedback(playMediaButton);
        ChatMessageItem chatMessageItem = chatMessageGenericViewHolder.item;
        String videoSource = chatMessageItem != null ? chatMessageItem.getVideoSource() : null;
        if (videoSource == null || videoSource.length() == 0) {
            chatMessageGenericViewHolder.toggleUserAudio();
        } else {
            chatMessageGenericViewHolder.onPlayVideoClick();
        }
    }

    static final void lambda$0$2(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, View view) {
        ImageButton favoritesButton = chatMessageGenericItemBinding.favoritesButton;
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
        ViewExtKt.performHapticFeedback(favoritesButton);
        if (chatMessageGenericViewHolder.adapter.getInteractionsEnabled()) {
            chatMessageGenericViewHolder.adapter.getOnFavoritesClicked().invoke(Integer.valueOf(chatMessageGenericViewHolder.getBindingAdapterPosition()));
        }
    }

    static final void lambda$0$3(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, View view) {
        ImageButton grammarButton = chatMessageGenericItemBinding.grammarButton;
        Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton");
        ViewExtKt.performHapticFeedback(grammarButton);
        if (chatMessageGenericViewHolder.adapter.getInteractionsEnabled()) {
            chatMessageGenericViewHolder.adapter.getOnGrammarClicked().invoke(Integer.valueOf(chatMessageGenericViewHolder.getBindingAdapterPosition()));
        }
    }

    static final boolean lambda$0$4(ChatMessageGenericViewHolder chatMessageGenericViewHolder, ChatMessageGenericItemBinding chatMessageGenericItemBinding, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && chatMessageGenericViewHolder.adapter.getInteractionsEnabled()) {
            FrameLayout translateButton = chatMessageGenericItemBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton);
            chatMessageGenericViewHolder.translationButtonHold = true;
            ChatMessageItem chatMessageItem = chatMessageGenericViewHolder.item;
            String translation = chatMessageItem != null ? chatMessageItem.getTranslation() : null;
            if (translation == null || translation.length() == 0) {
                chatMessageGenericViewHolder.adapter.getOnTranslationRequested().invoke(Integer.valueOf(chatMessageGenericViewHolder.getBindingAdapterPosition()));
                chatMessageGenericItemBinding.translateAnimation.setAnimation("translation_downloading.json");
                chatMessageGenericItemBinding.translateAnimation.setRepeatMode(1);
                chatMessageGenericItemBinding.translateAnimation.setRepeatCount(-1);
                chatMessageGenericItemBinding.translateAnimation.playAnimation();
            } else {
                chatMessageGenericItemBinding.messageTextView.setVisibility(8);
                chatMessageGenericItemBinding.messageWaveContainer.setVisibility(8);
                chatMessageGenericItemBinding.translationTextView.setVisibility(0);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            FrameLayout translateButton2 = chatMessageGenericItemBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton2);
            chatMessageGenericViewHolder.translationButtonHold = false;
            chatMessageGenericViewHolder.updateShowAudioOnlyState();
            chatMessageGenericItemBinding.translationTextView.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    static final void lambda$0$5(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, View view) {
        ImageView speedButton = chatMessageGenericItemBinding.speedButton;
        Intrinsics.checkNotNullExpressionValue(speedButton, "speedButton");
        ViewExtKt.performHapticFeedback(speedButton);
        chatMessageGenericViewHolder.onSpeedButtonClick();
    }

    static final void lambda$0$6(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, View view) {
        ImageView closeButton = chatMessageGenericItemBinding.closeButton;
        Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
        ViewExtKt.performHapticFeedback(closeButton);
        chatMessageGenericViewHolder.onCloseButtonClick();
    }

    static final void lambda$0$7(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, View view) {
        FrameLayout messageWaveContainer = chatMessageGenericItemBinding.messageWaveContainer;
        Intrinsics.checkNotNullExpressionValue(messageWaveContainer, "messageWaveContainer");
        ViewExtKt.performHapticFeedback(messageWaveContainer);
        ChatMessageItem chatMessageItem = chatMessageGenericViewHolder.item;
        String videoSource = chatMessageItem != null ? chatMessageItem.getVideoSource() : null;
        if (videoSource == null || videoSource.length() == 0) {
            chatMessageGenericViewHolder.toggleUserAudio();
        } else {
            chatMessageGenericViewHolder.onPlayVideoClick();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.TranslatableChatItemViewHolder
    public void onTranslationReady() {
        ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        chatMessageGenericItemBinding.translateAnimation.cancelAnimation();
        chatMessageGenericItemBinding.translateAnimation.setAnimation("translation_downloaded_animation.json");
        chatMessageGenericItemBinding.translateAnimation.setRepeatCount(0);
        chatMessageGenericItemBinding.translateAnimation.playAnimation();
        ChatMessageItem chatMessageItem = this.item;
        String translation = chatMessageItem != null ? chatMessageItem.getTranslation() : null;
        if (translation == null || translation.length() == 0) {
            return;
        }
        TextView textView = chatMessageGenericItemBinding.translationTextView;
        ChatMessageItem chatMessageItem2 = this.item;
        textView.setText(chatMessageItem2 != null ? chatMessageItem2.getTranslation() : null);
        if (this.translationButtonHold) {
            chatMessageGenericItemBinding.messageTextView.setVisibility(8);
            chatMessageGenericItemBinding.messageWaveContainer.setVisibility(8);
            chatMessageGenericItemBinding.translationTextView.setVisibility(0);
        }
    }

    private final void onVideoCompleted() {
        resetSubtitles();
        animateViewState(MessageViewState.MINIMIZED_VIDEO_PLAYER, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onVideoCompleted$lambda$0;
                onVideoCompleted$lambda$0 = ChatMessageGenericViewHolder.onVideoCompleted$lambda$0(ChatMessageGenericViewHolder.this);
                return onVideoCompleted$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onVideoCompleted$lambda$0(final ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        chatMessageGenericViewHolder.binding.mediaPlayer.showCoverImage();
        chatMessageGenericViewHolder.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessageGenericViewHolder.onVideoCompleted$lambda$0$0(ChatMessageGenericViewHolder.this);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVideoCompleted$lambda$0$0(ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        chatMessageGenericViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(chatMessageGenericViewHolder.getBindingAdapterPosition()));
    }

    private final void onPlayVideoClick() {
        ChatMessageItem chatMessageItem = this.item;
        if ((chatMessageItem != null ? chatMessageItem.getCurrentState() : null) == MessageViewState.MINIMIZED_VIDEO_PLAYER && this.adapter.getInteractionsEnabled()) {
            this.adapter.getOnVideoClicked().invoke(Integer.valueOf(getBindingAdapterPosition()));
            this.mainHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessageGenericViewHolder.onPlayVideoClick$lambda$0(ChatMessageGenericViewHolder.this);
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlayVideoClick$lambda$0(final ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        chatMessageGenericViewHolder.animateViewState(MessageViewState.LARGE_VIDEO_PLAYER, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onPlayVideoClick$lambda$0$0;
                onPlayVideoClick$lambda$0$0 = ChatMessageGenericViewHolder.onPlayVideoClick$lambda$0$0(ChatMessageGenericViewHolder.this);
                return onPlayVideoClick$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPlayVideoClick$lambda$0$0(ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        chatMessageGenericViewHolder.playItemVideo();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        List<WordIndex> emptyList;
        Intrinsics.checkNotNullParameter(item, "item");
        final Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        this.item = item;
        final ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        chatMessageGenericItemBinding.messageTextView.setText(item.getText());
        chatMessageGenericItemBinding.translationTextView.setText(item.getTranslation());
        chatMessageGenericItemBinding.transcriptionView.clearFormatting();
        int i = 8;
        chatMessageGenericItemBinding.transcriptionView.setVisibility(8);
        boolean z = item.getContentType() == ChatPhraseContentType.FREE_SPEAKING;
        boolean z2 = item.getChatDifficulty() == ChatDifficulty.GUIDED_SPEAKING;
        chatMessageGenericItemBinding.translateButton.setVisibility((!(z && item.getTranslationsEnabled() && !item.isUserPhrase()) && (item.getTranslation().length() <= 0 || (item.isUserPhrase() && z2))) ? 8 : 0);
        chatMessageGenericItemBinding.translateAnimation.cancelAnimation();
        if (z) {
            chatMessageGenericItemBinding.translateImage.setVisibility(8);
            chatMessageGenericItemBinding.translateAnimation.setVisibility(0);
            chatMessageGenericItemBinding.translateAnimation.setRepeatCount(0);
            if (item.getTranslation().length() > 0) {
                chatMessageGenericItemBinding.translateAnimation.setAnimation("translation_downloaded_static.json");
            } else {
                chatMessageGenericItemBinding.translateAnimation.setAnimation("translation_initial_static.json");
            }
        } else {
            chatMessageGenericItemBinding.translateImage.setVisibility(0);
            chatMessageGenericItemBinding.translateAnimation.setVisibility(8);
        }
        chatMessageGenericItemBinding.favoritesButton.setVisibility(item.getShowFavorites() ? 0 : 8);
        ImageButton imageButton = chatMessageGenericItemBinding.grammarButton;
        if (item.isUserPhrase() && ((z || z2) && item.getGrammarResult() != null)) {
            GrammarResult grammarResult = item.getGrammarResult();
            Intrinsics.checkNotNull(grammarResult);
            if (!grammarResult.isCorrectGrammar()) {
                i = 0;
            }
        }
        imageButton.setVisibility(i);
        setViewState(item.getCurrentState());
        if (item.isUserPhrase()) {
            if (z || z2) {
                TextView messageTextView = chatMessageGenericItemBinding.messageTextView;
                Intrinsics.checkNotNullExpressionValue(messageTextView, "messageTextView");
                String text = item.getText();
                GrammarResult grammarResult2 = item.getGrammarResult();
                if (grammarResult2 == null || (emptyList = grammarResult2.getMistakeIndices(item.getText())) == null) {
                    emptyList = CollectionsKt.emptyList();
                }
                TextViewExtKt.setText(messageTextView, text, emptyList, R.color.new_chats_error);
            } else if (item.getContentType() == ChatPhraseContentType.SPEECH_RECOGNITION) {
                TextView messageTextView2 = chatMessageGenericItemBinding.messageTextView;
                Intrinsics.checkNotNullExpressionValue(messageTextView2, "messageTextView");
                TextViewExtKt.setText(messageTextView2, item.getText(), item.getRecognizedIndices(), R.color.warnings_green);
            }
            if (item.getContentType() == ChatPhraseContentType.PRONUNCIATION && item.getPronunciationResult() != null) {
                PronunciationTranscriptionView pronunciationTranscriptionView = chatMessageGenericItemBinding.transcriptionView;
                ProcessedPronunciationResult pronunciationResult = item.getPronunciationResult();
                Intrinsics.checkNotNull(pronunciationResult);
                pronunciationTranscriptionView.setPronunciationResult(pronunciationResult);
                chatMessageGenericItemBinding.transcriptionView.setVisibility(0);
            }
            if (item.getContentType() == ChatPhraseContentType.LINKING) {
                TextView messageTextView3 = chatMessageGenericItemBinding.messageTextView;
                Intrinsics.checkNotNullExpressionValue(messageTextView3, "messageTextView");
                TextViewExtKt.setLinkingResult(messageTextView3, item.getQuality() == 100.0f);
            }
            chatMessageGenericItemBinding.textMessageContainer.setBackground(this.userBackground);
            ConstraintLayout textMessageContainer = chatMessageGenericItemBinding.textMessageContainer;
            Intrinsics.checkNotNullExpressionValue(textMessageContainer, "textMessageContainer");
            ConstraintLayout constraintLayout = textMessageContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.setMarginStart(this.adapter.getDp40());
            layoutParams3.setMarginEnd(this.adapter.getDp24());
            constraintLayout.setLayoutParams(layoutParams2);
            if (item.getCoverImage().length() > 0) {
                ImageView maskedCoverImage = chatMessageGenericItemBinding.maskedCoverImage;
                Intrinsics.checkNotNullExpressionValue(maskedCoverImage, "maskedCoverImage");
                DownloadImageTask.execute$default(new DownloadImageTask(maskedCoverImage), item.getCoverImage(), false, null, 4, null);
                RoundMediaPlayer mediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
                Intrinsics.checkNotNullExpressionValue(mediaPlayer, "mediaPlayer");
                RoundMediaPlayer.setCoverImage$default(mediaPlayer, item.getCoverImage(), null, 2, null);
            }
            chatMessageGenericItemBinding.mediaPlayer.showCoverImage();
            chatMessageGenericItemBinding.mediaPlayer.setOnPositionListener(null);
            applyMessagePlaybackSpeed(ChatMessagePlaybackSpeed.NORMAL);
            return;
        }
        chatMessageGenericItemBinding.textMessageContainer.setBackground(this.partnerBackground);
        ConstraintLayout textMessageContainer2 = chatMessageGenericItemBinding.textMessageContainer;
        Intrinsics.checkNotNullExpressionValue(textMessageContainer2, "textMessageContainer");
        ConstraintLayout constraintLayout2 = textMessageContainer2;
        ViewGroup.LayoutParams layoutParams4 = constraintLayout2.getLayoutParams();
        if (layoutParams4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5;
        layoutParams6.setMarginStart(this.adapter.getDp24());
        layoutParams6.setMarginEnd(this.adapter.getDp40());
        constraintLayout2.setLayoutParams(layoutParams5);
        ImageView maskedCoverImage2 = chatMessageGenericItemBinding.maskedCoverImage;
        Intrinsics.checkNotNullExpressionValue(maskedCoverImage2, "maskedCoverImage");
        DownloadImageTask.execute$default(new DownloadImageTask(maskedCoverImage2), item.getCoverImage(), false, null, 4, null);
        chatMessageGenericItemBinding.mediaPlayer.setCoverImage(item.getCoverImage(), new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit bind$lambda$0$2;
                bind$lambda$0$2 = ChatMessageGenericViewHolder.bind$lambda$0$2(ChatMessageGenericItemBinding.this, this, context);
                return bind$lambda$0$2;
            }
        });
        chatMessageGenericItemBinding.mediaPlayer.setOnPositionListener(new ChatMessageGenericViewHolder$bind$1$4(this));
        applyMessagePlaybackSpeed(this.adapter.getCurrentPlaybackSpeed());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0$2(ChatMessageGenericItemBinding chatMessageGenericItemBinding, final ChatMessageGenericViewHolder chatMessageGenericViewHolder, Context context) {
        chatMessageGenericItemBinding.mediaPlayer.showCoverImage();
        ChatMessageItem chatMessageItem = chatMessageGenericViewHolder.item;
        if (chatMessageItem != null && chatMessageItem.getAutoplay()) {
            chatMessageGenericItemBinding.textMessageContainer.setVisibility(8);
            chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4);
            chatMessageGenericItemBinding.mediaPlayer.setVisibility(0);
            int dip2px = UIHelper.dip2px(context, 64.0f);
            RoundMediaPlayer roundMediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
            float width = (ContextExtKt.getFullScreenSize(context).getWidth() - dip2px) / 2.0f;
            Intrinsics.checkNotNullExpressionValue(chatMessageGenericViewHolder.itemView.getResources(), "getResources(...)");
            roundMediaPlayer.setTranslationX(width * ResourcesExtKt.getLayoutDirectionSign(r0));
            RoundMediaPlayer mediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
            Intrinsics.checkNotNullExpressionValue(mediaPlayer, "mediaPlayer");
            RoundMediaPlayer roundMediaPlayer2 = mediaPlayer;
            if (roundMediaPlayer2.isLaidOut() && !roundMediaPlayer2.isLayoutRequested()) {
                chatMessageGenericViewHolder.animateViewState(MessageViewState.LARGE_VIDEO_PLAYER, new ChatMessageGenericViewHolder$bind$1$3$1$1(chatMessageGenericViewHolder));
            } else {
                roundMediaPlayer2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$bind$lambda$0$2$$inlined$doOnLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        view.removeOnLayoutChangeListener(this);
                        ChatMessageGenericViewHolder.this.animateViewState(MessageViewState.LARGE_VIDEO_PLAYER, new ChatMessageGenericViewHolder$bind$1$3$1$1(ChatMessageGenericViewHolder.this));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPositionChanged(float position) {
        Object obj;
        Object obj2;
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem == null || chatMessageItem.getAlignedTextItems().isEmpty()) {
            return;
        }
        Iterator<T> it = chatMessageItem.getAlignedTextItems().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            AlignedTextItem alignedTextItem = (AlignedTextItem) obj2;
            if (alignedTextItem.getStart() < position && alignedTextItem.getEnd() > position) {
                break;
            }
        }
        AlignedTextItem alignedTextItem2 = (AlignedTextItem) obj2;
        if (alignedTextItem2 == null || Intrinsics.areEqual(alignedTextItem2, this.currentAlignedTextItem)) {
            return;
        }
        this.currentAlignedTextItem = alignedTextItem2;
        Iterator<T> it2 = chatMessageItem.getMessageWords().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String lowerCase = ((String) next).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(new Regex("[.,:;?!]").replace(lowerCase, ""), alignedTextItem2.getWord())) {
                obj = next;
                break;
            }
        }
        String str = (String) obj;
        if (str != null) {
            TextView textView = this.subtitlesViews.get(this.currentSubtitlesLine);
            Intrinsics.checkNotNullExpressionValue(textView, "get(...)");
            TextView textView2 = textView;
            String str2 = ((Object) textView2.getText()) + " " + str;
            if (textView2.getPaint().measureText(str2) < this.binding.subtitlesContainer.getWidth()) {
                textView2.setText(str2);
                return;
            }
            if (this.currentSubtitlesLine == 0) {
                this.currentSubtitlesLine = 1;
                this.subtitlesViews.get(1).setText(str);
                return;
            }
            this.currentSubtitlesLine = 0;
            Iterator<T> it3 = this.subtitlesViews.iterator();
            while (it3.hasNext()) {
                ((TextView) it3.next()).setText("");
            }
            this.subtitlesViews.get(this.currentSubtitlesLine).setText(str);
        }
    }

    private final void onSpeedButtonClick() {
        ChatMessagePlaybackSpeed chatMessagePlaybackSpeed;
        ChatMessageAdapter chatMessageAdapter = this.adapter;
        if (chatMessageAdapter.getCurrentPlaybackSpeed() == ChatMessagePlaybackSpeed.NORMAL) {
            chatMessagePlaybackSpeed = ChatMessagePlaybackSpeed.SLOW;
        } else {
            chatMessagePlaybackSpeed = ChatMessagePlaybackSpeed.NORMAL;
        }
        chatMessageAdapter.setCurrentPlaybackSpeed(chatMessagePlaybackSpeed);
        applyMessagePlaybackSpeed(this.adapter.getCurrentPlaybackSpeed());
        this.adapter.getOnPlaybackSpeedChanged().invoke(this.adapter.getCurrentPlaybackSpeed());
    }

    private final void onCloseButtonClick() {
        this.binding.mediaPlayer.stop();
        onVideoCompleted();
    }

    private final void applyMessagePlaybackSpeed(ChatMessagePlaybackSpeed speed) {
        this.binding.speedButton.setImageResource(speed.getIcon());
        this.binding.mediaPlayer.setPlaybackSpeed(speed.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playItemVideo() {
        resetSubtitles();
        ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null) {
            Intrinsics.checkNotNull(chatMessageItem);
            if (chatMessageItem.getVideoSource().length() > 0) {
                RoundMediaPlayer roundMediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
                ChatMessageItem chatMessageItem2 = this.item;
                Intrinsics.checkNotNull(chatMessageItem2);
                roundMediaPlayer.setMediaItem(chatMessageItem2.getVideoSource(), RoundMediaPlayer.MediaType.VIDEO);
            } else {
                RoundMediaPlayer roundMediaPlayer2 = chatMessageGenericItemBinding.mediaPlayer;
                ChatMessageItem chatMessageItem3 = this.item;
                Intrinsics.checkNotNull(chatMessageItem3);
                roundMediaPlayer2.setMediaItem(chatMessageItem3.getAudioSource(), RoundMediaPlayer.MediaType.AUDIO);
            }
            chatMessageGenericItemBinding.mediaPlayer.play();
        }
    }

    private final void resetSubtitles() {
        Iterator<T> it = this.subtitlesViews.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setText("");
        }
        this.currentAlignedTextItem = null;
        this.currentSubtitlesLine = 0;
    }

    private final void setViewState(MessageViewState state) {
        int dip2px;
        int width;
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null) {
            chatMessageItem.setCurrentState(state);
        }
        ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            chatMessageGenericItemBinding.speedButton.setVisibility(0);
            chatMessageGenericItemBinding.closeButton.setVisibility(0);
            chatMessageGenericItemBinding.textMessageContainer.setVisibility(8);
            chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4);
            chatMessageGenericItemBinding.mediaPlayer.setVisibility(0);
            dip2px = UIHelper.dip2px(context, LARGE_PLAYER_X);
            width = ContextExtKt.getFullScreenSize(context).getWidth() - (dip2px * 2);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            chatMessageGenericItemBinding.speedButton.setVisibility(8);
            chatMessageGenericItemBinding.closeButton.setVisibility(8);
            ChatMessageItem chatMessageItem2 = this.item;
            if (chatMessageItem2 != null && chatMessageItem2.getAutoplay()) {
                ChatMessageItem chatMessageItem3 = this.item;
                if ((chatMessageItem3 != null ? chatMessageItem3.getContentType() : null) != ChatPhraseContentType.FREE_SPEAKING) {
                    chatMessageGenericItemBinding.textMessageContainer.setVisibility(8);
                    chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4);
                    chatMessageGenericItemBinding.mediaPlayer.setVisibility(0);
                    dip2px = getMediaPlayerMinimizedPositionX();
                    width = UIHelper.dip2px(context, 64.0f);
                }
            }
            chatMessageGenericItemBinding.textMessageContainer.setVisibility(0);
            chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(0);
            chatMessageGenericItemBinding.mediaPlayer.setVisibility(8);
            dip2px = getMediaPlayerMinimizedPositionX();
            width = UIHelper.dip2px(context, 64.0f);
        }
        RoundMediaPlayer mediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
        Intrinsics.checkNotNullExpressionValue(mediaPlayer, "mediaPlayer");
        RoundMediaPlayer roundMediaPlayer = mediaPlayer;
        ViewGroup.LayoutParams layoutParams = roundMediaPlayer.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = width;
            layoutParams.height = width;
            roundMediaPlayer.setLayoutParams(layoutParams);
            RoundMediaPlayer roundMediaPlayer2 = chatMessageGenericItemBinding.mediaPlayer;
            Intrinsics.checkNotNullExpressionValue(this.itemView.getResources(), "getResources(...)");
            roundMediaPlayer2.setTranslationX(dip2px * ResourcesExtKt.getLayoutDirectionSign(r3));
            LinearLayout subtitlesContainer = chatMessageGenericItemBinding.subtitlesContainer;
            Intrinsics.checkNotNullExpressionValue(subtitlesContainer, "subtitlesContainer");
            LinearLayout linearLayout = subtitlesContainer;
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -3;
                linearLayout.setLayoutParams(layoutParams2);
                ChatMessageItem chatMessageItem4 = this.item;
                String videoSource = chatMessageItem4 != null ? chatMessageItem4.getVideoSource() : null;
                if (videoSource == null || videoSource.length() == 0) {
                    chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(8);
                    chatMessageGenericItemBinding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy);
                    LinearLayout playMediaButton = chatMessageGenericItemBinding.playMediaButton;
                    Intrinsics.checkNotNullExpressionValue(playMediaButton, "playMediaButton");
                    LinearLayout linearLayout2 = playMediaButton;
                    ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
                    if (layoutParams3 != null) {
                        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                        layoutParams4.width = 0;
                        linearLayout2.setLayoutParams(layoutParams4);
                        ImageButton favoritesButton = chatMessageGenericItemBinding.favoritesButton;
                        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
                        ImageButton imageButton = favoritesButton;
                        ViewGroup.LayoutParams layoutParams5 = imageButton.getLayoutParams();
                        if (layoutParams5 != null) {
                            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                            layoutParams6.width = 0;
                            imageButton.setLayoutParams(layoutParams6);
                            ImageButton grammarButton = chatMessageGenericItemBinding.grammarButton;
                            Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton");
                            ImageButton imageButton2 = grammarButton;
                            ViewGroup.LayoutParams layoutParams7 = imageButton2.getLayoutParams();
                            if (layoutParams7 != null) {
                                ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
                                layoutParams8.width = 0;
                                imageButton2.setLayoutParams(layoutParams8);
                                FrameLayout translateButton = chatMessageGenericItemBinding.translateButton;
                                Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
                                FrameLayout frameLayout = translateButton;
                                ViewGroup.LayoutParams layoutParams9 = frameLayout.getLayoutParams();
                                if (layoutParams9 != null) {
                                    ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
                                    layoutParams10.width = 0;
                                    frameLayout.setLayoutParams(layoutParams10);
                                    ConstraintLayout textMessageButtonsContainer = chatMessageGenericItemBinding.textMessageButtonsContainer;
                                    Intrinsics.checkNotNullExpressionValue(textMessageButtonsContainer, "textMessageButtonsContainer");
                                    ConstraintLayout constraintLayout = textMessageButtonsContainer;
                                    ViewGroup.LayoutParams layoutParams11 = constraintLayout.getLayoutParams();
                                    if (layoutParams11 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                    }
                                    ConstraintLayout.LayoutParams layoutParams12 = (ConstraintLayout.LayoutParams) layoutParams11;
                                    ConstraintLayout.LayoutParams layoutParams13 = layoutParams12;
                                    layoutParams13.setMarginStart(this.adapter.getDp8());
                                    layoutParams13.setMarginEnd(this.adapter.getDp8());
                                    constraintLayout.setLayoutParams(layoutParams12);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                } else {
                    chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(0);
                    chatMessageGenericItemBinding.playMediaImage.setImageResource(R.drawable.ic_play_round_glassy);
                    LinearLayout playMediaButton2 = chatMessageGenericItemBinding.playMediaButton;
                    Intrinsics.checkNotNullExpressionValue(playMediaButton2, "playMediaButton");
                    LinearLayout linearLayout3 = playMediaButton2;
                    ViewGroup.LayoutParams layoutParams14 = linearLayout3.getLayoutParams();
                    if (layoutParams14 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams15 = (ConstraintLayout.LayoutParams) layoutParams14;
                    layoutParams15.width = this.adapter.getDp96();
                    linearLayout3.setLayoutParams(layoutParams15);
                    ImageButton favoritesButton2 = chatMessageGenericItemBinding.favoritesButton;
                    Intrinsics.checkNotNullExpressionValue(favoritesButton2, "favoritesButton");
                    ImageButton imageButton3 = favoritesButton2;
                    ViewGroup.LayoutParams layoutParams16 = imageButton3.getLayoutParams();
                    if (layoutParams16 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams17 = (ConstraintLayout.LayoutParams) layoutParams16;
                    layoutParams17.width = this.adapter.getDp64();
                    imageButton3.setLayoutParams(layoutParams17);
                    ImageButton grammarButton2 = chatMessageGenericItemBinding.grammarButton;
                    Intrinsics.checkNotNullExpressionValue(grammarButton2, "grammarButton");
                    ImageButton imageButton4 = grammarButton2;
                    ViewGroup.LayoutParams layoutParams18 = imageButton4.getLayoutParams();
                    if (layoutParams18 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams19 = (ConstraintLayout.LayoutParams) layoutParams18;
                    layoutParams19.width = this.adapter.getDp64();
                    imageButton4.setLayoutParams(layoutParams19);
                    FrameLayout translateButton2 = chatMessageGenericItemBinding.translateButton;
                    Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton");
                    FrameLayout frameLayout2 = translateButton2;
                    ViewGroup.LayoutParams layoutParams20 = frameLayout2.getLayoutParams();
                    if (layoutParams20 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams21 = (ConstraintLayout.LayoutParams) layoutParams20;
                    layoutParams21.width = this.adapter.getDp64();
                    frameLayout2.setLayoutParams(layoutParams21);
                    ConstraintLayout textMessageButtonsContainer2 = chatMessageGenericItemBinding.textMessageButtonsContainer;
                    Intrinsics.checkNotNullExpressionValue(textMessageButtonsContainer2, "textMessageButtonsContainer");
                    ConstraintLayout constraintLayout2 = textMessageButtonsContainer2;
                    ViewGroup.LayoutParams layoutParams22 = constraintLayout2.getLayoutParams();
                    if (layoutParams22 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams23 = (ConstraintLayout.LayoutParams) layoutParams22;
                    ConstraintLayout.LayoutParams layoutParams24 = layoutParams23;
                    layoutParams24.setMarginStart(0);
                    layoutParams24.setMarginEnd(0);
                    constraintLayout2.setLayoutParams(layoutParams23);
                }
                resetSubtitles();
                setEnabledState(this.adapter.getIsEnabled());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final int getMediaPlayerMinimizedPositionX() {
        Context context = this.itemView.getContext();
        ChatMessageItem chatMessageItem = this.item;
        int dp24 = (chatMessageItem == null || !chatMessageItem.isUserPhrase()) ? this.adapter.getDp24() : this.adapter.getDp40();
        ChatMessageItem chatMessageItem2 = this.item;
        int dp40 = (chatMessageItem2 == null || !chatMessageItem2.isUserPhrase()) ? this.adapter.getDp40() : this.adapter.getDp24();
        Intrinsics.checkNotNull(context);
        int width = (ContextExtKt.getFullScreenSize(context).getWidth() - dp24) - dp40;
        ImageButton favoritesButton = this.binding.favoritesButton;
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
        int i = (favoritesButton.getVisibility() == 0 ? 1 : 0) + 1;
        ImageButton grammarButton = this.binding.grammarButton;
        Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton");
        int i2 = i + (grammarButton.getVisibility() == 0 ? 1 : 0);
        FrameLayout translateButton = this.binding.translateButton;
        Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
        int i3 = i2 + (translateButton.getVisibility() == 0 ? 1 : 0);
        return dp24 + ((width - (this.adapter.getDp96() + ((i3 - 1) * this.adapter.getDp64()))) / (i3 + 1)) + ((this.adapter.getDp96() - (this.adapter.getDp64() * 2)) / 2) + UIHelper.dip2px(context, 18.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void animateViewState$default(ChatMessageGenericViewHolder chatMessageGenericViewHolder, MessageViewState messageViewState, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        chatMessageGenericViewHolder.animateViewState(messageViewState, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateViewState(final MessageViewState state, final Function0<Unit> complete) {
        int dip2px;
        ChatMessageItem chatMessageItem;
        List<AlignedTextItem> alignedTextItems;
        int i;
        ChatMessageItem chatMessageItem2;
        List<AlignedTextItem> alignedTextItems2;
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        ChatMessageItem chatMessageItem3 = this.item;
        if (chatMessageItem3 != null) {
            chatMessageItem3.setCurrentState(state);
        }
        final ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        int i2 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i2 == 1) {
            hideTextMessageContainer();
            chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4);
            chatMessageGenericItemBinding.mediaPlayer.setVisibility(0);
            dip2px = UIHelper.dip2px(context, LARGE_PLAYER_X);
            int width = ContextExtKt.getFullScreenSize(context).getWidth() - (dip2px * 2);
            ChatMessageItem chatMessageItem4 = this.item;
            if ((chatMessageItem4 == null || !chatMessageItem4.isUserPhrase()) && ((chatMessageItem = this.item) == null || !chatMessageItem.getShowAudioOnly())) {
                ChatMessageItem chatMessageItem5 = this.item;
                if (chatMessageItem5 != null && (alignedTextItems = chatMessageItem5.getAlignedTextItems()) != null && (!alignedTextItems.isEmpty())) {
                    animateSubtitlesSizeTo(UIHelper.dip2px(context, SUBTITLES_CONTAINER_SIZE));
                }
                applyMessagePlaybackSpeed(this.adapter.getCurrentPlaybackSpeed());
            }
            i = width;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            showTextMessageContainer();
            chatMessageGenericItemBinding.speedButton.setVisibility(8);
            chatMessageGenericItemBinding.closeButton.setVisibility(8);
            dip2px = getMediaPlayerMinimizedPositionX();
            i = UIHelper.dip2px(context, 64.0f);
            ChatMessageItem chatMessageItem6 = this.item;
            if ((chatMessageItem6 == null || !chatMessageItem6.isUserPhrase()) && (chatMessageItem2 = this.item) != null && (alignedTextItems2 = chatMessageItem2.getAlignedTextItems()) != null && (!alignedTextItems2.isEmpty())) {
                animateSubtitlesSizeTo(0);
            }
        }
        animatePlayerSizeTo(i, dip2px, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit animateViewState$lambda$0$0;
                animateViewState$lambda$0$0 = ChatMessageGenericViewHolder.animateViewState$lambda$0$0(MessageViewState.this, chatMessageGenericItemBinding, this, complete);
                return animateViewState$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateViewState$lambda$0$0(MessageViewState messageViewState, ChatMessageGenericItemBinding chatMessageGenericItemBinding, ChatMessageGenericViewHolder chatMessageGenericViewHolder, Function0 function0) {
        int i = WhenMappings.$EnumSwitchMapping$0[messageViewState.ordinal()];
        if (i == 1) {
            ChatMessageItem chatMessageItem = chatMessageGenericViewHolder.item;
            if (chatMessageItem == null || !chatMessageItem.isUserPhrase()) {
                chatMessageGenericItemBinding.speedButton.setVisibility(0);
            }
            chatMessageGenericItemBinding.closeButton.setVisibility(0);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(0);
            chatMessageGenericItemBinding.mediaPlayer.setVisibility(8);
        }
        if (function0 != null) {
            function0.invoke();
        }
        chatMessageGenericViewHolder.adapter.getOnAnimationCompleted().invoke(Integer.valueOf(chatMessageGenericViewHolder.getBindingAdapterPosition()), messageViewState);
        return Unit.INSTANCE;
    }

    private final void showTextMessageContainer() {
        ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        chatMessageGenericItemBinding.textMessageContainer.setAlpha(0.0f);
        chatMessageGenericItemBinding.textMessageContainer.setScaleX(0.7f);
        chatMessageGenericItemBinding.textMessageContainer.setScaleY(0.7f);
        chatMessageGenericItemBinding.textMessageContainer.setPivotX(0.0f);
        chatMessageGenericItemBinding.textMessageContainer.setPivotY(chatMessageGenericItemBinding.textMessageContainer.getHeight());
        chatMessageGenericItemBinding.textMessageContainer.setVisibility(0);
        chatMessageGenericItemBinding.textMessageContainer.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).withLayer().start();
    }

    private final void hideTextMessageContainer() {
        final ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        chatMessageGenericItemBinding.textMessageContainer.setPivotX(0.0f);
        chatMessageGenericItemBinding.textMessageContainer.setPivotY(chatMessageGenericItemBinding.textMessageContainer.getHeight());
        chatMessageGenericItemBinding.textMessageContainer.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(300L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessageGenericViewHolder.hideTextMessageContainer$lambda$0$0(ChatMessageGenericItemBinding.this);
            }
        }).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideTextMessageContainer$lambda$0$0(ChatMessageGenericItemBinding chatMessageGenericItemBinding) {
        chatMessageGenericItemBinding.textMessageContainer.setVisibility(8);
    }

    private final void animateSubtitlesSizeTo(int targetSize) {
        ValueAnimator ofInt = ValueAnimator.ofInt(this.binding.subtitlesContainer.getHeight(), targetSize);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ChatMessageGenericViewHolder.animateSubtitlesSizeTo$lambda$0(ChatMessageGenericViewHolder.this, valueAnimator);
            }
        });
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateSubtitlesSizeTo$lambda$0(ChatMessageGenericViewHolder chatMessageGenericViewHolder, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        LinearLayout subtitlesContainer = chatMessageGenericViewHolder.binding.subtitlesContainer;
        Intrinsics.checkNotNullExpressionValue(subtitlesContainer, "subtitlesContainer");
        LinearLayout linearLayout = subtitlesContainer;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = intValue;
            linearLayout.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void animatePlayerSizeTo(int targetSize, int targetX, final Function0<Unit> doOnEnd) {
        final ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        ValueAnimator ofInt = ValueAnimator.ofInt(chatMessageGenericItemBinding.mediaPlayer.getWidth(), targetSize);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ChatMessageGenericViewHolder.animatePlayerSizeTo$lambda$0$0(ChatMessageGenericItemBinding.this, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(ofInt);
        ofInt.addListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$animatePlayerSizeTo$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Function0.this.invoke();
            }
        });
        ofInt.start();
        ViewPropertyAnimator interpolator = chatMessageGenericItemBinding.mediaPlayer.animate().setDuration(300L).setInterpolator(new LinearInterpolator());
        Intrinsics.checkNotNullExpressionValue(this.itemView.getResources(), "getResources(...)");
        interpolator.translationX(targetX * ResourcesExtKt.getLayoutDirectionSign(r5)).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animatePlayerSizeTo$lambda$0$0(ChatMessageGenericItemBinding chatMessageGenericItemBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        RoundMediaPlayer mediaPlayer = chatMessageGenericItemBinding.mediaPlayer;
        Intrinsics.checkNotNullExpressionValue(mediaPlayer, "mediaPlayer");
        RoundMediaPlayer roundMediaPlayer = mediaPlayer;
        ViewGroup.LayoutParams layoutParams = roundMediaPlayer.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = intValue;
            layoutParams.height = intValue;
            roundMediaPlayer.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.StopPlayingChatItemViewHolder
    public void stopPlaying(int excludingIndex) {
        if (excludingIndex != getBindingAdapterPosition()) {
            stopAudio();
            this.binding.mediaPlayer.stop();
            ChatMessageItem chatMessageItem = this.item;
            if ((chatMessageItem != null ? chatMessageItem.getCurrentState() : null) == MessageViewState.LARGE_VIDEO_PLAYER) {
                animateViewState(MessageViewState.MINIMIZED_VIDEO_PLAYER, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit stopPlaying$lambda$0;
                        stopPlaying$lambda$0 = ChatMessageGenericViewHolder.stopPlaying$lambda$0(ChatMessageGenericViewHolder.this);
                        return stopPlaying$lambda$0;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stopPlaying$lambda$0(ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        chatMessageGenericViewHolder.binding.mediaPlayer.stop();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.EnabledStateChatItemViewHolder
    public void setEnabledState(boolean enabled) {
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null) {
            boolean z = true;
            if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
                ChatMessageItem chatMessageItem2 = this.item;
                if ((chatMessageItem2 != null ? chatMessageItem2.getCurrentState() : null) == MessageViewState.MINIMIZED_VIDEO_PLAYER && !enabled) {
                    z = false;
                }
                ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
                chatMessageGenericItemBinding.maskedCoverImage.setAlpha(z ? 1.0f : 0.5f);
                chatMessageGenericItemBinding.playMediaButton.setAlpha(enabled ? 1.0f : 0.5f);
                chatMessageGenericItemBinding.favoritesButton.setAlpha(z ? 1.0f : 0.5f);
                chatMessageGenericItemBinding.grammarButton.setAlpha(z ? 1.0f : 0.5f);
                chatMessageGenericItemBinding.translateButton.setAlpha(z ? 1.0f : 0.5f);
            }
        }
    }

    private final void toggleUserAudio() {
        if (this.isAudioPlaying) {
            stopAudio();
        } else {
            playAudio();
        }
    }

    private final void playAudio() {
        String str;
        ChatMessageItem chatMessageItem = this.item;
        String audioSource = chatMessageItem != null ? chatMessageItem.getAudioSource() : null;
        if (!this.adapter.getInteractionsEnabled() || (str = audioSource) == null || str.length() == 0) {
            return;
        }
        this.adapter.getOnAudioPlay().invoke(Integer.valueOf(getBindingAdapterPosition()));
        this.isAudioPlaying = true;
        updateMediaButtonState();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.audioPlayer = mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda16
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                ChatMessageGenericViewHolder.playAudio$lambda$0(ChatMessageGenericViewHolder.this, mediaPlayer2);
            }
        });
        MediaPlayer mediaPlayer2 = this.audioPlayer;
        Intrinsics.checkNotNull(mediaPlayer2);
        mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda17
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                boolean playAudio$lambda$1;
                playAudio$lambda$1 = ChatMessageGenericViewHolder.playAudio$lambda$1(ChatMessageGenericViewHolder.this, mediaPlayer3, i, i2);
                return playAudio$lambda$1;
            }
        });
        MediaPlayer mediaPlayer3 = this.audioPlayer;
        Intrinsics.checkNotNull(mediaPlayer3);
        mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        try {
            MediaPlayer mediaPlayer4 = this.audioPlayer;
            Intrinsics.checkNotNull(mediaPlayer4);
            mediaPlayer4.setDataSource(audioSource);
            MediaPlayer mediaPlayer5 = this.audioPlayer;
            Intrinsics.checkNotNull(mediaPlayer5);
            mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda18
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer6) {
                    mediaPlayer6.start();
                }
            });
            MediaPlayer mediaPlayer6 = this.audioPlayer;
            Intrinsics.checkNotNull(mediaPlayer6);
            mediaPlayer6.prepareAsync();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playAudio$lambda$0(ChatMessageGenericViewHolder chatMessageGenericViewHolder, MediaPlayer mediaPlayer) {
        chatMessageGenericViewHolder.isAudioPlaying = false;
        chatMessageGenericViewHolder.updateMediaButtonState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playAudio$lambda$1(ChatMessageGenericViewHolder chatMessageGenericViewHolder, MediaPlayer mediaPlayer, int i, int i2) {
        chatMessageGenericViewHolder.isAudioPlaying = false;
        chatMessageGenericViewHolder.updateMediaButtonState();
        return false;
    }

    private final void stopAudio() {
        MediaPlayer mediaPlayer;
        this.isAudioPlaying = false;
        updateMediaButtonState();
        try {
            MediaPlayer mediaPlayer2 = this.audioPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = this.audioPlayer) != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer3 = this.audioPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.reset();
            }
            MediaPlayer mediaPlayer4 = this.audioPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
            }
            this.audioPlayer = null;
        } catch (Exception unused) {
            MediaPlayer mediaPlayer5 = this.audioPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
            }
            this.audioPlayer = null;
        } catch (Throwable th) {
            MediaPlayer mediaPlayer6 = this.audioPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.release();
            }
            this.audioPlayer = null;
            throw th;
        }
    }

    private final void updateMediaButtonState() {
        this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessageGenericViewHolder.updateMediaButtonState$lambda$0(ChatMessageGenericViewHolder.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMediaButtonState$lambda$0(ChatMessageGenericViewHolder chatMessageGenericViewHolder) {
        ChatMessageGenericItemBinding chatMessageGenericItemBinding = chatMessageGenericViewHolder.binding;
        if (chatMessageGenericViewHolder.isAudioPlaying) {
            chatMessageGenericItemBinding.playMediaImage.setImageResource(R.drawable.ic_sound_no_wave_glassy);
            chatMessageGenericItemBinding.playMediaAnimation.setVisibility(0);
            chatMessageGenericItemBinding.playMediaAnimation.playAnimation();
            chatMessageGenericItemBinding.messageWaveImage.setVisibility(8);
            chatMessageGenericItemBinding.messageWaveAnimation.setVisibility(0);
            chatMessageGenericItemBinding.messageWaveAnimation.playAnimation();
            return;
        }
        ChatMessageItem chatMessageItem = chatMessageGenericViewHolder.item;
        String videoSource = chatMessageItem != null ? chatMessageItem.getVideoSource() : null;
        if (videoSource == null || videoSource.length() == 0) {
            chatMessageGenericItemBinding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy);
        }
        chatMessageGenericItemBinding.playMediaAnimation.setVisibility(8);
        chatMessageGenericItemBinding.playMediaAnimation.pauseAnimation();
        chatMessageGenericItemBinding.playMediaAnimation.setProgress(0.0f);
        chatMessageGenericItemBinding.messageWaveImage.setVisibility(0);
        chatMessageGenericItemBinding.messageWaveAnimation.setVisibility(4);
        chatMessageGenericItemBinding.messageWaveAnimation.pauseAnimation();
        chatMessageGenericItemBinding.messageWaveAnimation.setProgress(0.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder
    public void updateShowAudioOnlyState() {
        ChatMessageGenericItemBinding chatMessageGenericItemBinding = this.binding;
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null && chatMessageItem.getShowAudioOnly()) {
            chatMessageGenericItemBinding.messageTextView.setVisibility(8);
            chatMessageGenericItemBinding.messageWaveContainer.setVisibility(0);
        } else {
            chatMessageGenericItemBinding.messageTextView.setVisibility(0);
            chatMessageGenericItemBinding.messageWaveContainer.setVisibility(8);
        }
    }
}

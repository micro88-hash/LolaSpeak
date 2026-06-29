package com.lolaspeak.lolaspeak.modules.chatpractice.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding;
import com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding;
import com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding;
import com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding;
import com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding;
import com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding;
import com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.GoalsAchievedViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatMessageAdapter.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 g2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\b`abcdefgBÈ\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0010\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0010\u00126\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\f0\u0017\u0012!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\f0\u0007\u0012!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0007\u0012!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0010\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b$\u0010%J\u0018\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\bH\u0016J\u0010\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bH\u0016J\u0018\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\bH\u0016J\u0010\u0010O\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u0003H\u0016J\u0010\u0010P\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u0003H\u0016J\u0010\u0010Q\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u0003H\u0016R,\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R,\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R,\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R,\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R,\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R,\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+RA\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\f0\u0017¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R,\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R,\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R,\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0011\u00108\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010;\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010:R\u0011\u0010=\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u0011\u0010?\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u0011\u0010A\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0011\u0010C\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u0011\u0010E\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bF\u0010:R\u0011\u0010R\u001a\u00020S8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u001a\u0010V\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010U\"\u0004\bW\u0010XR\u001a\u0010Y\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0011\u0010^\u001a\u00020S8F¢\u0006\u0006\u001a\u0004\b_\u0010U¨\u0006h"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "onAudioPlay", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "itemIndex", "", "onVideoClicked", "onMessagePlaybackCompleted", "onVideoPlay", "Lkotlin/Function0;", "onVideoPause", "onFavoritesClicked", "onGrammarClicked", "onTranslationRequested", "onAutoplayItemStarted", "onAnimationCompleted", "Lkotlin/Function2;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;", "state", "onWatchVideoPlay", "watchVideoId", "onPlaybackSpeedChanged", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "speed", "onTtsPlayRequested", "", "text", "onTtsStopRequested", "onFreeSpeakingPartnerAudioCompleted", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnAudioPlay", "()Lkotlin/jvm/functions/Function1;", "getOnVideoClicked", "getOnMessagePlaybackCompleted", "getOnVideoPlay", "()Lkotlin/jvm/functions/Function0;", "getOnVideoPause", "getOnFavoritesClicked", "getOnGrammarClicked", "getOnTranslationRequested", "getOnAutoplayItemStarted", "getOnAnimationCompleted", "()Lkotlin/jvm/functions/Function2;", "getOnWatchVideoPlay", "getOnPlaybackSpeedChanged", "getOnTtsPlayRequested", "getOnTtsStopRequested", "getOnFreeSpeakingPartnerAudioCompleted", "dp8", "getDp8", "()I", "dp16", "getDp16", "dp24", "getDp24", "dp40", "getDp40", "dp64", "getDp64", "dp96", "getDp96", "dp160", "getDp160", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemViewType", "position", "onBindViewHolder", "holder", "onViewDetachedFromWindow", "onViewAttachedToWindow", "onViewRecycled", "interactionsEnabled", "", "getInteractionsEnabled", "()Z", "isEnabled", "setEnabled", "(Z)V", "currentPlaybackSpeed", "getCurrentPlaybackSpeed", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "setCurrentPlaybackSpeed", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;)V", "hasMaximizedVideos", "getHasMaximizedVideos", "ChatItemViewHolder", "StopPlayingChatItemViewHolder", "EnabledStateChatItemViewHolder", "TranslatableChatItemViewHolder", "ShowAudioOnlyChatItemViewHolder", "TextToSpeechItemViewHolder", "ChatMessageDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatMessageAdapter extends ListAdapter<ChatMessageItem, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_FREE_SPEAKING_PARTNER = 7;
    private static final int ITEM_TYPE_GOALS_ACHIEVED = 6;
    private static final int ITEM_TYPE_PARTNER_GENERIC_MESSAGE = 1;
    private static final int ITEM_TYPE_PICTURE = 4;
    private static final int ITEM_TYPE_TEXT = 3;
    private static final int ITEM_TYPE_USER_GENERIC_MESSAGE = 0;
    private static final int ITEM_TYPE_VIDEO_LOOP = 5;
    private static final int ITEM_TYPE_WATCH_VIDEO = 2;
    private ChatMessagePlaybackSpeed currentPlaybackSpeed;
    private final int dp16;
    private final int dp160;
    private final int dp24;
    private final int dp40;
    private final int dp64;
    private final int dp8;
    private final int dp96;
    private boolean isEnabled;
    private final Function2<Integer, MessageViewState, Unit> onAnimationCompleted;
    private final Function1<Integer, Unit> onAudioPlay;
    private final Function0<Unit> onAutoplayItemStarted;
    private final Function1<Integer, Unit> onFavoritesClicked;
    private final Function0<Unit> onFreeSpeakingPartnerAudioCompleted;
    private final Function1<Integer, Unit> onGrammarClicked;
    private final Function1<Integer, Unit> onMessagePlaybackCompleted;
    private final Function1<ChatMessagePlaybackSpeed, Unit> onPlaybackSpeedChanged;
    private final Function1<Integer, Unit> onTranslationRequested;
    private final Function1<String, Unit> onTtsPlayRequested;
    private final Function0<Unit> onTtsStopRequested;
    private final Function1<Integer, Unit> onVideoClicked;
    private final Function0<Unit> onVideoPause;
    private final Function0<Unit> onVideoPlay;
    private final Function1<Integer, Unit> onWatchVideoPlay;

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$EnabledStateChatItemViewHolder;", "", "setEnabledState", "", "enabled", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface EnabledStateChatItemViewHolder {
        void setEnabledState(boolean enabled);
    }

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ShowAudioOnlyChatItemViewHolder;", "", "updateShowAudioOnlyState", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ShowAudioOnlyChatItemViewHolder {
        void updateShowAudioOnlyState();
    }

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$StopPlayingChatItemViewHolder;", "", "stopPlaying", "", "excludingIndex", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface StopPlayingChatItemViewHolder {
        void stopPlaying(int excludingIndex);
    }

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$TextToSpeechItemViewHolder;", "", "onTtsCompleted", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TextToSpeechItemViewHolder {
        void onTtsCompleted();
    }

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$TranslatableChatItemViewHolder;", "", "onTranslationReady", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TranslatableChatItemViewHolder {
        void onTranslationReady();
    }

    public final Function1<Integer, Unit> getOnAudioPlay() {
        return this.onAudioPlay;
    }

    public final Function1<Integer, Unit> getOnVideoClicked() {
        return this.onVideoClicked;
    }

    public final Function1<Integer, Unit> getOnMessagePlaybackCompleted() {
        return this.onMessagePlaybackCompleted;
    }

    public final Function0<Unit> getOnVideoPlay() {
        return this.onVideoPlay;
    }

    public final Function0<Unit> getOnVideoPause() {
        return this.onVideoPause;
    }

    public final Function1<Integer, Unit> getOnFavoritesClicked() {
        return this.onFavoritesClicked;
    }

    public final Function1<Integer, Unit> getOnGrammarClicked() {
        return this.onGrammarClicked;
    }

    public final Function1<Integer, Unit> getOnTranslationRequested() {
        return this.onTranslationRequested;
    }

    public final Function0<Unit> getOnAutoplayItemStarted() {
        return this.onAutoplayItemStarted;
    }

    public final Function2<Integer, MessageViewState, Unit> getOnAnimationCompleted() {
        return this.onAnimationCompleted;
    }

    public final Function1<Integer, Unit> getOnWatchVideoPlay() {
        return this.onWatchVideoPlay;
    }

    public final Function1<ChatMessagePlaybackSpeed, Unit> getOnPlaybackSpeedChanged() {
        return this.onPlaybackSpeedChanged;
    }

    public final Function1<String, Unit> getOnTtsPlayRequested() {
        return this.onTtsPlayRequested;
    }

    public final Function0<Unit> getOnTtsStopRequested() {
        return this.onTtsStopRequested;
    }

    public final Function0<Unit> getOnFreeSpeakingPartnerAudioCompleted() {
        return this.onFreeSpeakingPartnerAudioCompleted;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatMessageAdapter(Context context, Function1<? super Integer, Unit> onAudioPlay, Function1<? super Integer, Unit> onVideoClicked, Function1<? super Integer, Unit> onMessagePlaybackCompleted, Function0<Unit> onVideoPlay, Function0<Unit> onVideoPause, Function1<? super Integer, Unit> onFavoritesClicked, Function1<? super Integer, Unit> onGrammarClicked, Function1<? super Integer, Unit> onTranslationRequested, Function0<Unit> onAutoplayItemStarted, Function2<? super Integer, ? super MessageViewState, Unit> onAnimationCompleted, Function1<? super Integer, Unit> onWatchVideoPlay, Function1<? super ChatMessagePlaybackSpeed, Unit> onPlaybackSpeedChanged, Function1<? super String, Unit> onTtsPlayRequested, Function0<Unit> onTtsStopRequested, Function0<Unit> onFreeSpeakingPartnerAudioCompleted) {
        super(new ChatMessageDiffCallBack());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAudioPlay, "onAudioPlay");
        Intrinsics.checkNotNullParameter(onVideoClicked, "onVideoClicked");
        Intrinsics.checkNotNullParameter(onMessagePlaybackCompleted, "onMessagePlaybackCompleted");
        Intrinsics.checkNotNullParameter(onVideoPlay, "onVideoPlay");
        Intrinsics.checkNotNullParameter(onVideoPause, "onVideoPause");
        Intrinsics.checkNotNullParameter(onFavoritesClicked, "onFavoritesClicked");
        Intrinsics.checkNotNullParameter(onGrammarClicked, "onGrammarClicked");
        Intrinsics.checkNotNullParameter(onTranslationRequested, "onTranslationRequested");
        Intrinsics.checkNotNullParameter(onAutoplayItemStarted, "onAutoplayItemStarted");
        Intrinsics.checkNotNullParameter(onAnimationCompleted, "onAnimationCompleted");
        Intrinsics.checkNotNullParameter(onWatchVideoPlay, "onWatchVideoPlay");
        Intrinsics.checkNotNullParameter(onPlaybackSpeedChanged, "onPlaybackSpeedChanged");
        Intrinsics.checkNotNullParameter(onTtsPlayRequested, "onTtsPlayRequested");
        Intrinsics.checkNotNullParameter(onTtsStopRequested, "onTtsStopRequested");
        Intrinsics.checkNotNullParameter(onFreeSpeakingPartnerAudioCompleted, "onFreeSpeakingPartnerAudioCompleted");
        this.onAudioPlay = onAudioPlay;
        this.onVideoClicked = onVideoClicked;
        this.onMessagePlaybackCompleted = onMessagePlaybackCompleted;
        this.onVideoPlay = onVideoPlay;
        this.onVideoPause = onVideoPause;
        this.onFavoritesClicked = onFavoritesClicked;
        this.onGrammarClicked = onGrammarClicked;
        this.onTranslationRequested = onTranslationRequested;
        this.onAutoplayItemStarted = onAutoplayItemStarted;
        this.onAnimationCompleted = onAnimationCompleted;
        this.onWatchVideoPlay = onWatchVideoPlay;
        this.onPlaybackSpeedChanged = onPlaybackSpeedChanged;
        this.onTtsPlayRequested = onTtsPlayRequested;
        this.onTtsStopRequested = onTtsStopRequested;
        this.onFreeSpeakingPartnerAudioCompleted = onFreeSpeakingPartnerAudioCompleted;
        this.dp8 = UIHelper.dip2px(context, 8.0f);
        this.dp16 = UIHelper.dip2px(context, 16.0f);
        this.dp24 = UIHelper.dip2px(context, 24.0f);
        this.dp40 = UIHelper.dip2px(context, 40.0f);
        this.dp64 = UIHelper.dip2px(context, 64.0f);
        this.dp96 = UIHelper.dip2px(context, 96.0f);
        this.dp160 = UIHelper.dip2px(context, 160.0f);
        this.isEnabled = true;
        this.currentPlaybackSpeed = ChatMessagePlaybackSpeed.NORMAL;
    }

    public final int getDp8() {
        return this.dp8;
    }

    public final int getDp16() {
        return this.dp16;
    }

    public final int getDp24() {
        return this.dp24;
    }

    public final int getDp40() {
        return this.dp40;
    }

    public final int getDp64() {
        return this.dp64;
    }

    public final int getDp96() {
        return this.dp96;
    }

    public final int getDp160() {
        return this.dp160;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        switch (viewType) {
            case 2:
                ChatWatchVideoItemBinding inflate = ChatWatchVideoItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new WatchVideoViewHolder(inflate, this);
            case 3:
                ChatMessageTextItemBinding inflate2 = ChatMessageTextItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
                return new ChatMessageTextViewHolder(inflate2, this);
            case 4:
                ChatPictureItemBinding inflate3 = ChatPictureItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
                return new PictureViewHolder(inflate3, this);
            case 5:
                ChatVideoLoopItemBinding inflate4 = ChatVideoLoopItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
                return new VideoLoopViewHolder(inflate4, this);
            case 6:
                ChatGoalsAchievedItemBinding inflate5 = ChatGoalsAchievedItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
                return new GoalsAchievedViewHolder(inflate5, this);
            case 7:
                ChatFreeSpeakingPartnerMessageBinding inflate6 = ChatFreeSpeakingPartnerMessageBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
                return new FreeSpeakingPartnerViewHolder(inflate6, this);
            default:
                ChatMessageGenericItemBinding inflate7 = ChatMessageGenericItemBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
                return new ChatMessageGenericViewHolder(inflate7, this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ChatMessageItem chatMessageItem = getCurrentList().get(position);
        if (chatMessageItem.isUserPhrase()) {
            return 0;
        }
        if (chatMessageItem.getContentType() == ChatPhraseContentType.WATCH_VIDEO) {
            return 2;
        }
        if (chatMessageItem.getContentType() == ChatPhraseContentType.TEXT) {
            return 3;
        }
        if (chatMessageItem.getContentType() == ChatPhraseContentType.PICTURE) {
            return 4;
        }
        if (chatMessageItem.getContentType() == ChatPhraseContentType.VIDEO_LOOP) {
            return 5;
        }
        if (chatMessageItem.getContentType() == ChatPhraseContentType.GOALS_ACHIEVED) {
            return 6;
        }
        return chatMessageItem.getContentType() == ChatPhraseContentType.FREE_SPEAKING ? 7 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChatMessageItem item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        ((ChatItemViewHolder) holder).bind(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(final RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof ChatMessageGenericViewHolder) && ((ChatMessageGenericViewHolder) holder).isPlayingVideo()) {
            holder.itemView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ChatMessageAdapter.onViewDetachedFromWindow$lambda$0(ChatMessageAdapter.this, holder);
                }
            });
        }
        if (holder instanceof StopPlayingChatItemViewHolder) {
            ((StopPlayingChatItemViewHolder) holder).stopPlaying(-1);
        }
        if (holder instanceof VideoLoopViewHolder) {
            ((VideoLoopViewHolder) holder).pauseVideo();
        }
        if (holder instanceof EnabledStateChatItemViewHolder) {
            ((EnabledStateChatItemViewHolder) holder).setEnabledState(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewDetachedFromWindow$lambda$0(ChatMessageAdapter chatMessageAdapter, RecyclerView.ViewHolder viewHolder) {
        chatMessageAdapter.onMessagePlaybackCompleted.invoke(Integer.valueOf(((ChatMessageGenericViewHolder) viewHolder).getBindingAdapterPosition()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof VideoLoopViewHolder) {
            ((VideoLoopViewHolder) holder).playVideo();
        }
        if (holder instanceof ShowAudioOnlyChatItemViewHolder) {
            ((ShowAudioOnlyChatItemViewHolder) holder).updateShowAudioOnlyState();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof VideoLoopViewHolder) {
            ((VideoLoopViewHolder) holder).releaseResources();
        } else if (holder instanceof PictureViewHolder) {
            ((PictureViewHolder) holder).releaseResources();
        }
    }

    public final boolean getInteractionsEnabled() {
        List<ChatMessageItem> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List<ChatMessageItem> list = currentList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ChatMessageItem) it.next()).getAutoplay()) {
                    return false;
                }
            }
        }
        return this.isEnabled;
    }

    /* renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final ChatMessagePlaybackSpeed getCurrentPlaybackSpeed() {
        return this.currentPlaybackSpeed;
    }

    public final void setCurrentPlaybackSpeed(ChatMessagePlaybackSpeed chatMessagePlaybackSpeed) {
        Intrinsics.checkNotNullParameter(chatMessagePlaybackSpeed, "<set-?>");
        this.currentPlaybackSpeed = chatMessagePlaybackSpeed;
    }

    public final boolean getHasMaximizedVideos() {
        List<ChatMessageItem> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List<ChatMessageItem> list = currentList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ChatMessageItem) it.next()).getCurrentState() == MessageViewState.LARGE_VIDEO_PLAYER) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChatItemViewHolder extends RecyclerView.ViewHolder {
        public abstract void bind(ChatMessageItem item);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChatItemViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* compiled from: ChatMessageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatMessageDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ChatMessageDiffCallBack extends DiffUtil.ItemCallback<ChatMessageItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(ChatMessageItem oldItem, ChatMessageItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(ChatMessageItem oldItem, ChatMessageItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}

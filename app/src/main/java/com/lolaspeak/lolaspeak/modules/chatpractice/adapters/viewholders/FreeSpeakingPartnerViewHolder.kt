package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingPartnerViewHolder.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0012H\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\b\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/FreeSpeakingPartnerViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$TranslatableChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$EnabledStateChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$StopPlayingChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ShowAudioOnlyChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$TextToSpeechItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatFreeSpeakingPartnerMessageBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatFreeSpeakingPartnerMessageBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "mainHandler", "Landroid/os/Handler;", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "isTextToSpeechPlaying", "", "translationButtonHold", "onTranslationReady", "", "bind", "stopPlaying", "excludingIndex", "", "onTtsCompleted", "setEnabledState", "enabled", "toggleTextToSpeech", "playTextToSpeech", "stopTextToSpeech", "updateMediaButtonState", "updateShowAudioOnlyState", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingPartnerViewHolder extends ChatMessageAdapter.ChatItemViewHolder implements ChatMessageAdapter.TranslatableChatItemViewHolder, ChatMessageAdapter.EnabledStateChatItemViewHolder, ChatMessageAdapter.StopPlayingChatItemViewHolder, ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder, ChatMessageAdapter.TextToSpeechItemViewHolder {
    private final ChatMessageAdapter adapter;
    private final ChatFreeSpeakingPartnerMessageBinding binding;
    private boolean isTextToSpeechPlaying;
    private ChatMessageItem item;
    private final Handler mainHandler;
    private boolean translationButtonHold;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingPartnerViewHolder(final com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding r7, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r8) {
        /*
            r6 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r6.<init>(r0)
            r6.binding = r7
            r6.adapter = r8
            android.os.Handler r8 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r8.<init>(r0)
            r6.mainHandler = r8
            android.view.View r8 = r6.itemView
            android.content.Context r8 = r8.getContext()
            if (r8 == 0) goto L45
            androidx.constraintlayout.widget.ConstraintLayout r8 = r7.textMessageContainer
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r0 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r1 = r6.itemView
            android.content.Context r1 = r1.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.graphics.drawable.Drawable r0 = r0.chatPartnerMessage(r1)
            r8.setBackground(r0)
        L45:
            android.widget.FrameLayout r8 = r7.playMediaButton
            com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda0 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda0
            r0.<init>()
            r8.setOnClickListener(r0)
            com.airbnb.lottie.LottieAnimationView r8 = r7.playMediaAnimation
            java.lang.String r0 = "PlayBack_wave.json"
            r8.setAnimation(r0)
            com.airbnb.lottie.LottieAnimationView r8 = r7.playMediaAnimation
            r0 = 1
            r8.setRepeatMode(r0)
            com.airbnb.lottie.LottieAnimationView r8 = r7.playMediaAnimation
            r1 = -1
            r8.setRepeatCount(r1)
            android.widget.ImageButton r8 = r7.favoritesButton
            com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda1 r2 = new com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda1
            r2.<init>()
            r8.setOnClickListener(r2)
            android.widget.FrameLayout r8 = r7.translateButton
            com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda2 r2 = new com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda2
            r2.<init>()
            r8.setOnTouchListener(r2)
            android.widget.ImageView r8 = r7.messageWaveImage
            r2 = 5
            java.lang.Integer[] r2 = new java.lang.Integer[r2]
            int r3 = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r2[r4] = r3
            int r3 = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2[r0] = r3
            int r3 = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5 = 2
            r2[r5] = r3
            int r3 = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5 = 3
            r2[r5] = r3
            int r3 = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5 = 4
            r2[r5] = r3
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            kotlin.random.Random$Default r3 = kotlin.random.Random.INSTANCE
            kotlin.random.Random r3 = (kotlin.random.Random) r3
            java.lang.Object r2 = kotlin.collections.CollectionsKt.random(r2, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r8.setImageResource(r2)
            com.airbnb.lottie.LottieAnimationView r8 = r7.messageWaveAnimation
            java.lang.String r2 = "audio_wave_long.json"
            r8.setAnimation(r2)
            com.airbnb.lottie.LottieAnimationView r8 = r7.messageWaveAnimation
            r8.setRepeatMode(r0)
            com.airbnb.lottie.LottieAnimationView r8 = r7.messageWaveAnimation
            r8.setRepeatCount(r1)
            com.airbnb.lottie.LottieAnimationView r8 = r7.messageWaveAnimation
            r8.setClipToCompositionBounds(r4)
            android.widget.FrameLayout r8 = r7.messageWaveContainer
            com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda3 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda3
            r0.<init>()
            r8.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    static final void lambda$0$0(ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding, FreeSpeakingPartnerViewHolder freeSpeakingPartnerViewHolder, View view) {
        FrameLayout playMediaButton = chatFreeSpeakingPartnerMessageBinding.playMediaButton;
        Intrinsics.checkNotNullExpressionValue(playMediaButton, "playMediaButton");
        ViewExtKt.performHapticFeedback(playMediaButton);
        freeSpeakingPartnerViewHolder.toggleTextToSpeech();
    }

    static final void lambda$0$1(ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding, FreeSpeakingPartnerViewHolder freeSpeakingPartnerViewHolder, View view) {
        ImageButton favoritesButton = chatFreeSpeakingPartnerMessageBinding.favoritesButton;
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
        ViewExtKt.performHapticFeedback(favoritesButton);
        if (freeSpeakingPartnerViewHolder.adapter.getInteractionsEnabled()) {
            freeSpeakingPartnerViewHolder.adapter.getOnFavoritesClicked().invoke(Integer.valueOf(freeSpeakingPartnerViewHolder.getBindingAdapterPosition()));
        }
    }

    static final boolean lambda$0$2(FreeSpeakingPartnerViewHolder freeSpeakingPartnerViewHolder, ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && freeSpeakingPartnerViewHolder.adapter.getInteractionsEnabled()) {
            FrameLayout translateButton = chatFreeSpeakingPartnerMessageBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton);
            freeSpeakingPartnerViewHolder.translationButtonHold = true;
            ChatMessageItem chatMessageItem = freeSpeakingPartnerViewHolder.item;
            String translation = chatMessageItem != null ? chatMessageItem.getTranslation() : null;
            if (translation == null || translation.length() == 0) {
                freeSpeakingPartnerViewHolder.adapter.getOnTranslationRequested().invoke(Integer.valueOf(freeSpeakingPartnerViewHolder.getBindingAdapterPosition()));
                chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_downloading.json");
                chatFreeSpeakingPartnerMessageBinding.translateAnimation.setRepeatMode(1);
                chatFreeSpeakingPartnerMessageBinding.translateAnimation.setRepeatCount(-1);
                chatFreeSpeakingPartnerMessageBinding.translateAnimation.playAnimation();
            } else {
                chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(8);
                chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(8);
                chatFreeSpeakingPartnerMessageBinding.translationTextView.setVisibility(0);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            FrameLayout translateButton2 = chatFreeSpeakingPartnerMessageBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton2);
            freeSpeakingPartnerViewHolder.translationButtonHold = false;
            freeSpeakingPartnerViewHolder.updateShowAudioOnlyState();
            chatFreeSpeakingPartnerMessageBinding.translationTextView.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    static final void lambda$0$3(ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding, FreeSpeakingPartnerViewHolder freeSpeakingPartnerViewHolder, View view) {
        FrameLayout messageWaveContainer = chatFreeSpeakingPartnerMessageBinding.messageWaveContainer;
        Intrinsics.checkNotNullExpressionValue(messageWaveContainer, "messageWaveContainer");
        ViewExtKt.performHapticFeedback(messageWaveContainer);
        freeSpeakingPartnerViewHolder.toggleTextToSpeech();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.TranslatableChatItemViewHolder
    public void onTranslationReady() {
        ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding = this.binding;
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.cancelAnimation();
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_downloaded_animation.json");
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setRepeatCount(0);
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.playAnimation();
        ChatMessageItem chatMessageItem = this.item;
        String translation = chatMessageItem != null ? chatMessageItem.getTranslation() : null;
        if (translation == null || translation.length() == 0) {
            return;
        }
        TextView textView = chatFreeSpeakingPartnerMessageBinding.translationTextView;
        ChatMessageItem chatMessageItem2 = this.item;
        textView.setText(chatMessageItem2 != null ? chatMessageItem2.getTranslation() : null);
        if (this.translationButtonHold) {
            chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(8);
            chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(8);
            chatFreeSpeakingPartnerMessageBinding.translationTextView.setVisibility(0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding = this.binding;
        chatFreeSpeakingPartnerMessageBinding.messageTextView.setText(item.getText());
        chatFreeSpeakingPartnerMessageBinding.translationTextView.setText(item.getTranslation());
        chatFreeSpeakingPartnerMessageBinding.favoritesButton.setVisibility(item.getShowFavorites() ? 0 : 8);
        chatFreeSpeakingPartnerMessageBinding.translateButton.setVisibility(item.getTranslationsEnabled() ? 0 : 8);
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.cancelAnimation();
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setVisibility(0);
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setRepeatCount(0);
        if (item.getTranslation().length() > 0) {
            chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_downloaded_static.json");
        } else {
            chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_initial_static.json");
        }
        setEnabledState(this.adapter.getIsEnabled());
        ChatMessageItem chatMessageItem = this.item;
        String freeSpeakingPartnerImage = chatMessageItem != null ? chatMessageItem.getFreeSpeakingPartnerImage() : null;
        if (freeSpeakingPartnerImage == null || freeSpeakingPartnerImage.length() == 0) {
            chatFreeSpeakingPartnerMessageBinding.partnerImageContainer.setVisibility(8);
        } else {
            chatFreeSpeakingPartnerMessageBinding.partnerImageContainer.setVisibility(0);
            ImageView partnerImage = chatFreeSpeakingPartnerMessageBinding.partnerImage;
            Intrinsics.checkNotNullExpressionValue(partnerImage, "partnerImage");
            DownloadImageTask downloadImageTask = new DownloadImageTask(partnerImage);
            ChatMessageItem chatMessageItem2 = this.item;
            DownloadImageTask.execute$default(downloadImageTask, chatMessageItem2 != null ? chatMessageItem2.getFreeSpeakingPartnerImage() : null, null, 2, null);
        }
        ChatMessageItem chatMessageItem3 = this.item;
        String freeSpeakingPartnerImage2 = chatMessageItem3 != null ? chatMessageItem3.getFreeSpeakingPartnerImage() : null;
        if (freeSpeakingPartnerImage2 == null || freeSpeakingPartnerImage2.length() == 0 || !item.getTranslationsEnabled()) {
            FrameLayout partnerImageContainer = chatFreeSpeakingPartnerMessageBinding.partnerImageContainer;
            Intrinsics.checkNotNullExpressionValue(partnerImageContainer, "partnerImageContainer");
            FrameLayout frameLayout = partnerImageContainer;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.width = 0;
                frameLayout.setLayoutParams(layoutParams2);
                FrameLayout playMediaButton = chatFreeSpeakingPartnerMessageBinding.playMediaButton;
                Intrinsics.checkNotNullExpressionValue(playMediaButton, "playMediaButton");
                FrameLayout frameLayout2 = playMediaButton;
                ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
                if (layoutParams3 != null) {
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams4.width = 0;
                    frameLayout2.setLayoutParams(layoutParams4);
                    ImageButton favoritesButton = chatFreeSpeakingPartnerMessageBinding.favoritesButton;
                    Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
                    ImageButton imageButton = favoritesButton;
                    ViewGroup.LayoutParams layoutParams5 = imageButton.getLayoutParams();
                    if (layoutParams5 != null) {
                        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                        layoutParams6.width = 0;
                        imageButton.setLayoutParams(layoutParams6);
                        FrameLayout translateButton = chatFreeSpeakingPartnerMessageBinding.translateButton;
                        Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
                        FrameLayout frameLayout3 = translateButton;
                        ViewGroup.LayoutParams layoutParams7 = frameLayout3.getLayoutParams();
                        if (layoutParams7 != null) {
                            ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
                            layoutParams8.width = 0;
                            frameLayout3.setLayoutParams(layoutParams8);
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
            FrameLayout partnerImageContainer2 = chatFreeSpeakingPartnerMessageBinding.partnerImageContainer;
            Intrinsics.checkNotNullExpressionValue(partnerImageContainer2, "partnerImageContainer");
            FrameLayout frameLayout4 = partnerImageContainer2;
            ViewGroup.LayoutParams layoutParams9 = frameLayout4.getLayoutParams();
            if (layoutParams9 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
            layoutParams10.width = this.adapter.getDp64();
            frameLayout4.setLayoutParams(layoutParams10);
            FrameLayout playMediaButton2 = chatFreeSpeakingPartnerMessageBinding.playMediaButton;
            Intrinsics.checkNotNullExpressionValue(playMediaButton2, "playMediaButton");
            FrameLayout frameLayout5 = playMediaButton2;
            ViewGroup.LayoutParams layoutParams11 = frameLayout5.getLayoutParams();
            if (layoutParams11 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams12 = (ConstraintLayout.LayoutParams) layoutParams11;
            layoutParams12.width = this.adapter.getDp64();
            frameLayout5.setLayoutParams(layoutParams12);
            ImageButton favoritesButton2 = chatFreeSpeakingPartnerMessageBinding.favoritesButton;
            Intrinsics.checkNotNullExpressionValue(favoritesButton2, "favoritesButton");
            ImageButton imageButton2 = favoritesButton2;
            ViewGroup.LayoutParams layoutParams13 = imageButton2.getLayoutParams();
            if (layoutParams13 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams14 = (ConstraintLayout.LayoutParams) layoutParams13;
            layoutParams14.width = this.adapter.getDp64();
            imageButton2.setLayoutParams(layoutParams14);
            FrameLayout translateButton2 = chatFreeSpeakingPartnerMessageBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton");
            FrameLayout frameLayout6 = translateButton2;
            ViewGroup.LayoutParams layoutParams15 = frameLayout6.getLayoutParams();
            if (layoutParams15 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams16 = (ConstraintLayout.LayoutParams) layoutParams15;
            layoutParams16.width = this.adapter.getDp64();
            frameLayout6.setLayoutParams(layoutParams16);
        }
        ChatMessageItem chatMessageItem4 = this.item;
        if (chatMessageItem4 == null || !chatMessageItem4.getAutoplay()) {
            return;
        }
        this.mainHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingPartnerViewHolder.bind$lambda$0$8(FreeSpeakingPartnerViewHolder.this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$8(FreeSpeakingPartnerViewHolder freeSpeakingPartnerViewHolder) {
        freeSpeakingPartnerViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(freeSpeakingPartnerViewHolder.getBindingAdapterPosition()));
        freeSpeakingPartnerViewHolder.playTextToSpeech();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.StopPlayingChatItemViewHolder
    public void stopPlaying(int excludingIndex) {
        if (excludingIndex != getBindingAdapterPosition()) {
            stopTextToSpeech();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.TextToSpeechItemViewHolder
    public void onTtsCompleted() {
        if (this.isTextToSpeechPlaying) {
            this.isTextToSpeechPlaying = false;
            updateMediaButtonState();
            this.adapter.getOnFreeSpeakingPartnerAudioCompleted().invoke();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.EnabledStateChatItemViewHolder
    public void setEnabledState(boolean enabled) {
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null) {
            if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
                this.binding.playMediaButton.setAlpha(enabled ? 1.0f : 0.5f);
                this.binding.favoritesButton.setAlpha(enabled ? 1.0f : 0.5f);
                this.binding.translateButton.setAlpha(enabled ? 0.8f : 0.5f);
            }
        }
    }

    private final void toggleTextToSpeech() {
        if (this.isTextToSpeechPlaying) {
            stopTextToSpeech();
            this.adapter.getOnFreeSpeakingPartnerAudioCompleted().invoke();
        } else {
            playTextToSpeech();
        }
    }

    private final void playTextToSpeech() {
        if (!this.adapter.getInteractionsEnabled() || this.item == null) {
            return;
        }
        this.adapter.getOnAudioPlay().invoke(Integer.valueOf(getBindingAdapterPosition()));
        this.isTextToSpeechPlaying = true;
        updateMediaButtonState();
        Function1<String, Unit> onTtsPlayRequested = this.adapter.getOnTtsPlayRequested();
        ChatMessageItem chatMessageItem = this.item;
        Intrinsics.checkNotNull(chatMessageItem);
        onTtsPlayRequested.invoke(chatMessageItem.getText());
    }

    private final void stopTextToSpeech() {
        if (this.isTextToSpeechPlaying) {
            this.isTextToSpeechPlaying = false;
            updateMediaButtonState();
            this.adapter.getOnTtsStopRequested().invoke();
        }
    }

    private final void updateMediaButtonState() {
        this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingPartnerViewHolder.updateMediaButtonState$lambda$0(FreeSpeakingPartnerViewHolder.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMediaButtonState$lambda$0(FreeSpeakingPartnerViewHolder freeSpeakingPartnerViewHolder) {
        ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding = freeSpeakingPartnerViewHolder.binding;
        if (freeSpeakingPartnerViewHolder.isTextToSpeechPlaying) {
            chatFreeSpeakingPartnerMessageBinding.playMediaImage.setImageResource(R.drawable.ic_sound_no_wave_glassy);
            chatFreeSpeakingPartnerMessageBinding.playMediaAnimation.setVisibility(0);
            chatFreeSpeakingPartnerMessageBinding.playMediaAnimation.playAnimation();
            chatFreeSpeakingPartnerMessageBinding.messageWaveImage.setVisibility(8);
            chatFreeSpeakingPartnerMessageBinding.messageWaveAnimation.setVisibility(0);
            chatFreeSpeakingPartnerMessageBinding.messageWaveAnimation.playAnimation();
            return;
        }
        chatFreeSpeakingPartnerMessageBinding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy);
        chatFreeSpeakingPartnerMessageBinding.playMediaAnimation.setVisibility(8);
        chatFreeSpeakingPartnerMessageBinding.playMediaAnimation.pauseAnimation();
        chatFreeSpeakingPartnerMessageBinding.playMediaAnimation.setProgress(0.0f);
        chatFreeSpeakingPartnerMessageBinding.messageWaveImage.setVisibility(0);
        chatFreeSpeakingPartnerMessageBinding.messageWaveAnimation.setVisibility(4);
        chatFreeSpeakingPartnerMessageBinding.messageWaveAnimation.pauseAnimation();
        chatFreeSpeakingPartnerMessageBinding.messageWaveAnimation.setProgress(0.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder
    public void updateShowAudioOnlyState() {
        ChatFreeSpeakingPartnerMessageBinding chatFreeSpeakingPartnerMessageBinding = this.binding;
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null && chatMessageItem.getShowAudioOnly()) {
            chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(8);
            chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(0);
        } else {
            chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(0);
            chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(8);
        }
    }
}

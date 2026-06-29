package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent
import com.lolaspeak.lolaspeak.databinding.PracticeCounterComponentBinding
import io.sentry.Session
class PracticeCounterComponent : LinearLayout {
    private var xi: ,
    fun PracticeCounterComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PracticeCounterComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PracticeCounterComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PracticeCounterComponentBinding = PracticeCounterComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        inflate.counterVideoView.setOnPreparedListener(MediaPlayer.OnPreparedListener() {             override // android.media.MediaPlayer.OnPreparedListener
        void onPrepared(MediaPlayer mediaPlayer) {
        PracticeCounterComponent._init_$lambda$0(PracticeCounterComponent.this, mediaPlayer)
        })
    }
    private var videoWidth: Float
    fun start(title: String, subtitle: String, filepath: String, callback: Callback): Unit {
        val practiceCounterComponentBinding: PracticeCounterComponentBinding = binding
        practiceCounterComponentBinding.counterTitle.setText(title)
        practiceCounterComponentBinding.counterSubtitle.setText(subtitle)
        practiceCounterComponentBinding.counterVideoView.setVideoURI(Uri.parse(filepath))
        practiceCounterComponentBinding.counterVideoView.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer) {
        PracticeCounterComponent.start$lambda$0$0(PracticeCounterComponent.Callback.this, practiceCounterComponentBinding, mediaPlayer)
        })
        practiceCounterComponentBinding.counterCloseButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PracticeCounterComponent.start$lambda$0$1(PracticeCounterComponentBinding.this, callback, view)
        })
        practiceCounterComponentBinding.counterSkipButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PracticeCounterComponent.start$lambda$0$2(PracticeCounterComponentBinding.this, callback, view)
        })
    }
}

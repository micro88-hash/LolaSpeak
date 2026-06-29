package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.graphics.drawable.Drawable
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer
import com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import java.io.IOException
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function1
import kotlin.text.StringsKt
enum class SpeakItemViewHolder {
    INITIAL("INITIAL", 0),
    RECOGNITION("RECOGNITION", 1),
    PROCESSING("PROCESSING", 2),
    READY("READY", 3)

}

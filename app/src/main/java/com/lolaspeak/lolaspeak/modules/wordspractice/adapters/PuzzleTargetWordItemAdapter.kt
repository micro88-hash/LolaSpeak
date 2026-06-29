package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.content.Context
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.core.app.NotificationCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPuzzleTargetWordItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleTargetWordItem
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
data class PuzzleTargetWordItemAdapter(
    val onItemClicked: Function1<Integer, Unit>,
    val onItemDrag: Function1<ViewHolder, Unit>,
    val onTextToSpeech: Function1<String, Unit>,
    val binding: WordsPuzzleTargetWordItemBinding,
    val dragThreshold: Int,
    val state: State
)

package com.lolaspeak.lolaspeak.modules.wordslist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsListRecyclerItemBinding
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
data class WordsListItemAdapter(
    val onDeleteClicked: Function1<Integer, Unit>,
    val onItemClicked: Function1<WordListItem, Unit>,
    val onPlayClicked: Function1<Integer, Unit>,
    val onStopClicked: Function0<Unit>,
    val binding: WordsListRecyclerItemBinding,
    val isPLaying: Boolean
)

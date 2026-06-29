package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarTestFillInBlankItemBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languagetest.model.GrammarTestFillInBlanksItem
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.math.MathKt
data class GrammarTestFillInBlanksItemAdapter(
    val binding: GrammarTestFillInBlankItemBinding,
    val state: State,
    val text: String
)

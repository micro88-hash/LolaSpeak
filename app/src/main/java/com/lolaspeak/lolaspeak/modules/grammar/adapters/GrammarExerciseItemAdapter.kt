package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarExerciseItemBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import kotlin.math.roundToInt

class GrammarExerciseItemAdapter(
    private val currentItemIndex: Int,
    private val onItemSelected: (item: GrammarExercise) -> Unit
) : ListAdapter<GrammarExercise, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GrammarExerciseItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GrammarExerciseItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as GrammarExerciseItemViewHolder).bind(item)
    }

    private inner class GrammarExerciseItemViewHolder(
        private val binding: GrammarExerciseItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GrammarExercise) {
            val context = itemView.context ?: return
            binding.contentContainer.setOnClickListener {
                onItemSelected(item)
            }

            var bottomMarginDp = 0f
            if (bindingAdapterPosition % 2 == 0) {
                if (bindingAdapterPosition == itemCount - 1) {
                    // keep 0
                } else if (bindingAdapterPosition == 0) {
                    bottomMarginDp = if (item.state == GrammarExerciseState.CURRENT) {
                        48f
                    } else {
                        96f
                    }
                } else if (bindingAdapterPosition + 1 == currentItemIndex) {
                    bottomMarginDp = 144f
                } else {
                    bottomMarginDp = 96f
                }
            }

            val contentLayoutParams =
                binding.contentContainer.layoutParams as ViewGroup.MarginLayoutParams
            contentLayoutParams.bottomMargin = UIHelper.dip2px(context, bottomMarginDp)
            binding.contentContainer.layoutParams = contentLayoutParams

            binding.firstCurrentLink.visibility = View.GONE
            binding.oddBottomLink.visibility = View.GONE
            binding.evenBottomLink.visibility = View.GONE

            if (itemCount > 1) {
                if (bindingAdapterPosition == 0 &&
                    item.state == GrammarExerciseState.CURRENT
                ) {
                    val width = (context.getFullScreenSize().width -
                        UIHelper.dip2px(context, 96f)) / 2f
                    binding.firstCurrentLink.visibility = View.VISIBLE
                    val firstCurrentLinkLayoutParams =
                        binding.firstCurrentLink.layoutParams as ViewGroup.MarginLayoutParams
                    firstCurrentLinkLayoutParams.topMargin = -width.roundToInt()
                    binding.firstCurrentLink.layoutParams = firstCurrentLinkLayoutParams
                } else if (bindingAdapterPosition % 2 == 0) {
                    binding.evenBottomLink.visibility = View.VISIBLE
                } else {
                    binding.oddBottomLink.visibility = View.VISIBLE
                }
            }

            when (item.type) {
                GrammarExerciseType.THEORY -> {
                    binding.itemTitleText.setText(R.string.grammar_kind_theory)
                    binding.imageCover.setImageResource(R.drawable.grammar_task_theory_cover)
                    binding.itemGlowView.setImageResource(R.drawable.grammar_glow_theory)
                    val borderDrawable = AppCompatResources.getDrawable(
                        context,
                        R.drawable.gradient_border_grammar_task_theory
                    )
                    binding.borderView.setBorderDrawable(borderDrawable)
                }
                GrammarExerciseType.TOPIC -> {
                    binding.itemTitleText.setText(R.string.grammar_kind_exercises)
                    binding.imageCover.setImageResource(R.drawable.grammar_task_exercises_cover)
                    binding.itemGlowView.setImageResource(R.drawable.grammar_glow_exercises)
                    val borderDrawable = AppCompatResources.getDrawable(
                        context,
                        R.drawable.gradient_border_grammar_task_exercises
                    )
                    binding.borderView.setBorderDrawable(borderDrawable)
                }
                GrammarExerciseType.SPEAKING -> {
                    binding.itemTitleText.setText(R.string.grammar_kind_speaking)
                    binding.imageCover.setImageResource(R.drawable.grammar_task_speaking_cover)
                    binding.itemGlowView.setImageResource(R.drawable.grammar_glow_speaking)
                    val borderDrawable = AppCompatResources.getDrawable(
                        context,
                        R.drawable.gradient_border_grammar_task_speaking
                    )
                    binding.borderView.setBorderDrawable(borderDrawable)
                }
            }

            binding.completedIcon.visibility =
                if (item.state == GrammarExerciseState.COMPLETED) {
                    View.VISIBLE
                } else {
                    View.GONE
                }

            if (item.state == GrammarExerciseState.CURRENT) {
                binding.startText.background =
                    BackgroundFactory.primaryButton(context, 12f, 1f)
                binding.startText.visibility = View.VISIBLE
            } else {
                binding.startText.visibility = View.GONE
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarExercise>() {
        override fun areItemsTheSame(
            oldItem: GrammarExercise,
            newItem: GrammarExercise
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: GrammarExercise,
            newItem: GrammarExercise
        ): Boolean {
            return oldItem == newItem
        }
    }
}

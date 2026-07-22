package com.lolaspeak.lolaspeak.modules.grammar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewGridSpacingDecoration
import com.lolaspeak.lolaspeak.databinding.GrammarTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState

class GrammarTopicItemAdapter(
    private val onTopicSelected: (topicIndex: Int) -> Unit,
    private val onExerciseSelected: (topic: GrammarTopic, exercise: GrammarExercise) -> Unit
) : ListAdapter<GrammarTopic, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GrammarTopicItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GrammarTopicItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        (holder as GrammarTopicItemViewHolder).bind(item)
    }

    private inner class GrammarTopicItemViewHolder(
        private val binding: GrammarTopicItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            val context = itemView.context
            if (context != null) {
                val spacing = UIHelper.dip2px(context, 16f)
                binding.exercisesRecyclerView.layoutManager =
                    GridLayoutManager(context, 2, RecyclerView.VERTICAL, false)
                binding.exercisesRecyclerView.addItemDecoration(
                    RecyclerViewGridSpacingDecoration(2, 0, spacing)
                )
                itemView.background = BackgroundFactory.cardViewNormal(context)
            }
        }

        fun bind(item: GrammarTopic) {
            itemView.setOnClickListener {
                onTopicSelected(bindingAdapterPosition)
            }

            val currentExerciseIndex = item.exercises.indexOfFirst {
                it.state == GrammarExerciseState.CURRENT
            }
            val exerciseAdapter = GrammarExerciseItemAdapter(currentExerciseIndex) {
                onExerciseSelected(item, it)
            }

            binding.topicDescriptionCollapsed.text = item.name
            binding.topicDescriptionExpanded.text = item.name

            if (item.available) {
                binding.lockIcon.visibility = View.GONE
                binding.topicDescriptionCollapsed.alpha = 1f
                binding.topicProgress.visibility = View.VISIBLE
                binding.topicTick.visibility = View.VISIBLE
                binding.topicProgress.setDashCount(item.total)
                binding.topicProgress.setProgress(item.completed)
                binding.topicTick.setImageResource(
                    if (item.completed >= item.total) {
                        R.drawable.grammar_tick_yellow
                    } else {
                        R.drawable.grammar_tick_grey
                    }
                )
            } else {
                binding.lockIcon.visibility = View.VISIBLE
                binding.topicDescriptionCollapsed.alpha = 0.3f
                binding.topicProgress.visibility = View.GONE
                binding.topicTick.visibility = View.GONE
            }

            binding.exercisesRecyclerView.adapter = exerciseAdapter
            binding.exercisesRecyclerView.visibility =
                if (item.isExpanded) View.VISIBLE else View.GONE

            if (item.isExpanded) {
                binding.topicDescriptionCollapsed.visibility = View.GONE
                binding.topicDescriptionExpanded.visibility = View.VISIBLE
                exerciseAdapter.submitList(item.exercises)
            } else {
                binding.topicDescriptionCollapsed.visibility = View.VISIBLE
                binding.topicDescriptionExpanded.visibility = View.GONE
                exerciseAdapter.submitList(emptyList())
            }
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<GrammarTopic>() {
        override fun areItemsTheSame(oldItem: GrammarTopic, newItem: GrammarTopic): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: GrammarTopic, newItem: GrammarTopic): Boolean {
            return oldItem == newItem
        }
    }
}

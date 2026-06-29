package com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.StudyBuddyResultGroupBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters.StudyBuddyResultGroupAdapter;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyResultGroupAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/adapters/StudyBuddyResultGroupAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/adapters/StudyBuddyResultGroupAdapter$StudyBuddyResultGroupViewHolder;", "groups", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "<init>", "(Ljava/util/List;)V", "expandedPosition", "", "initialBinding", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "StudyBuddyResultGroupViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyResultGroupAdapter extends RecyclerView.Adapter<StudyBuddyResultGroupViewHolder> {
    private int expandedPosition;
    private final List<StudyBuddyResultGroup> groups;
    private boolean initialBinding;

    public StudyBuddyResultGroupAdapter(List<StudyBuddyResultGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.groups = groups;
        Iterator<StudyBuddyResultGroup> it = groups.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().isExpanded()) {
                break;
            } else {
                i++;
            }
        }
        this.expandedPosition = i;
        this.initialBinding = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public StudyBuddyResultGroupViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StudyBuddyResultGroupBinding inflate = StudyBuddyResultGroupBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new StudyBuddyResultGroupViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(StudyBuddyResultGroupViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.groups.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.groups.size();
    }

    /* compiled from: StudyBuddyResultGroupAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/adapters/StudyBuddyResultGroupAdapter$StudyBuddyResultGroupViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/StudyBuddyResultGroupBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/adapters/StudyBuddyResultGroupAdapter;Lcom/lolaspeak/lolaspeak/databinding/StudyBuddyResultGroupBinding;)V", "group", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "itemsAdapter", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/adapters/StudyBuddyResultItemAdapter;", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class StudyBuddyResultGroupViewHolder extends RecyclerView.ViewHolder {
        private final StudyBuddyResultGroupBinding binding;
        private StudyBuddyResultGroup group;
        private final StudyBuddyResultItemAdapter itemsAdapter;
        final /* synthetic */ StudyBuddyResultGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StudyBuddyResultGroupViewHolder(final StudyBuddyResultGroupAdapter studyBuddyResultGroupAdapter, StudyBuddyResultGroupBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = studyBuddyResultGroupAdapter;
            this.binding = binding;
            StudyBuddyResultItemAdapter studyBuddyResultItemAdapter = new StudyBuddyResultItemAdapter();
            this.itemsAdapter = studyBuddyResultItemAdapter;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
            binding.recyclerView.setAdapter(studyBuddyResultItemAdapter);
            binding.headerContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters.StudyBuddyResultGroupAdapter$StudyBuddyResultGroupViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StudyBuddyResultGroupAdapter.StudyBuddyResultGroupViewHolder._init_$lambda$0(StudyBuddyResultGroupAdapter.this, this, view2);
                }
            });
            binding.recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(StudyBuddyResultGroupAdapter studyBuddyResultGroupAdapter, StudyBuddyResultGroupViewHolder studyBuddyResultGroupViewHolder, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            studyBuddyResultGroupAdapter.initialBinding = false;
            int bindingAdapterPosition = studyBuddyResultGroupViewHolder.getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                if (studyBuddyResultGroupAdapter.expandedPosition == bindingAdapterPosition) {
                    ((StudyBuddyResultGroup) studyBuddyResultGroupAdapter.groups.get(bindingAdapterPosition)).setExpanded(false);
                    studyBuddyResultGroupAdapter.notifyItemChanged(bindingAdapterPosition);
                    studyBuddyResultGroupAdapter.expandedPosition = -1;
                } else {
                    if (studyBuddyResultGroupAdapter.expandedPosition >= 0) {
                        ((StudyBuddyResultGroup) studyBuddyResultGroupAdapter.groups.get(studyBuddyResultGroupAdapter.expandedPosition)).setExpanded(false);
                        studyBuddyResultGroupAdapter.notifyItemChanged(studyBuddyResultGroupAdapter.expandedPosition);
                    }
                    ((StudyBuddyResultGroup) studyBuddyResultGroupAdapter.groups.get(bindingAdapterPosition)).setExpanded(true);
                    studyBuddyResultGroupAdapter.notifyItemChanged(bindingAdapterPosition);
                    studyBuddyResultGroupAdapter.expandedPosition = bindingAdapterPosition;
                }
                ViewParent parent = studyBuddyResultGroupViewHolder.itemView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionManager.beginDelayedTransition((ViewGroup) parent, new ChangeBounds());
            }
        }

        public final void bind(StudyBuddyResultGroup group) {
            Intrinsics.checkNotNullParameter(group, "group");
            this.group = group;
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            StudyBuddyResultGroupBinding studyBuddyResultGroupBinding = this.binding;
            StudyBuddyResultGroupAdapter studyBuddyResultGroupAdapter = this.this$0;
            studyBuddyResultGroupBinding.amountTextView.setText(String.valueOf(group.getItems().size()));
            if (group.isCorrect()) {
                studyBuddyResultGroupBinding.amountTextView.setTextColor(context.getColor(R.color.warnings_green));
                studyBuddyResultGroupBinding.headerTextView.setTextColor(context.getColor(R.color.warnings_green));
                studyBuddyResultGroupBinding.headerTextView.setText(R.string.screen_study_buddy_result_correct);
                studyBuddyResultGroupBinding.headerTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_tick_in_circle_24, 0, 0, 0);
            } else {
                studyBuddyResultGroupBinding.amountTextView.setTextColor(context.getColor(R.color.warnings_red));
                studyBuddyResultGroupBinding.headerTextView.setTextColor(context.getColor(R.color.warnings_red));
                studyBuddyResultGroupBinding.headerTextView.setText(R.string.screen_study_buddy_result_incorrect);
                studyBuddyResultGroupBinding.headerTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_cross_in_circle_24, 0, 0, 0);
            }
            this.itemsAdapter.submitList(group.getItems());
            if (group.isExpanded()) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    itemView.setLayoutParams(layoutParams);
                    if (studyBuddyResultGroupAdapter.initialBinding) {
                        studyBuddyResultGroupBinding.chevronIcon.setRotation(180.0f);
                        return;
                    } else {
                        studyBuddyResultGroupBinding.chevronIcon.animate().rotation(180.0f).setDuration(300L).withLayer().start();
                        return;
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            RecyclerView recyclerView = this.binding.recyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            RecyclerView recyclerView2 = recyclerView;
            ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = this.binding.recyclerView.getHeight();
                recyclerView2.setLayoutParams(layoutParams2);
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                ViewGroup.LayoutParams layoutParams3 = itemView2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = (int) (64 * Resources.getSystem().getDisplayMetrics().density);
                    itemView2.setLayoutParams(layoutParams3);
                    if (studyBuddyResultGroupAdapter.initialBinding) {
                        studyBuddyResultGroupBinding.chevronIcon.setRotation(0.0f);
                        return;
                    } else {
                        studyBuddyResultGroupBinding.chevronIcon.animate().rotation(0.0f).setDuration(300L).withLayer().start();
                        return;
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}

package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.TaskCompletedNotificationItemBinding;
import com.lolaspeak.lolaspeak.databinding.TaskCompletedNotificationViewBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: TaskCompletedNotificationView.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0010J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0010H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/TaskCompletedNotificationViewBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView$TaskCompletedNotificationAdapter;", "currentList", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "addNotifications", "", "tasks", "", "delayMillis", "", "onDetachedFromWindow", "addNotification", "task", "removeNotification", "TaskCompletedNotificationAdapter", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TaskCompletedNotificationView extends FrameLayout {
    private final TaskCompletedNotificationAdapter adapter;
    private final TaskCompletedNotificationViewBinding binding;
    private final List<FreeSpeakingTask> currentList;
    private final CoroutineScope scope;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskCompletedNotificationView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskCompletedNotificationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCompletedNotificationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TaskCompletedNotificationViewBinding inflate = TaskCompletedNotificationViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.currentList = new ArrayList();
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        inflate.recyclerView.setItemAnimator(null);
        RecyclerView recyclerView = inflate.recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setReverseLayout(true);
        linearLayoutManager.setStackFromEnd(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        TaskCompletedNotificationAdapter taskCompletedNotificationAdapter = new TaskCompletedNotificationAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$1;
                _init_$lambda$1 = TaskCompletedNotificationView._init_$lambda$1(TaskCompletedNotificationView.this, (FreeSpeakingTask) obj);
                return _init_$lambda$1;
            }
        });
        this.adapter = taskCompletedNotificationAdapter;
        inflate.recyclerView.setAdapter(taskCompletedNotificationAdapter);
    }

    public /* synthetic */ TaskCompletedNotificationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(TaskCompletedNotificationView taskCompletedNotificationView, FreeSpeakingTask notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        taskCompletedNotificationView.removeNotification(notification);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void addNotifications$default(TaskCompletedNotificationView taskCompletedNotificationView, List list, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 300;
        }
        taskCompletedNotificationView.addNotifications(list, j);
    }

    public final void addNotifications(List<FreeSpeakingTask> tasks, long delayMillis) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        BuildersKt.launch(this.scope, null, null, new TaskCompletedNotificationView$addNotifications$1(tasks, this, delayMillis, null), 3, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    public final void addNotification(FreeSpeakingTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.currentList.add(0, task);
        TaskCompletedNotificationAdapter taskCompletedNotificationAdapter = this.adapter;
        List<FreeSpeakingTask> list = this.currentList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(FreeSpeakingTask.copy$default((FreeSpeakingTask) it.next(), null, null, 3, null));
        }
        taskCompletedNotificationAdapter.submitList(arrayList);
    }

    private final void removeNotification(FreeSpeakingTask task) {
        if (this.currentList.contains(task)) {
            this.currentList.remove(task);
            TaskCompletedNotificationAdapter taskCompletedNotificationAdapter = this.adapter;
            List<FreeSpeakingTask> list = this.currentList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(FreeSpeakingTask.copy$default((FreeSpeakingTask) it.next(), null, null, 3, null));
            }
            taskCompletedNotificationAdapter.submitList(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TaskCompletedNotificationView.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0012\u0013B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0014\u0010\u0011\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0003R\u00020\u0000H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView$TaskCompletedNotificationAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView$TaskCompletedNotificationAdapter$ViewHolder;", "onRemove", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "onViewRecycled", "ViewHolder", "DiffCallback", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class TaskCompletedNotificationAdapter extends ListAdapter<FreeSpeakingTask, ViewHolder> {
        private final Function1<FreeSpeakingTask, Unit> onRemove;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TaskCompletedNotificationAdapter(Function1<? super FreeSpeakingTask, Unit> onRemove) {
            super(new DiffCallback());
            Intrinsics.checkNotNullParameter(onRemove, "onRemove");
            this.onRemove = onRemove;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            TaskCompletedNotificationItemBinding inflate = TaskCompletedNotificationItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolder(this, inflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            FreeSpeakingTask item = getItem(position);
            Intrinsics.checkNotNull(item);
            holder.bind(item);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: TaskCompletedNotificationView.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0006\u0010\r\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView$TaskCompletedNotificationAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/TaskCompletedNotificationItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView$TaskCompletedNotificationAdapter;Lcom/lolaspeak/lolaspeak/databinding/TaskCompletedNotificationItemBinding;)V", "timer", "Landroid/os/Handler;", "bind", "", "task", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "animateAndRemove", "cancelTimer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        final class ViewHolder extends RecyclerView.ViewHolder {
            private final TaskCompletedNotificationItemBinding binding;
            final /* synthetic */ TaskCompletedNotificationAdapter this$0;
            private Handler timer;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(TaskCompletedNotificationAdapter taskCompletedNotificationAdapter, TaskCompletedNotificationItemBinding binding) {
                super(binding.getRoot());
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = taskCompletedNotificationAdapter;
                this.binding = binding;
            }

            public final void bind(final FreeSpeakingTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                this.binding.taskText.setText(task.getTranslation());
                this.itemView.setAlpha(0.0f);
                this.itemView.animate().cancel();
                this.itemView.animate().alpha(1.0f).setDuration(300L).withLayer().start();
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView$TaskCompletedNotificationAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.bind$lambda$0(TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.this, task, view);
                    }
                });
                Handler handler = this.timer;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                Handler handler2 = new Handler(Looper.getMainLooper());
                this.timer = handler2;
                handler2.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView$TaskCompletedNotificationAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.this.animateAndRemove(task);
                    }
                }, 5000L);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void bind$lambda$0(ViewHolder viewHolder, FreeSpeakingTask freeSpeakingTask, View view) {
                View itemView = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
                Handler handler = viewHolder.timer;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                viewHolder.animateAndRemove(freeSpeakingTask);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void animateAndRemove(final FreeSpeakingTask task) {
                this.itemView.animate().cancel();
                ViewPropertyAnimator duration = this.itemView.animate().alpha(0.0f).setDuration(300L);
                final TaskCompletedNotificationAdapter taskCompletedNotificationAdapter = this.this$0;
                duration.withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView$TaskCompletedNotificationAdapter$ViewHolder$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.animateAndRemove$lambda$0(TaskCompletedNotificationView.TaskCompletedNotificationAdapter.this, task);
                    }
                }).withLayer().start();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void animateAndRemove$lambda$0(TaskCompletedNotificationAdapter taskCompletedNotificationAdapter, FreeSpeakingTask freeSpeakingTask) {
                taskCompletedNotificationAdapter.onRemove.invoke(freeSpeakingTask);
            }

            public final void cancelTimer() {
                Handler handler = this.timer;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(ViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewRecycled((TaskCompletedNotificationAdapter) holder);
            holder.cancelTimer();
        }

        /* compiled from: TaskCompletedNotificationView.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/TaskCompletedNotificationView$TaskCompletedNotificationAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class DiffCallback extends DiffUtil.ItemCallback<FreeSpeakingTask> {
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areItemsTheSame(FreeSpeakingTask oldItem, FreeSpeakingTask newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getText(), newItem.getText());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areContentsTheSame(FreeSpeakingTask oldItem, FreeSpeakingTask newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        }
    }
}

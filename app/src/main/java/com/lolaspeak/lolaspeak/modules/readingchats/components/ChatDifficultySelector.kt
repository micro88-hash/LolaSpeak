package com.lolaspeak.lolaspeak.modules.readingchats.components;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.ChatDifficultySelectorBinding;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatDifficultySelector.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\nH\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/components/ChatDifficultySelector;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatDifficultySelectorBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/ChatDifficultySelectorBinding;", "selectedDifficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "selectDifficulty", "difficulty", "showCurrentDifficulty", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatDifficultySelector extends EdgeToEdgeBottomSheetDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DIFFICULTY_PARAM = "DIFFICULTY_PARAM";
    public static final String DIFFICULTY_REQUEST_KEY = "DIFFICULTY_REQUEST_KEY";
    public static final String TAG = "ChatDifficultySelector";
    private ChatDifficultySelectorBinding _binding;
    private ChatDifficulty selectedDifficulty = ChatDifficulty.INTERMEDIATE;

    /* compiled from: ChatDifficultySelector.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatDifficulty.values().length];
            try {
                iArr[ChatDifficulty.BEGINNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatDifficulty.INTERMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatDifficulty.ADVANCED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatDifficulty.GUIDED_SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final ChatDifficultySelectorBinding getBinding() {
        ChatDifficultySelectorBinding chatDifficultySelectorBinding = this._binding;
        Intrinsics.checkNotNull(chatDifficultySelectorBinding);
        return chatDifficultySelectorBinding;
    }

    @Override // com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme);
        return onCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = ChatDifficultySelectorBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        configureView();
    }

    private final void configureView() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(DIFFICULTY_PARAM) : null;
        ChatDifficulty chatDifficulty = serializable instanceof ChatDifficulty ? (ChatDifficulty) serializable : null;
        if (chatDifficulty == null) {
            chatDifficulty = ChatDifficulty.INTERMEDIATE;
        }
        this.selectedDifficulty = chatDifficulty;
        getBinding().difficultyBeginnerButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatDifficultySelector.configureView$lambda$0(ChatDifficultySelector.this, view);
            }
        });
        getBinding().difficultyIntermediateButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatDifficultySelector.configureView$lambda$1(ChatDifficultySelector.this, view);
            }
        });
        getBinding().difficultyAdvancedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatDifficultySelector.configureView$lambda$2(ChatDifficultySelector.this, view);
            }
        });
        getBinding().difficultyGuidedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatDifficultySelector.configureView$lambda$3(ChatDifficultySelector.this, view);
            }
        });
        showCurrentDifficulty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(ChatDifficultySelector chatDifficultySelector, View view) {
        chatDifficultySelector.selectDifficulty(ChatDifficulty.BEGINNER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(ChatDifficultySelector chatDifficultySelector, View view) {
        chatDifficultySelector.selectDifficulty(ChatDifficulty.INTERMEDIATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(ChatDifficultySelector chatDifficultySelector, View view) {
        chatDifficultySelector.selectDifficulty(ChatDifficulty.ADVANCED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(ChatDifficultySelector chatDifficultySelector, View view) {
        chatDifficultySelector.selectDifficulty(ChatDifficulty.GUIDED_SPEAKING);
    }

    private final void selectDifficulty(ChatDifficulty difficulty) {
        this.selectedDifficulty = difficulty;
        FragmentKt.setFragmentResult(this, DIFFICULTY_REQUEST_KEY, BundleKt.bundleOf(TuplesKt.to(DIFFICULTY_PARAM, difficulty)));
        showCurrentDifficulty();
        dismiss();
    }

    private final void showCurrentDifficulty() {
        ImageView imageView;
        ChatDifficultySelectorBinding binding = getBinding();
        binding.difficultyBeginnerTick.setImageResource(R.color.transparent);
        binding.difficultyIntermediateTick.setImageResource(R.color.transparent);
        binding.difficultyAdvancedTick.setImageResource(R.color.transparent);
        binding.difficultyGuidedTick.setImageResource(R.color.transparent);
        int i = WhenMappings.$EnumSwitchMapping$0[this.selectedDifficulty.ordinal()];
        if (i == 1) {
            imageView = binding.difficultyBeginnerTick;
        } else if (i == 2) {
            imageView = binding.difficultyIntermediateTick;
        } else if (i == 3) {
            imageView = binding.difficultyAdvancedTick;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            imageView = binding.difficultyGuidedTick;
        }
        imageView.setImageResource(R.drawable.list_icon_selected_24);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: ChatDifficultySelector.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/components/ChatDifficultySelector$Companion;", "", "<init>", "()V", "TAG", "", "DIFFICULTY_PARAM", "DIFFICULTY_REQUEST_KEY", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/readingchats/components/ChatDifficultySelector;", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChatDifficultySelector newInstance(ChatDifficulty difficulty) {
            Intrinsics.checkNotNullParameter(difficulty, "difficulty");
            ChatDifficultySelector chatDifficultySelector = new ChatDifficultySelector();
            Bundle bundle = new Bundle();
            bundle.putSerializable(ChatDifficultySelector.DIFFICULTY_PARAM, difficulty);
            chatDifficultySelector.setArguments(bundle);
            return chatDifficultySelector;
        }
    }
}

package com.lolaspeak.lolaspeak.components;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.core.util.Consumer;
import androidx.emoji2.emojipicker.EmojiViewItem;
import androidx.emoji2.emojipicker.RecentEmojiProvider;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.EmojiPickerModalBinding;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: EmojiPickerModal.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/EmojiPickerModal;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/EmojiPickerModalBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/EmojiPickerModalBinding;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "onDestroyView", "Companion", "NeverEmptyRecentEmojiProvider", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EmojiPickerModal extends EdgeToEdgeBottomSheetDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EMOJI_PICKER_MODAL_RESULT_KEY = "EMOJI_PICKER_MODAL_RESULT_KEY";
    public static final String EMOJI_PICKER_MODAL_RESULT_PARAM = "EMOJI_PICKER_MODAL_RESULT_PARAM";
    public static final String TAG = "EmojiPickerModal";
    private EmojiPickerModalBinding _binding;

    private final EmojiPickerModalBinding getBinding() {
        EmojiPickerModalBinding emojiPickerModalBinding = this._binding;
        Intrinsics.checkNotNull(emojiPickerModalBinding);
        return emojiPickerModalBinding;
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
        this._binding = EmojiPickerModalBinding.inflate(inflater, container, false);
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
        Context context = getContext();
        if (context != null) {
            getBinding().emojiPickerView.setRecentEmojiProvider(new NeverEmptyRecentEmojiProvider(context));
        }
        getBinding().emojiPickerView.setOnEmojiPickedListener(new Consumer() { // from class: com.lolaspeak.lolaspeak.components.EmojiPickerModal$$ExternalSyntheticLambda0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                EmojiPickerModal.configureView$lambda$1(EmojiPickerModal.this, (EmojiViewItem) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(EmojiPickerModal emojiPickerModal, EmojiViewItem emojiViewItem) {
        Intrinsics.checkNotNullParameter(emojiViewItem, "emojiViewItem");
        FragmentKt.setFragmentResult(emojiPickerModal, EMOJI_PICKER_MODAL_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(EMOJI_PICKER_MODAL_RESULT_PARAM, emojiViewItem.getEmoji())));
        emojiPickerModal.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: EmojiPickerModal.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/EmojiPickerModal$Companion;", "", "<init>", "()V", "TAG", "", "EMOJI_PICKER_MODAL_RESULT_KEY", "EMOJI_PICKER_MODAL_RESULT_PARAM", "newInstance", "Lcom/lolaspeak/lolaspeak/components/EmojiPickerModal;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EmojiPickerModal newInstance() {
            return new EmojiPickerModal();
        }
    }

    /* compiled from: EmojiPickerModal.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/EmojiPickerModal$NeverEmptyRecentEmojiProvider;", "Landroidx/emoji2/emojipicker/RecentEmojiProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "recentEmojiList", "", "", "getRecentEmojiList", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordSelection", "", "emoji", "saveToPreferences", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class NeverEmptyRecentEmojiProvider implements RecentEmojiProvider {
        private static final String DEFAULT_RECENT_EMOJI = "😊";
        private static final String PREF_KEY_RECENT_EMOJI = "pref_key_recent_emoji";
        private static final String RECENT_EMOJI_LIST_FILE_NAME = ".NeverEmptyRecentEmojiProvider";
        private static final String SPLIT_CHAR = ",";
        private final List<String> recentEmojiList;
        private final SharedPreferences sharedPreferences;

        public NeverEmptyRecentEmojiProvider(Context context) {
            List split$default;
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + RECENT_EMOJI_LIST_FILE_NAME, 0);
            this.sharedPreferences = sharedPreferences;
            String string = sharedPreferences.getString(PREF_KEY_RECENT_EMOJI, null);
            ArrayList arrayList = (string == null || (split$default = StringsKt.split$default((CharSequence) string, new String[]{SPLIT_CHAR}, false, 0, 6, (Object) null)) == null || (arrayList = CollectionsKt.toMutableList((Collection) split$default)) == null) ? new ArrayList() : arrayList;
            this.recentEmojiList = arrayList;
            if (arrayList.isEmpty()) {
                recordSelection(DEFAULT_RECENT_EMOJI);
            }
        }

        @Override // androidx.emoji2.emojipicker.RecentEmojiProvider
        public Object getRecentEmojiList(Continuation<? super List<String>> continuation) {
            return this.recentEmojiList;
        }

        @Override // androidx.emoji2.emojipicker.RecentEmojiProvider
        public void recordSelection(String emoji) {
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            this.recentEmojiList.remove(emoji);
            this.recentEmojiList.add(0, emoji);
            saveToPreferences();
        }

        private final void saveToPreferences() {
            SharedPreferences sharedPreferences = this.sharedPreferences;
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(PREF_KEY_RECENT_EMOJI, CollectionsKt.joinToString$default(this.recentEmojiList, SPLIT_CHAR, null, null, 0, null, null, 62, null));
            edit.commit();
        }
    }
}

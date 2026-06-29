package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.messaging.Constants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PracticeModeChooserComponentBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModeChooserComponent.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0002#$B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0007H\u0002J\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ModeChooserComponent;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PracticeModeChooserComponentBinding;", "read", "Lcom/lolaspeak/lolaspeak/components/ModeChooserComponent$Toggle;", "listen", "remember", "toggles", "", "[Lcom/lolaspeak/lolaspeak/components/ModeChooserComponent$Toggle;", "shuffleMode", "", "currentIndex", "callback", "Lcom/lolaspeak/lolaspeak/components/ModeChooserComponent$Callback;", "initialized", "setPaddingBottom", "", "paddingBottom", "setMode", "modeIndex", "setShuffle", "updateShuffleMode", "setChecked", "index", "setCallback", "Callback", "Toggle", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ModeChooserComponent extends LinearLayout {
    private final PracticeModeChooserComponentBinding binding;
    private Callback callback;
    private int currentIndex;
    private boolean initialized;
    private Toggle listen;
    private Toggle read;
    private Toggle remember;
    private boolean shuffleMode;
    private Toggle[] toggles;

    /* compiled from: ModeChooserComponent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ModeChooserComponent$Callback;", "", "onShuffleModeChanged", "", "checked", "", "onCurrentModeChanged", "index", "", "onCloseRequested", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Callback {
        void onCloseRequested();

        void onCurrentModeChanged(int index);

        void onShuffleModeChanged(boolean checked);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModeChooserComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModeChooserComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModeChooserComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PracticeModeChooserComponentBinding inflate = PracticeModeChooserComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.shuffleMode = true;
        inflate.switchContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.ModeChooserComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModeChooserComponent._init_$lambda$0(ModeChooserComponent.this, view);
            }
        });
        inflate.switchModal.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.ModeChooserComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModeChooserComponent._init_$lambda$1(view);
            }
        });
        LinearLayout readContainer = inflate.readContainer;
        Intrinsics.checkNotNullExpressionValue(readContainer, "readContainer");
        RadioButton readToggle = inflate.readToggle;
        Intrinsics.checkNotNullExpressionValue(readToggle, "readToggle");
        ImageView readIcon = inflate.readIcon;
        Intrinsics.checkNotNullExpressionValue(readIcon, "readIcon");
        TextView readLabel = inflate.readLabel;
        Intrinsics.checkNotNullExpressionValue(readLabel, "readLabel");
        this.read = new Toggle(readContainer, readToggle, readIcon, readLabel);
        LinearLayout listenContainer = inflate.listenContainer;
        Intrinsics.checkNotNullExpressionValue(listenContainer, "listenContainer");
        RadioButton listenToggle = inflate.listenToggle;
        Intrinsics.checkNotNullExpressionValue(listenToggle, "listenToggle");
        ImageView listenIcon = inflate.listenIcon;
        Intrinsics.checkNotNullExpressionValue(listenIcon, "listenIcon");
        TextView listenLabel = inflate.listenLabel;
        Intrinsics.checkNotNullExpressionValue(listenLabel, "listenLabel");
        this.listen = new Toggle(listenContainer, listenToggle, listenIcon, listenLabel);
        LinearLayout rememberContainer = inflate.rememberContainer;
        Intrinsics.checkNotNullExpressionValue(rememberContainer, "rememberContainer");
        RadioButton rememberToggle = inflate.rememberToggle;
        Intrinsics.checkNotNullExpressionValue(rememberToggle, "rememberToggle");
        ImageView rememberIcon = inflate.rememberIcon;
        Intrinsics.checkNotNullExpressionValue(rememberIcon, "rememberIcon");
        TextView rememberLabel = inflate.rememberLabel;
        Intrinsics.checkNotNullExpressionValue(rememberLabel, "rememberLabel");
        Toggle toggle = new Toggle(rememberContainer, rememberToggle, rememberIcon, rememberLabel);
        this.remember = toggle;
        Toggle[] toggleArr = {this.read, this.listen, toggle};
        this.toggles = toggleArr;
        for (final IndexedValue indexedValue : ArraysKt.withIndex(toggleArr)) {
            ((Toggle) indexedValue.getValue()).getToggle().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.ModeChooserComponent$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ModeChooserComponent.lambda$2$0(ModeChooserComponent.this, indexedValue, view);
                }
            });
            ((Toggle) indexedValue.getValue()).getContainer().setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.components.ModeChooserComponent$$ExternalSyntheticLambda3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return ModeChooserComponent.lambda$2$1(ModeChooserComponent.this, indexedValue, view, motionEvent);
                }
            });
        }
        this.binding.switchShuffle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.components.ModeChooserComponent$$ExternalSyntheticLambda4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ModeChooserComponent._init_$lambda$3(ModeChooserComponent.this, compoundButton, z);
            }
        });
    }

    public /* synthetic */ ModeChooserComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(ModeChooserComponent modeChooserComponent, View view) {
        Callback callback = modeChooserComponent.callback;
        if (callback != null) {
            callback.onCloseRequested();
        }
    }

    static final void lambda$2$0(ModeChooserComponent modeChooserComponent, IndexedValue indexedValue, View view) {
        Callback callback = modeChooserComponent.callback;
        if (callback != null) {
            callback.onCurrentModeChanged(indexedValue.getIndex());
        }
        modeChooserComponent.setChecked(indexedValue.getIndex());
    }

    static final boolean lambda$2$1(ModeChooserComponent modeChooserComponent, IndexedValue indexedValue, View view, MotionEvent motionEvent) {
        if (modeChooserComponent.shuffleMode) {
            modeChooserComponent.shuffleMode = false;
            modeChooserComponent.binding.switchShuffle.setChecked(modeChooserComponent.shuffleMode);
            Callback callback = modeChooserComponent.callback;
            if (callback != null) {
                callback.onCurrentModeChanged(indexedValue.getIndex());
            }
            ((Toggle) indexedValue.getValue()).getToggle().setChecked(true);
            modeChooserComponent.setChecked(indexedValue.getIndex());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(ModeChooserComponent modeChooserComponent, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        modeChooserComponent.shuffleMode = z;
        modeChooserComponent.updateShuffleMode();
        if (modeChooserComponent.initialized) {
            Callback callback = modeChooserComponent.callback;
            if (callback != null) {
                callback.onCurrentModeChanged(modeChooserComponent.currentIndex);
            }
            Callback callback2 = modeChooserComponent.callback;
            if (callback2 != null) {
                callback2.onShuffleModeChanged(z);
                return;
            }
            return;
        }
        modeChooserComponent.initialized = true;
    }

    public final void setPaddingBottom(int paddingBottom) {
        LinearLayout switchModal = this.binding.switchModal;
        Intrinsics.checkNotNullExpressionValue(switchModal, "switchModal");
        LinearLayout linearLayout = switchModal;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), paddingBottom);
    }

    public final void setMode(int modeIndex) {
        if (modeIndex < 3) {
            this.currentIndex = modeIndex;
            this.toggles[modeIndex].getToggle().setChecked(true);
            setChecked(this.currentIndex);
        }
    }

    public final void setShuffle(boolean shuffleMode) {
        this.shuffleMode = shuffleMode;
        this.binding.switchShuffle.setChecked(shuffleMode);
        updateShuffleMode();
        this.initialized = true;
    }

    private final void updateShuffleMode() {
        if (this.shuffleMode) {
            this.binding.titleLabel.setText(getContext().getString(R.string.screen_practice_mode_selector_shuffle_title));
            for (Toggle toggle : this.toggles) {
                RadioButton toggle2 = toggle.getToggle();
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                toggle2.setBackground(backgroundFactory.secondaryButton(context, 32.0f, 2.0f));
                toggle.getToggle().setEnabled(false);
                toggle.getToggle().setClickable(false);
                toggle.getImage().setColorFilter(ContextCompat.getColor(getContext(), R.color.interface_int04));
                toggle.getLabel().setAlpha(0.3f);
            }
            return;
        }
        this.binding.titleLabel.setText(getContext().getString(R.string.screen_practice_mode_selector_no_shuffle_title));
        for (Toggle toggle3 : this.toggles) {
            toggle3.getToggle().setEnabled(true);
            toggle3.getToggle().setClickable(true);
        }
        this.toggles[this.currentIndex].getToggle().setChecked(true);
        setChecked(this.currentIndex);
    }

    private final void setChecked(int index) {
        this.currentIndex = index;
        for (IndexedValue indexedValue : ArraysKt.withIndex(this.toggles)) {
            ((Toggle) indexedValue.getValue()).getImage().setColorFilter((ColorFilter) null);
            if (indexedValue.getIndex() != index) {
                RadioButton toggle = ((Toggle) indexedValue.getValue()).getToggle();
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                toggle.setBackground(backgroundFactory.listItemNormal(context, 32.0f, 1.0f));
                ((Toggle) indexedValue.getValue()).getToggle().setChecked(false);
                ((Toggle) indexedValue.getValue()).getLabel().setAlpha(0.4f);
            } else {
                RadioButton toggle2 = ((Toggle) indexedValue.getValue()).getToggle();
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                toggle2.setBackground(backgroundFactory2.highlightedButton(context2, 32.0f, 1.0f));
                ((Toggle) indexedValue.getValue()).getLabel().setAlpha(1.0f);
            }
        }
    }

    public final void setCallback(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModeChooserComponent.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ModeChooserComponent$Toggle;", "", "container", "Landroid/widget/LinearLayout;", "toggle", "Landroid/widget/RadioButton;", "image", "Landroid/widget/ImageView;", "label", "Landroid/widget/TextView;", "<init>", "(Landroid/widget/LinearLayout;Landroid/widget/RadioButton;Landroid/widget/ImageView;Landroid/widget/TextView;)V", "getContainer", "()Landroid/widget/LinearLayout;", "getToggle", "()Landroid/widget/RadioButton;", "getImage", "()Landroid/widget/ImageView;", "getLabel", "()Landroid/widget/TextView;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class Toggle {
        private final LinearLayout container;
        private final ImageView image;
        private final TextView label;
        private final RadioButton toggle;

        public static /* synthetic */ Toggle copy$default(Toggle toggle, LinearLayout linearLayout, RadioButton radioButton, ImageView imageView, TextView textView, int i, Object obj) {
            if ((i & 1) != 0) {
                linearLayout = toggle.container;
            }
            if ((i & 2) != 0) {
                radioButton = toggle.toggle;
            }
            if ((i & 4) != 0) {
                imageView = toggle.image;
            }
            if ((i & 8) != 0) {
                textView = toggle.label;
            }
            return toggle.copy(linearLayout, radioButton, imageView, textView);
        }

        /* renamed from: component1, reason: from getter */
        public final LinearLayout getContainer() {
            return this.container;
        }

        /* renamed from: component2, reason: from getter */
        public final RadioButton getToggle() {
            return this.toggle;
        }

        /* renamed from: component3, reason: from getter */
        public final ImageView getImage() {
            return this.image;
        }

        /* renamed from: component4, reason: from getter */
        public final TextView getLabel() {
            return this.label;
        }

        public final Toggle copy(LinearLayout container, RadioButton toggle, ImageView image, TextView label) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Toggle(container, toggle, image, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            return Intrinsics.areEqual(this.container, toggle.container) && Intrinsics.areEqual(this.toggle, toggle.toggle) && Intrinsics.areEqual(this.image, toggle.image) && Intrinsics.areEqual(this.label, toggle.label);
        }

        public int hashCode() {
            return (((((this.container.hashCode() * 31) + this.toggle.hashCode()) * 31) + this.image.hashCode()) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Toggle(container=" + this.container + ", toggle=" + this.toggle + ", image=" + this.image + ", label=" + this.label + ")";
        }

        public Toggle(LinearLayout container, RadioButton toggle, ImageView image, TextView label) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(label, "label");
            this.container = container;
            this.toggle = toggle;
            this.image = image;
            this.label = label;
        }




    }
}

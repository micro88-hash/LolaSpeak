package com.lolaspeak.lolaspeak.components;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.media3.common.C;
import com.bumptech.glide.Glide;
import com.lolaspeak.lolaspeak.databinding.InnerNotificationBannerBinding;
import com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InnerNotificationBanner.kt */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006*\u0001\u001f\u0018\u0000 !2\u00020\u0001:\u0003!\"#BY\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\r\u0010\u001e\u001a\u00020\u001fH\u0002¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner;", "", "activity", "Landroid/app/Activity;", "type", "Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$NotificationType;", "duration", "", "title", "", "message", "parentView", "Landroid/view/View;", "iconUrl", "iconRes", "", "bgRes", "<init>", "(Landroid/app/Activity;Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$NotificationType;JLjava/lang/String;Ljava/lang/String;Landroid/view/View;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "popupWindow", "Landroid/widget/PopupWindow;", "handler", "Landroid/os/Handler;", "show", "", "closeInternal", "setupView", "binding", "Lcom/lolaspeak/lolaspeak/databinding/InnerNotificationBannerBinding;", "getSwipeTouchListener", "com/lolaspeak/lolaspeak/components/InnerNotificationBanner$getSwipeTouchListener$1", "()Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$getSwipeTouchListener$1;", "Companion", "NotificationType", "Builder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InnerNotificationBanner {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static WeakReference<InnerNotificationBanner> currentBannerRef;
    private final Activity activity;
    private final Integer bgRes;
    private final long duration;
    private Handler handler;
    private final Integer iconRes;
    private final String iconUrl;
    private final String message;
    private final View parentView;
    private PopupWindow popupWindow;
    private final String title;
    private final NotificationType type;

    public /* synthetic */ InnerNotificationBanner(Activity activity, NotificationType notificationType, long j, String str, String str2, View view, String str3, Integer num, Integer num2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, notificationType, j, str, str2, view, str3, num, num2);
    }

    private InnerNotificationBanner(Activity activity, NotificationType notificationType, long j, String str, String str2, View view, String str3, Integer num, Integer num2) {
        this.activity = activity;
        this.type = notificationType;
        this.duration = j;
        this.title = str;
        this.message = str2;
        this.parentView = view;
        this.iconUrl = str3;
        this.iconRes = num;
        this.bgRes = num2;
    }

    public final void show() {
        Companion companion = INSTANCE;
        if (companion.getCurrentBanner() != null) {
            return;
        }
        companion.setCurrentBanner(this);
        View view = this.parentView;
        if (view == null) {
            view = this.activity.findViewById(R.id.content).getRootView();
        }
        if (view == null || view.getWindowToken() == null) {
            return;
        }
        InnerNotificationBannerBinding inflate = InnerNotificationBannerBinding.inflate(this.activity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setupView(inflate);
        PopupWindow popupWindow = new PopupWindow((View) inflate.getRoot(), -1, -2, false);
        popupWindow.setAnimationStyle(com.lolaspeak.lolaspeak.R.style.InnerNotificationBanner);
        popupWindow.showAtLocation(view, 48, 0, 0);
        Handler handler = new Handler(Looper.getMainLooper());
        this.handler = handler;
        Intrinsics.checkNotNull(handler);
        handler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.InnerNotificationBanner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InnerNotificationBanner.this.closeInternal();
            }
        }, this.duration);
        this.popupWindow = popupWindow;
        inflate.getRoot().setOnTouchListener(getSwipeTouchListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeInternal() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        INSTANCE.setCurrentBanner(null);
    }

    private final void setupView(InnerNotificationBannerBinding binding) {
        Pair pair;
        int intValue;
        switch (this.type) {
            case NotificationType.GIFT:
                pair = TuplesKt.to(com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_gift, com.lolaspeak.lolaspeak.R.drawable.notification_icon_gift);
                break;
            case NotificationType.POINTER:
                pair = TuplesKt.to(com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_gift, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.notification_icon_pointer));
                break;
            case NotificationType.ERROR:
                pair = TuplesKt.to(com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_error, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.notification_icon_error));
                break;
            case NotificationType.INFORMATION:
                pair = TuplesKt.to(com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_info, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.notification_icon_info));
                break;
            case NotificationType.SUCCESS:
                pair = TuplesKt.to(com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_success, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.notification_icon_success));
                break;
            case NotificationType.WARNING:
                pair = TuplesKt.to(com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_warning, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.notification_icon_warning));
                break;
            case NotificationType.CUSTOM:
                pair = TuplesKt.to(null, null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Integer num = (Integer) pair.component1();
        Integer num2 = (Integer) pair.component2();
        if (this.type == NotificationType.CUSTOM) {
            Integer num3 = this.bgRes;
            intValue = num3 != null ? num3.intValue() : com.lolaspeak.lolaspeak.R.drawable.bg_inner_notification_gift;
        } else {
            Intrinsics.checkNotNull(num);
            intValue = num.intValue();
        }
        binding.container.setBackgroundResource(intValue);
        if (this.type == NotificationType.CUSTOM) {
            String str = this.iconUrl;
            if (str != null && str.length() != 0) {
                Activity activity = this.activity;
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
                Intrinsics.checkNotNullExpressionValue(Glide.with((Context) activity).load(this.iconUrl).into(binding.icon), "into(...)");
            } else if (this.iconRes != null) {
                binding.icon.setImageResource(this.iconRes.intValue());
            } else {
                binding.icon.setVisibility(View.GONE);
            }
        } else {
            ImageView imageView = binding.icon;
            Intrinsics.checkNotNull(num2);
            imageView.setImageResource(num2.intValue());
        }
        binding.title.setText(this.title);
        if (this.message.length() > 0) {
            binding.message.setText(this.message);
        } else {
            binding.message.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.lolaspeak.lolaspeak.components.InnerNotificationBanner$getSwipeTouchListener$1] */
    private final OnSwipeTouchListener getSwipeTouchListener() {
        final Activity activity = this.activity;
        return new OnSwipeTouchListener(activity) {
            @Override // com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener
            public void onSwipeTop() {
                InnerNotificationBanner.this.closeInternal();
            }

            @Override // com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener
            public void onSwipeRight() {
                InnerNotificationBanner.this.closeInternal();
            }

            @Override // com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener
            public void onSwipeLeft() {
                InnerNotificationBanner.this.closeInternal();
            }

            @Override // com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener
            public void onSingleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InnerNotificationBanner.this.closeInternal();
            }
        };
    }

    /* compiled from: InnerNotificationBanner.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$Companion;", "", "<init>", "()V", "currentBannerRef", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner;", "close", "", "setCurrentBanner", "banner", "getCurrentBanner", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void close() {
            InnerNotificationBanner innerNotificationBanner;
            WeakReference weakReference = InnerNotificationBanner.currentBannerRef;
            if (weakReference == null || (innerNotificationBanner = (InnerNotificationBanner) weakReference.get()) == null) {
                return;
            }
            innerNotificationBanner.closeInternal();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setCurrentBanner(InnerNotificationBanner banner) {
            InnerNotificationBanner.currentBannerRef = banner != null ? new WeakReference(banner) : null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InnerNotificationBanner getCurrentBanner() {
            WeakReference weakReference = InnerNotificationBanner.currentBannerRef;
            if (weakReference != null) {
                return (InnerNotificationBanner) weakReference.get();
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InnerNotificationBanner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "GIFT", "POINTER", "ERROR", "INFORMATION", "SUCCESS", "WARNING", "CUSTOM", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotificationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ NotificationType[] $VALUES;
        public static final NotificationType GIFT = new NotificationType("GIFT", 0);
        public static final NotificationType POINTER = new NotificationType("POINTER", 1);
        public static final NotificationType ERROR = new NotificationType("ERROR", 2);
        public static final NotificationType INFORMATION = new NotificationType("INFORMATION", 3);
        public static final NotificationType SUCCESS = new NotificationType("SUCCESS", 4);
        public static final NotificationType WARNING = new NotificationType("WARNING", 5);
        public static final NotificationType CUSTOM = new NotificationType("CUSTOM", 6);

        private static final /* synthetic */ NotificationType[] $values() {
            return new NotificationType[]{GIFT, POINTER, ERROR, INFORMATION, SUCCESS, WARNING, CUSTOM};
        }

        public static EnumEntries<NotificationType> getEntries() {
            return $ENTRIES;
        }

        public static NotificationType valueOf(String str) {
            return (NotificationType) Enum.valueOf(NotificationType.class, str);
        }

        public static NotificationType[] values() {
            return (NotificationType[]) $VALUES.clone();
        }

        private NotificationType(String str, int i) {
        }

        static {
            NotificationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: InnerNotificationBanner.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$Builder;", "", "activity", "Landroid/app/Activity;", "parentView", "Landroid/view/View;", "<init>", "(Landroid/app/Activity;Landroid/view/View;)V", "type", "Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner$NotificationType;", "duration", "", "title", "", "message", "iconUrl", "iconRes", "", "Ljava/lang/Integer;", "bgRes", "url", "res", "build", "Lcom/lolaspeak/lolaspeak/components/InnerNotificationBanner;", "show", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        private final Activity activity;
        private Integer bgRes;
        private long duration;
        private Integer iconRes;
        private String iconUrl;
        private String message;
        private final View parentView;
        private String title;
        private NotificationType type;

        public Builder(Activity activity, View view) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activity = activity;
            this.parentView = view;
            this.type = NotificationType.INFORMATION;
            this.duration = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.title = "";
            this.message = "";
        }

        public /* synthetic */ Builder(Activity activity, View view, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, (i & 2) != 0 ? null : view);
        }

        public final Builder type(NotificationType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            return this;
        }

        public final Builder duration(long duration) {
            this.duration = duration;
            return this;
        }

        public final Builder title(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            return this;
        }

        public final Builder message(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            return this;
        }

        public final Builder iconUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.iconUrl = url;
            return this;
        }

        public final Builder iconRes(int res) {
            this.iconRes = Integer.valueOf(res);
            return this;
        }

        public final Builder bgRes(int res) {
            this.bgRes = Integer.valueOf(res);
            return this;
        }

        public final InnerNotificationBanner build() {
            return new InnerNotificationBanner(this.activity, this.type, this.duration, this.title, this.message, this.parentView, this.iconUrl, this.iconRes, this.bgRes, null);
        }

        public final InnerNotificationBanner show() {
            InnerNotificationBanner build = build();
            build.show();
            return build;
        }
    }
}

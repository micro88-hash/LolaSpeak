package com.lolaspeak.lolaspeak.networking;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadImageTask.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bJ*\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bJ6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/DownloadImageTask;", "", "bmImage", "Landroid/widget/ImageView;", "<init>", "(Landroid/widget/ImageView;)V", "execute", "", "imageUrl", "", "complete", "Lkotlin/Function0;", "animate", "", "context", "Landroid/content/Context;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DownloadImageTask {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ImageView bmImage;

    public DownloadImageTask(ImageView bmImage) {
        Intrinsics.checkNotNullParameter(bmImage, "bmImage");
        this.bmImage = bmImage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void execute$default(DownloadImageTask downloadImageTask, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        downloadImageTask.execute(str, function0);
    }

    public final void execute(String imageUrl, Function0<Unit> complete) {
        Context context = this.bmImage.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        execute(context, imageUrl, true, complete);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void execute$default(DownloadImageTask downloadImageTask, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        downloadImageTask.execute(str, z, function0);
    }

    public final void execute(String imageUrl, boolean animate, Function0<Unit> complete) {
        Context context = this.bmImage.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        execute(context, imageUrl, animate, complete);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void execute$default(DownloadImageTask downloadImageTask, Context context, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        downloadImageTask.execute(context, str, z, function0);
    }

    public final void execute(Context context, String imageUrl, boolean animate, final Function0<Unit> complete) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = imageUrl;
        if (str == null || str.length() == 0) {
            this.bmImage.setImageResource(R.color.transparent);
            if (complete != null) {
                complete.invoke();
                return;
            }
            return;
        }
        if (INSTANCE.isValidContextForGlide(context)) {
            RequestBuilder<Drawable> load = Glide.with(context).load(imageUrl);
            if (animate) {
                load.transition(DrawableTransitionOptions.withCrossFade());
            }
            load.listener(new RequestListener<Drawable>() { // from class: com.lolaspeak.lolaspeak.networking.DownloadImageTask$execute$2
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                    Intrinsics.checkNotNullParameter(target, "target");
                    Function0<Unit> function0 = complete;
                    if (function0 == null) {
                        return false;
                    }
                    function0.invoke();
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    Function0<Unit> function0 = complete;
                    if (function0 == null) {
                        return false;
                    }
                    function0.invoke();
                    return false;
                }
            }).into(this.bmImage);
        }
    }

    /* compiled from: DownloadImageTask.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/DownloadImageTask$Companion;", "", "<init>", "()V", "preload", "", "context", "Landroid/content/Context;", "imageUrl", "", "isValidContextForGlide", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void preload(Context context, String imageUrl) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!isValidContextForGlide(context) || (str = imageUrl) == null || str.length() == 0) {
                return;
            }
            Glide.with(context).load(imageUrl).preload();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isValidContextForGlide(Context context) {
            if (context == null) {
                return false;
            }
            if (!(context instanceof Activity)) {
                return true;
            }
            Activity activity = (Activity) context;
            return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
        }
    }
}

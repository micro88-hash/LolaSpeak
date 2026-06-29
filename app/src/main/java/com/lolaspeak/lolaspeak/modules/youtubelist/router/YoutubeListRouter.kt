package com.lolaspeak.lolaspeak.modules.youtubelist.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity;
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeListRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubelist/router/YoutubeListRouter;", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/router/YoutubeListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/activity/YoutubeListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeListRouter implements YoutubeListRouterInput {
    private final WeakReference<YoutubeListActivity> activity;

    public YoutubeListRouter(WeakReference<YoutubeListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouterInput
    public void close() {
        YoutubeListActivity youtubeListActivity = this.activity.get();
        if (youtubeListActivity != null) {
            youtubeListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouterInput
    public void openYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        Intent intent = new Intent(this.activity.get(), (Class<?>) YoutubeVideoActivity.class);
        intent.putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.getVideoId());
        intent.putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.getImage());
        YoutubeListActivity youtubeListActivity = this.activity.get();
        if (youtubeListActivity != null) {
            youtubeListActivity.startActivity(intent);
        }
    }
}

package com.lolaspeak.lolaspeak.modules.youtubelist.presenter;

import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeListPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubelist/presenter/YoutubeListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/presenter/YoutubeListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/activity/YoutubeListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentVideoList", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "presentYoutubeVideo", "youtubeVideo", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeListPresenter implements YoutubeListPresenterInput {
    private final WeakReference<YoutubeListActivityInput> activity;

    public YoutubeListPresenter(WeakReference<YoutubeListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenterInput
    public void close() {
        YoutubeListActivityInput youtubeListActivityInput = this.activity.get();
        if (youtubeListActivityInput != null) {
            youtubeListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenterInput
    public void presentLoaderState(boolean visible) {
        YoutubeListActivityInput youtubeListActivityInput = this.activity.get();
        if (youtubeListActivityInput != null) {
            youtubeListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenterInput
    public void presentVideoList(List<YoutubeVideo> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        YoutubeListActivityInput youtubeListActivityInput = this.activity.get();
        if (youtubeListActivityInput != null) {
            youtubeListActivityInput.displayVideoList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.presenter.YoutubeListPresenterInput
    public void presentYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        YoutubeListActivityInput youtubeListActivityInput = this.activity.get();
        if (youtubeListActivityInput != null) {
            youtubeListActivityInput.displayYoutubeVideo(youtubeVideo);
        }
    }
}

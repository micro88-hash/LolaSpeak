package com.lolaspeak.lolaspeak.modules.watch.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.asksira.loopingviewpager.LoopingPagerAdapter;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchPack;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendedVideosAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0014J \u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0014R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/RecommendedVideosAdapter;", "Lcom/asksira/loopingviewpager/LoopingPagerAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "itemList", "", "onStartClicked", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "inflateView", "Landroid/view/View;", "viewType", "", "container", "Landroid/view/ViewGroup;", "listPosition", "bindView", "convertView", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecommendedVideosAdapter extends LoopingPagerAdapter<RecommendedWatchVideo> {
    private final Function1<RecommendedWatchVideo, Unit> onStartClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendedVideosAdapter(List<RecommendedWatchVideo> itemList, Function1<? super RecommendedWatchVideo, Unit> onStartClicked) {
        super(itemList, true);
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(onStartClicked, "onStartClicked");
        this.onStartClicked = onStartClicked;
    }

    @Override // com.asksira.loopingviewpager.LoopingPagerAdapter
    protected View inflateView(int viewType, ViewGroup container, int listPosition) {
        Intrinsics.checkNotNullParameter(container, "container");
        RecommendedWatchVideoItemBinding inflate = RecommendedWatchVideoItemBinding.inflate(LayoutInflater.from(container.getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout linearLayout = inflate.startButton;
        BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        linearLayout.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.asksira.loopingviewpager.LoopingPagerAdapter
    protected void bindView(View convertView, int listPosition, int viewType) {
        final RecommendedWatchVideo recommendedWatchVideo;
        int i;
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        List<RecommendedWatchVideo> itemList = getItemList();
        if (itemList == null || (recommendedWatchVideo = itemList.get(listPosition)) == null) {
            return;
        }
        RecommendedWatchVideoItemBinding bind = RecommendedWatchVideoItemBinding.bind(convertView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        ImageView coverImage = bind.coverImage;
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
        DownloadImageTask.execute$default(new DownloadImageTask(coverImage), recommendedWatchVideo.getCoverImage(), null, 2, null);
        bind.startButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.RecommendedVideosAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendedVideosAdapter.bindView$lambda$0$0$0(RecommendedVideosAdapter.this, recommendedWatchVideo, view);
            }
        });
        TextView textView = bind.startButtonText;
        if (!recommendedWatchVideo.getAvailable()) {
            i = R.string.screen_journey_unlock;
        } else if (recommendedWatchVideo.getViewed()) {
            i = R.string.screen_watch_header_play_again;
        } else {
            i = R.string.screen_watch_header_play;
        }
        textView.setText(i);
        ImageView imageView = bind.startButtonLockIcon;
        if (recommendedWatchVideo.getAvailable()) {
            i2 = R.drawable.ic_play_black_24;
        } else {
            i2 = R.drawable.ic_journey_star;
        }
        imageView.setImageResource(i2);
        bind.watchVideoTitle.setText(recommendedWatchVideo.getName());
        TextView textView2 = bind.watchPackTitle;
        RecommendedWatchPack pack = recommendedWatchVideo.getPack();
        if (pack == null || (str = pack.getTitle()) == null) {
            str = "";
        }
        textView2.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0$0$0(RecommendedVideosAdapter recommendedVideosAdapter, RecommendedWatchVideo recommendedWatchVideo, View view) {
        recommendedVideosAdapter.onStartClicked.invoke(recommendedWatchVideo);
    }
}

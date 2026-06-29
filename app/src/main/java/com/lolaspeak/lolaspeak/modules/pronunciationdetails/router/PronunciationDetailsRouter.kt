package com.lolaspeak.lolaspeak.modules.pronunciationdetails.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationDetailsRouter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/router/PronunciationDetailsRouter;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/router/PronunciationDetailsRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/activity/PronunciationDetailsActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openSymbolWatchVideo", "watchVideoId", "", "openWordsCollectionSelector", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationDetailsRouter implements PronunciationDetailsRouterInput {
    private final WeakReference<PronunciationDetailsActivity> activity;

    public PronunciationDetailsRouter(WeakReference<PronunciationDetailsActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouterInput
    public void close() {
        PronunciationDetailsActivity pronunciationDetailsActivity = this.activity.get();
        if (pronunciationDetailsActivity != null) {
            pronunciationDetailsActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouterInput
    public void openSymbolWatchVideo(int watchVideoId) {
        PronunciationDetailsActivity pronunciationDetailsActivity = this.activity.get();
        if (pronunciationDetailsActivity != null) {
            Intent intent = new Intent(pronunciationDetailsActivity, (Class<?>) TipsActivity.class);
            intent.putExtra("TIP_ID_EXTRA", watchVideoId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION_DETAILS);
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO);
            pronunciationDetailsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        PronunciationDetailsActivity pronunciationDetailsActivity = this.activity.get();
        if (pronunciationDetailsActivity != null) {
            Intent intent = new Intent(pronunciationDetailsActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION_DETAILS);
            launcher.launch(intent);
        }
    }
}

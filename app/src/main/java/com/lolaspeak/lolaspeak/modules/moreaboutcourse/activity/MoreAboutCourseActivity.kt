package com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityMoreAboutCourseBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.MoreAboutCourseConfigurator;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.BenefitsViewAdapter;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.StatsViewAdapter;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractorInput;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.router.MoreAboutCourseRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoreAboutCourseActivity.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\u0016\u0010\u0017\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0016\u0010\u001e\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0019H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/activity/MoreAboutCourseActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/activity/MoreAboutCourseActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/interactor/MoreAboutCourseInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/router/MoreAboutCourseRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityMoreAboutCourseBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "setTitleImage", "courseTitleImageUrl", "", "setCourseDescription", "description", "setBenefitsData", "benefits", "", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/Benefit;", "setEnglishLevel", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "showCourseStats", "statsItems", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/model/StatsItem;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MoreAboutCourseActivity extends LocalizedActivity implements MoreAboutCourseActivityInput {
    public static final String COURSE_DATA_EXTRA = "COURSE_DATA_EXTRA";
    private ActivityMoreAboutCourseBinding binding;
    private MoreAboutCourseInteractorInput interactor;
    private MoreAboutCourseRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMoreAboutCourseBinding inflate = ActivityMoreAboutCourseBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        MoreAboutCourseInteractorInput moreAboutCourseInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        MoreAboutCourseConfigurator.INSTANCE.configure(this);
        configureView();
        MoreAboutCourseInteractorInput moreAboutCourseInteractorInput2 = this.interactor;
        if (moreAboutCourseInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            moreAboutCourseInteractorInput = moreAboutCourseInteractorInput2;
        }
        moreAboutCourseInteractorInput.initialize();
    }

    public final void configure(MoreAboutCourseInteractorInput interactor, MoreAboutCourseRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding = this.binding;
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding2 = null;
        if (activityMoreAboutCourseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding = null;
        }
        activityMoreAboutCourseBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreAboutCourseActivity.configureView$lambda$0(MoreAboutCourseActivity.this, view);
            }
        });
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding3 = this.binding;
        if (activityMoreAboutCourseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding3 = null;
        }
        activityMoreAboutCourseBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding4 = this.binding;
        if (activityMoreAboutCourseBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding4;
        }
        activityMoreAboutCourseBinding2.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreAboutCourseActivity.configureView$lambda$1(MoreAboutCourseActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(MoreAboutCourseActivity moreAboutCourseActivity, View view) {
        MoreAboutCourseInteractorInput moreAboutCourseInteractorInput = moreAboutCourseActivity.interactor;
        if (moreAboutCourseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            moreAboutCourseInteractorInput = null;
        }
        moreAboutCourseInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(MoreAboutCourseActivity moreAboutCourseActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        MoreAboutCourseInteractorInput moreAboutCourseInteractorInput = moreAboutCourseActivity.interactor;
        if (moreAboutCourseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            moreAboutCourseInteractorInput = null;
        }
        moreAboutCourseInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
    public void close() {
        MoreAboutCourseRouterInput moreAboutCourseRouterInput = this.router;
        if (moreAboutCourseRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            moreAboutCourseRouterInput = null;
        }
        moreAboutCourseRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
    public void setTitleImage(String courseTitleImageUrl) {
        Intrinsics.checkNotNullParameter(courseTitleImageUrl, "courseTitleImageUrl");
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding = this.binding;
        if (activityMoreAboutCourseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding = null;
        }
        ImageView courseTitleImage = activityMoreAboutCourseBinding.courseTitleImage;
        Intrinsics.checkNotNullExpressionValue(courseTitleImage, "courseTitleImage");
        DownloadImageTask.execute$default(new DownloadImageTask(courseTitleImage), courseTitleImageUrl, null, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
    public void setCourseDescription(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding = this.binding;
        if (activityMoreAboutCourseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding = null;
        }
        activityMoreAboutCourseBinding.courseDescription.setText(description);
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
    public void setBenefitsData(List<Benefit> benefits) {
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding = this.binding;
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding2 = null;
        if (activityMoreAboutCourseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding = null;
        }
        RecyclerView recyclerView = activityMoreAboutCourseBinding.benefitsRecyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding3 = this.binding;
        if (activityMoreAboutCourseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding3;
        }
        activityMoreAboutCourseBinding2.benefitsRecyclerView.setAdapter(new BenefitsViewAdapter(benefits));
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
    public void setEnglishLevel(EnglishLevel englishLevel) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding = this.binding;
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding2 = null;
        if (activityMoreAboutCourseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding = null;
        }
        activityMoreAboutCourseBinding.englishLevelLabel.setText(englishLevel.getTitleResource());
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding3 = this.binding;
        if (activityMoreAboutCourseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding3;
        }
        activityMoreAboutCourseBinding2.englishLevelImage.setImageResource(englishLevel.getImageResource());
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
    public void showCourseStats(List<StatsItem> statsItems) {
        Intrinsics.checkNotNullParameter(statsItems, "statsItems");
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding = this.binding;
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding2 = null;
        if (activityMoreAboutCourseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMoreAboutCourseBinding = null;
        }
        activityMoreAboutCourseBinding.statsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        ActivityMoreAboutCourseBinding activityMoreAboutCourseBinding3 = this.binding;
        if (activityMoreAboutCourseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding3;
        }
        activityMoreAboutCourseBinding2.statsRecyclerView.setAdapter(new StatsViewAdapter(statsItems));
    }
}

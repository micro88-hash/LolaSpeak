package com.lolaspeak.lolaspeak.modules.courselist.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter;
import com.lolaspeak.lolaspeak.databinding.ActivityCourseListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.courselist.CourseListConfigurator;
import com.lolaspeak.lolaspeak.modules.courselist.adapters.CourseListItemAdapter;
import com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractorInput;
import com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.networking.model.speak.Course;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CourseListActivity.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/courselist/activity/CourseListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/courselist/activity/CourseListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/courselist/interactor/CourseListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/courselist/router/CourseListRouterInput;", "courseListHeaderAdapter", "Lcom/lolaspeak/lolaspeak/components/SpeakListHeaderAdapter;", "courseListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/courselist/adapters/CourseListItemAdapter;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityCourseListBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayCourse", "courseId", "", "displayCourseList", "courses", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/Course;", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CourseListActivity extends LocalizedActivity implements CourseListActivityInput {
    private ActivityCourseListBinding binding;
    private SpeakListHeaderAdapter courseListHeaderAdapter;
    private CourseListItemAdapter courseListItemAdapter;
    private CourseListInteractorInput interactor;
    private CourseListRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCourseListBinding inflate = ActivityCourseListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (!ResourcesExtKt.isRtl(resources)) {
            Slidr.attach(this);
        }
        CourseListConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(CourseListInteractorInput interactor, CourseListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityCourseListBinding activityCourseListBinding = this.binding;
        CourseListItemAdapter courseListItemAdapter = null;
        if (activityCourseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCourseListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityCourseListBinding.courseListRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = CourseListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityCourseListBinding activityCourseListBinding2 = this.binding;
        if (activityCourseListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCourseListBinding2 = null;
        }
        activityCourseListBinding2.courseListRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        SpeakListHeaderAdapter speakListHeaderAdapter = new SpeakListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1;
                configureView$lambda$1 = CourseListActivity.configureView$lambda$1(CourseListActivity.this);
                return configureView$lambda$1;
            }
        }, null, null, 6, null);
        this.courseListHeaderAdapter = speakListHeaderAdapter;
        speakListHeaderAdapter.setData(SpeakPracticeType.EXPERIENCES, false);
        this.courseListItemAdapter = new CourseListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$2;
                configureView$lambda$2 = CourseListActivity.configureView$lambda$2(CourseListActivity.this, (Course) obj);
                return configureView$lambda$2;
            }
        });
        ActivityCourseListBinding activityCourseListBinding3 = this.binding;
        if (activityCourseListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCourseListBinding3 = null;
        }
        RecyclerView recyclerView = activityCourseListBinding3.courseListRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        SpeakListHeaderAdapter speakListHeaderAdapter2 = this.courseListHeaderAdapter;
        if (speakListHeaderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseListHeaderAdapter");
            speakListHeaderAdapter2 = null;
        }
        adapterArr[0] = speakListHeaderAdapter2;
        CourseListItemAdapter courseListItemAdapter2 = this.courseListItemAdapter;
        if (courseListItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseListItemAdapter");
        } else {
            courseListItemAdapter = courseListItemAdapter2;
        }
        adapterArr[1] = courseListItemAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(CourseListActivity courseListActivity) {
        CourseListInteractorInput courseListInteractorInput = courseListActivity.interactor;
        if (courseListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            courseListInteractorInput = null;
        }
        courseListInteractorInput.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(CourseListActivity courseListActivity, Course it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityCourseListBinding activityCourseListBinding = courseListActivity.binding;
        CourseListInteractorInput courseListInteractorInput = null;
        if (activityCourseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCourseListBinding = null;
        }
        RecyclerView courseListRecyclerView = activityCourseListBinding.courseListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(courseListRecyclerView, "courseListRecyclerView");
        ViewExtKt.performHapticFeedback(courseListRecyclerView);
        CourseListInteractorInput courseListInteractorInput2 = courseListActivity.interactor;
        if (courseListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            courseListInteractorInput = courseListInteractorInput2;
        }
        courseListInteractorInput.requestCourse(it);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        CourseListInteractorInput courseListInteractorInput = this.interactor;
        if (courseListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            courseListInteractorInput = null;
        }
        courseListInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
    public void close() {
        CourseListRouterInput courseListRouterInput = this.router;
        if (courseListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            courseListRouterInput = null;
        }
        courseListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
    public void displayCourse(int courseId) {
        CourseListRouterInput courseListRouterInput = this.router;
        if (courseListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            courseListRouterInput = null;
        }
        courseListRouterInput.openCourse(courseId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
    public void displayCourseList(List<Course> courses) {
        Intrinsics.checkNotNullParameter(courses, "courses");
        CourseListItemAdapter courseListItemAdapter = this.courseListItemAdapter;
        ActivityCourseListBinding activityCourseListBinding = null;
        if (courseListItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("courseListItemAdapter");
            courseListItemAdapter = null;
        }
        courseListItemAdapter.submitList(courses);
        ActivityCourseListBinding activityCourseListBinding2 = this.binding;
        if (activityCourseListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCourseListBinding = activityCourseListBinding2;
        }
        activityCourseListBinding.loader.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
    public void displayAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        CourseListRouterInput courseListRouterInput = this.router;
        if (courseListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            courseListRouterInput = null;
        }
        courseListRouterInput.openAchievement(achievement);
    }

    @Override // com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        CourseListRouterInput courseListRouterInput = this.router;
        if (courseListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            courseListRouterInput = null;
        }
        courseListRouterInput.openStreakDayCompleted(streakProgress);
    }
}

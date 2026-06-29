package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ScalingHeaderView;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchSummaryListItemAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: FirstLaunchSummaryViewHolder.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Jf\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchSummaryViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchSummaryViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchSummaryViewBinding;)V", "strugglesListAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchSummaryListItemAdapter;", "whysListAdapter", "topicsListAdapter", "howsListAdapter", "setSummaryData", "", "name", "", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "currentLanguage", "currentLanguageName", "struggleItems", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "whysItems", "topicItems", "howsItems", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchSummaryViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private final FirstLaunchSummaryViewBinding binding;
    private final FirstLaunchSummaryListItemAdapter howsListAdapter;
    private final FirstLaunchSummaryListItemAdapter strugglesListAdapter;
    private final FirstLaunchSummaryListItemAdapter topicsListAdapter;
    private final FirstLaunchSummaryListItemAdapter whysListAdapter;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchSummaryViewHolder(final com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding r14) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding):void");
    }

    public final void setSummaryData(String name, EnglishLevel englishLevel, PracticeGoal practiceGoal, String currentLanguage, String currentLanguageName, List<FirstLaunchSummaryListItem> struggleItems, List<FirstLaunchSummaryListItem> whysItems, List<FirstLaunchSummaryListItem> topicItems, List<FirstLaunchSummaryListItem> howsItems) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(currentLanguageName, "currentLanguageName");
        Intrinsics.checkNotNullParameter(struggleItems, "struggleItems");
        Intrinsics.checkNotNullParameter(whysItems, "whysItems");
        Intrinsics.checkNotNullParameter(topicItems, "topicItems");
        Intrinsics.checkNotNullParameter(howsItems, "howsItems");
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        FirstLaunchSummaryViewBinding firstLaunchSummaryViewBinding = this.binding;
        if (name.length() == 0) {
            ScalingHeaderView scalingHeaderView = firstLaunchSummaryViewBinding.headerView;
            String string = context.getString(R.string.onboarding_summary_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            scalingHeaderView.setTitleText(string);
        } else {
            String string2 = context.getString(R.string.onboarding_summary_header_with_name, name);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            firstLaunchSummaryViewBinding.headerView.setTitleText(string2);
        }
        firstLaunchSummaryViewBinding.englishLevelItem.itemIcon.setImageResource(englishLevel.getImageResource());
        firstLaunchSummaryViewBinding.englishLevelItem.itemLabel.setText(englishLevel.getTitleResource());
        firstLaunchSummaryViewBinding.practiceGoalItem.itemIcon.setImageResource(practiceGoal.getIconResource());
        firstLaunchSummaryViewBinding.practiceGoalItem.itemLabel.setText(practiceGoal.getTitle(context));
        firstLaunchSummaryViewBinding.languageItemIcon.setImageResource(UserLanguageHelper.INSTANCE.getIconResource(currentLanguage));
        String string3 = context.getString(R.string.onboarding_summary_language_description, currentLanguageName);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        SpannableString spannableString = new SpannableString(string3);
        SpannableString spannableString2 = spannableString;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, currentLanguageName, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.text_label01)), indexOf$default, currentLanguageName.length() + indexOf$default, 33);
        firstLaunchSummaryViewBinding.languageItemLabel.setText(spannableString2, TextView.BufferType.SPANNABLE);
        if (struggleItems.isEmpty()) {
            firstLaunchSummaryViewBinding.strugglesContainer.getRoot().setVisibility(8);
        } else {
            firstLaunchSummaryViewBinding.strugglesContainer.getRoot().setVisibility(0);
            this.strugglesListAdapter.submitList(struggleItems);
        }
        if (whysItems.isEmpty()) {
            firstLaunchSummaryViewBinding.whysContainer.getRoot().setVisibility(8);
        } else {
            firstLaunchSummaryViewBinding.whysContainer.getRoot().setVisibility(0);
            this.whysListAdapter.submitList(whysItems);
        }
        if (topicItems.isEmpty()) {
            firstLaunchSummaryViewBinding.topicsContainer.getRoot().setVisibility(8);
        } else {
            firstLaunchSummaryViewBinding.topicsContainer.getRoot().setVisibility(0);
            this.topicsListAdapter.submitList(topicItems);
        }
        if (howsItems.isEmpty()) {
            firstLaunchSummaryViewBinding.howsContainer.getRoot().setVisibility(8);
        } else {
            firstLaunchSummaryViewBinding.howsContainer.getRoot().setVisibility(0);
            this.howsListAdapter.submitList(howsItems);
        }
    }
}

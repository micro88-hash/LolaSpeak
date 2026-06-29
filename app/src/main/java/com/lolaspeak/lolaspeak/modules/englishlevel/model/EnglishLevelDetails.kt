package com.lolaspeak.lolaspeak.modules.englishlevel.model;

import android.content.Context;
import android.content.res.Resources;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetailsItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelDetails.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetails;", "", "fromLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "toLevel", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;)V", "getTitle", "", "context", "Landroid/content/Context;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem;", "getItems", "()Ljava/util/List;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevelDetails {
    private final EnglishLevel fromLevel;
    private final List<EnglishLevelDetailsItem> items;
    private final EnglishLevel toLevel;

    public EnglishLevelDetails(EnglishLevel fromLevel, EnglishLevel toLevel) {
        List<EnglishLevelDetailsItem> listOf;
        Intrinsics.checkNotNullParameter(fromLevel, "fromLevel");
        Intrinsics.checkNotNullParameter(toLevel, "toLevel");
        this.fromLevel = fromLevel;
        this.toLevel = toLevel;
        if (fromLevel == EnglishLevel.BEGINNER && toLevel == EnglishLevel.INTERMEDIATE) {
            listOf = CollectionsKt.listOf((Object[]) new EnglishLevelDetailsItem[]{new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_beginner_to_intermediate_ai_chats), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_beginner_to_intermediate_pronunciation), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_beginner_to_intermediate_words), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.EPISODES, R.string.english_level_description_beginner_to_intermediate_episodes)});
        } else if ((fromLevel == EnglishLevel.BEGINNER || fromLevel == EnglishLevel.INTERMEDIATE) && toLevel == EnglishLevel.ADVANCED) {
            listOf = CollectionsKt.listOf((Object[]) new EnglishLevelDetailsItem[]{new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_to_advanced_ai_chats), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.CHATS, R.string.english_level_description_to_advanced_guided_speaking), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_to_advanced_pronunciation), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_to_advanced_words)});
        } else if (fromLevel == EnglishLevel.ADVANCED && toLevel == EnglishLevel.INTERMEDIATE) {
            listOf = CollectionsKt.listOf((Object[]) new EnglishLevelDetailsItem[]{new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_advanced_to_intermediate_ai_chats), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.CHATS, R.string.english_level_description_advanced_to_intermediate_guided_speaking), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_advanced_to_intermediate_pronunciation), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_advanced_to_intermediate_words)});
        } else if ((fromLevel == EnglishLevel.INTERMEDIATE || fromLevel == EnglishLevel.ADVANCED) && toLevel == EnglishLevel.BEGINNER) {
            listOf = CollectionsKt.listOf((Object[]) new EnglishLevelDetailsItem[]{new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_to_beginner_ai_chats), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_to_beginner_pronunciation), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_to_beginner_words), new EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.EPISODES, R.string.english_level_description_to_beginner_episodes)});
        } else {
            listOf = CollectionsKt.emptyList();
        }
        this.items = listOf;
    }

    public final String getTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(this.fromLevel.getTitleResource());
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return string + (ResourcesExtKt.isRtl(resources) ? " ← " : " → ") + context.getResources().getString(this.toLevel.getTitleResource());
    }

    public final List<EnglishLevelDetailsItem> getItems() {
        return this.items;
    }
}

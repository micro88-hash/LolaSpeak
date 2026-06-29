package com.lolaspeak.lolaspeak.modules.custompractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItem;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentItemProgress;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchHistoryItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u0000 42\u00020\u0001:\u00014Bg\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J}\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000eHÂ\u0001J\u0013\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 ¨\u00065"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "", "position", "", "page", "id", "ids", "", "image", "", "title", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "started", "", "total", "completed", "available", "<init>", "(IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;ZIIZ)V", "getPosition", "()I", "getPage", "getId", "getIds", "()Ljava/util/List;", "getImage", "()Ljava/lang/String;", "getTitle", "getType", "()Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "getStarted", "()Z", "getTotal", "getCompleted", "getAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SearchHistoryItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean available;
    private final int completed;
    private final int id;
    private final List<Integer> ids;
    private final String image;
    private final int page;
    private final int position;
    private final boolean started;
    private final String title;
    private final int total;
    private final AiContentType type;

    public /* synthetic */ SearchHistoryItem(int i, int i2, int i3, List list, String str, String str2, AiContentType aiContentType, boolean z, int i4, int i5, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, list, str, str2, aiContentType, z, i4, i5, z2);
    }

    private final SearchHistoryItem copy(int position, int page, int id, List<Integer> ids, String image, String title, AiContentType type, boolean started, int total, int completed, boolean available) {
        return new SearchHistoryItem(position, page, id, ids, image, title, type, started, total, completed, available);
    }

    static /* synthetic */ SearchHistoryItem copy$default(SearchHistoryItem searchHistoryItem, int i, int i2, int i3, List list, String str, String str2, AiContentType aiContentType, boolean z, int i4, int i5, boolean z2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = searchHistoryItem.position;
        }
        if ((i6 & 2) != 0) {
            i2 = searchHistoryItem.page;
        }
        if ((i6 & 4) != 0) {
            i3 = searchHistoryItem.id;
        }
        if ((i6 & 8) != 0) {
            list = searchHistoryItem.ids;
        }
        if ((i6 & 16) != 0) {
            str = searchHistoryItem.image;
        }
        if ((i6 & 32) != 0) {
            str2 = searchHistoryItem.title;
        }
        if ((i6 & 64) != 0) {
            aiContentType = searchHistoryItem.type;
        }
        if ((i6 & 128) != 0) {
            z = searchHistoryItem.started;
        }
        if ((i6 & 256) != 0) {
            i4 = searchHistoryItem.total;
        }
        if ((i6 & 512) != 0) {
            i5 = searchHistoryItem.completed;
        }
        if ((i6 & 1024) != 0) {
            z2 = searchHistoryItem.available;
        }
        int i7 = i5;
        boolean z3 = z2;
        boolean z4 = z;
        int i8 = i4;
        String str3 = str2;
        AiContentType aiContentType2 = aiContentType;
        String str4 = str;
        int i9 = i3;
        return searchHistoryItem.copy(i, i2, i9, list, str4, str3, aiContentType2, z4, i8, i7, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component10, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final List<Integer> component4() {
        return this.ids;
    }

    /* renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component7, reason: from getter */
    public final AiContentType getType() {
        return this.type;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component9, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchHistoryItem)) {
            return false;
        }
        SearchHistoryItem searchHistoryItem = (SearchHistoryItem) other;
        return this.position == searchHistoryItem.position && this.page == searchHistoryItem.page && this.id == searchHistoryItem.id && Intrinsics.areEqual(this.ids, searchHistoryItem.ids) && Intrinsics.areEqual(this.image, searchHistoryItem.image) && Intrinsics.areEqual(this.title, searchHistoryItem.title) && this.type == searchHistoryItem.type && this.started == searchHistoryItem.started && this.total == searchHistoryItem.total && this.completed == searchHistoryItem.completed && this.available == searchHistoryItem.available;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.position) * 31) + Integer.hashCode(this.page)) * 31) + Integer.hashCode(this.id)) * 31) + this.ids.hashCode()) * 31) + this.image.hashCode()) * 31) + this.title.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.started)) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.completed)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "SearchHistoryItem(position=" + this.position + ", page=" + this.page + ", id=" + this.id + ", ids=" + this.ids + ", image=" + this.image + ", title=" + this.title + ", type=" + this.type + ", started=" + this.started + ", total=" + this.total + ", completed=" + this.completed + ", available=" + this.available + ")";
    }

    private SearchHistoryItem(int i, int i2, int i3, List<Integer> list, String str, String str2, AiContentType aiContentType, boolean z, int i4, int i5, boolean z2) {
        this.position = i;
        this.page = i2;
        this.id = i3;
        this.ids = list;
        this.image = str;
        this.title = str2;
        this.type = aiContentType;
        this.started = z;
        this.total = i4;
        this.completed = i5;
        this.available = z2;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getId() {
        return this.id;
    }

    public final List<Integer> getIds() {
        return this.ids;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public final AiContentType getType() {
        return this.type;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    /* compiled from: SearchHistoryItem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem$Companion;", "", "<init>", "()V", "create", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "position", "", "page", "data", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* compiled from: SearchHistoryItem.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SearchHistoryItem create(int position, int page, GeneratedAiContentResponse data) {
            GeneratedAiContentItemProgress progress;
            GeneratedAiContentItemProgress progress2;
            GeneratedAiContentItem aiGrammarExerciseItem;
            GeneratedAiContentItemProgress progress3;
            GeneratedAiContentItemProgress progress4;
            GeneratedAiContentItemProgress progress5;
            GeneratedAiContentItemProgress progress6;
            GeneratedAiContentItem aiWordsItem;
            GeneratedAiContentItemProgress progress7;
            GeneratedAiContentItemProgress progress8;
            Intrinsics.checkNotNullParameter(data, "data");
            boolean available = data.getAvailable();
            AiContentType parse = AiContentType.INSTANCE.parse(data.getContentType());
            GeneratedAiContent content = data.getContent();
            SearchHistoryItem searchHistoryItem = null;
            if (content == null) {
                return null;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[parse.ordinal()]) {
                case 1:
                    if (content.getAiChatItem() != null) {
                        GeneratedAiChatItem aiChatItem = content.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem);
                        int id = aiChatItem.getId();
                        List emptyList = CollectionsKt.emptyList();
                        GeneratedAiChatItem aiChatItem2 = content.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem2);
                        String image = aiChatItem2.getImage();
                        if (image == null) {
                            image = "";
                        }
                        String title = content.getTitle();
                        GeneratedAiChatItem aiChatItem3 = content.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem3);
                        boolean z = aiChatItem3.getProgress() != null;
                        GeneratedAiChatItem aiChatItem4 = content.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem4);
                        int goalsCount = aiChatItem4.getGoalsCount();
                        GeneratedAiChatItem aiChatItem5 = content.getAiChatItem();
                        Intrinsics.checkNotNull(aiChatItem5);
                        FreeSpeakingItemProgress progress9 = aiChatItem5.getProgress();
                        searchHistoryItem = new SearchHistoryItem(position, page, id, emptyList, image, title, parse, z, goalsCount, progress9 != null ? progress9.getGoalsPassed() : 0, available, null);
                    }
                    return searchHistoryItem;
                case 2:
                    if (content.getAiPronunciationItem() != null) {
                        GeneratedAiContentItem aiPronunciationItem = content.getAiPronunciationItem();
                        Intrinsics.checkNotNull(aiPronunciationItem);
                        int id2 = aiPronunciationItem.getId();
                        GeneratedAiContentItem aiPronunciationItem2 = content.getAiPronunciationItem();
                        Intrinsics.checkNotNull(aiPronunciationItem2);
                        List<Integer> ids = aiPronunciationItem2.getIds();
                        if (ids == null) {
                            ids = CollectionsKt.emptyList();
                        }
                        List<Integer> list = ids;
                        String title2 = content.getTitle();
                        GeneratedAiContentItem aiPronunciationItem3 = content.getAiPronunciationItem();
                        boolean started = aiPronunciationItem3 != null ? aiPronunciationItem3.getStarted() : false;
                        GeneratedAiContentItem aiPronunciationItem4 = content.getAiPronunciationItem();
                        int total = (aiPronunciationItem4 == null || (progress2 = aiPronunciationItem4.getProgress()) == null) ? 0 : progress2.getTotal();
                        GeneratedAiContentItem aiPronunciationItem5 = content.getAiPronunciationItem();
                        if (aiPronunciationItem5 != null && (progress = aiPronunciationItem5.getProgress()) != null) {
                            r3 = progress.getCompleted();
                        }
                        searchHistoryItem = new SearchHistoryItem(position, page, id2, list, "", title2, parse, started, total, r3, available, null);
                    }
                    return searchHistoryItem;
                case 3:
                    if (content.getAiGrammarExerciseItem() != null) {
                        GeneratedAiContentItem aiGrammarExerciseItem2 = content.getAiGrammarExerciseItem();
                        Intrinsics.checkNotNull(aiGrammarExerciseItem2);
                        int id3 = aiGrammarExerciseItem2.getId();
                        GeneratedAiContentItem aiGrammarExerciseItem3 = content.getAiGrammarExerciseItem();
                        Intrinsics.checkNotNull(aiGrammarExerciseItem3);
                        List<Integer> ids2 = aiGrammarExerciseItem3.getIds();
                        if (ids2 == null) {
                            ids2 = CollectionsKt.emptyList();
                        }
                        String title3 = content.getTitle();
                        GeneratedAiContentItem aiGrammarExerciseItem4 = content.getAiGrammarExerciseItem();
                        boolean started2 = aiGrammarExerciseItem4 != null ? aiGrammarExerciseItem4.getStarted() : false;
                        GeneratedAiContentItem aiGrammarExerciseItem5 = content.getAiGrammarExerciseItem();
                        int total2 = (aiGrammarExerciseItem5 == null || (progress4 = aiGrammarExerciseItem5.getProgress()) == null) ? 0 : progress4.getTotal();
                        GeneratedAiContentItem aiGrammarExerciseItem6 = content.getAiGrammarExerciseItem();
                        if (aiGrammarExerciseItem6 != null && aiGrammarExerciseItem6.getStarted() && (aiGrammarExerciseItem = content.getAiGrammarExerciseItem()) != null && (progress3 = aiGrammarExerciseItem.getProgress()) != null) {
                            r3 = progress3.getCompleted();
                        }
                        searchHistoryItem = new SearchHistoryItem(position, page, id3, ids2, "", title3, parse, started2, total2, r3, available, null);
                    }
                    return searchHistoryItem;
                case 4:
                    if (content.getAiGrammarSpeakingItem() != null) {
                        GeneratedAiContentItem aiGrammarSpeakingItem = content.getAiGrammarSpeakingItem();
                        Intrinsics.checkNotNull(aiGrammarSpeakingItem);
                        int id4 = aiGrammarSpeakingItem.getId();
                        GeneratedAiContentItem aiGrammarSpeakingItem2 = content.getAiGrammarSpeakingItem();
                        Intrinsics.checkNotNull(aiGrammarSpeakingItem2);
                        List<Integer> ids3 = aiGrammarSpeakingItem2.getIds();
                        if (ids3 == null) {
                            ids3 = CollectionsKt.emptyList();
                        }
                        List<Integer> list2 = ids3;
                        String title4 = content.getTitle();
                        GeneratedAiContentItem aiGrammarSpeakingItem3 = content.getAiGrammarSpeakingItem();
                        boolean started3 = aiGrammarSpeakingItem3 != null ? aiGrammarSpeakingItem3.getStarted() : false;
                        GeneratedAiContentItem aiGrammarSpeakingItem4 = content.getAiGrammarSpeakingItem();
                        int total3 = (aiGrammarSpeakingItem4 == null || (progress6 = aiGrammarSpeakingItem4.getProgress()) == null) ? 0 : progress6.getTotal();
                        GeneratedAiContentItem aiGrammarSpeakingItem5 = content.getAiGrammarSpeakingItem();
                        if (aiGrammarSpeakingItem5 != null && (progress5 = aiGrammarSpeakingItem5.getProgress()) != null) {
                            r3 = progress5.getCompleted();
                        }
                        searchHistoryItem = new SearchHistoryItem(position, page, id4, list2, "", title4, parse, started3, total3, r3, available, null);
                    }
                    return searchHistoryItem;
                case 5:
                    if (content.getAiWordsItem() != null) {
                        GeneratedAiContentItem aiWordsItem2 = content.getAiWordsItem();
                        Intrinsics.checkNotNull(aiWordsItem2);
                        int id5 = aiWordsItem2.getId();
                        GeneratedAiContentItem aiWordsItem3 = content.getAiWordsItem();
                        Intrinsics.checkNotNull(aiWordsItem3);
                        List<Integer> ids4 = aiWordsItem3.getIds();
                        if (ids4 == null) {
                            ids4 = CollectionsKt.emptyList();
                        }
                        String title5 = content.getTitle();
                        GeneratedAiContentItem aiWordsItem4 = content.getAiWordsItem();
                        boolean started4 = aiWordsItem4 != null ? aiWordsItem4.getStarted() : false;
                        GeneratedAiContentItem aiWordsItem5 = content.getAiWordsItem();
                        int total4 = (aiWordsItem5 == null || (progress8 = aiWordsItem5.getProgress()) == null) ? 0 : progress8.getTotal();
                        GeneratedAiContentItem aiWordsItem6 = content.getAiWordsItem();
                        if (aiWordsItem6 != null && aiWordsItem6.getStarted() && (aiWordsItem = content.getAiWordsItem()) != null && (progress7 = aiWordsItem.getProgress()) != null) {
                            r3 = progress7.getCompleted();
                        }
                        searchHistoryItem = new SearchHistoryItem(position, page, id5, ids4, "", title5, parse, started4, total4, r3, available, null);
                    }
                    return searchHistoryItem;
                case 6:
                    return null;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AiContentType.values().length];
        try {
            iArr[AiContentType.AI_CHAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiContentType.PHRASES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiContentType.GRAMMAR_EXERCISE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiContentType.GRAMMAR_SPEAKING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AiContentType.WORDS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AiContentType.UNKNOWN.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AiContentType.values().length];
        try {
            iArr[AiContentType.AI_CHAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiContentType.PHRASES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiContentType.GRAMMAR_EXERCISE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiContentType.GRAMMAR_SPEAKING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AiContentType.WORDS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AiContentType.UNKNOWN.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}

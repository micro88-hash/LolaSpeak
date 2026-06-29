package com.lolaspeak.lolaspeak.modules.wordscollectionlist.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionListItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem;", "", "id", "", "title", "", "emoji", "type", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem$Type;", "position", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem$Type;I)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;I)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getEmoji", "getType", "()Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem$Type;", "getPosition", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Type", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsCollectionListItem {
    private final String emoji;
    private final int id;
    private final int position;
    private final String title;
    private final Type type;

    public static /* synthetic */ WordsCollectionListItem copy$default(WordsCollectionListItem wordsCollectionListItem, int i, String str, String str2, Type type, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wordsCollectionListItem.id;
        }
        if ((i3 & 2) != 0) {
            str = wordsCollectionListItem.title;
        }
        if ((i3 & 4) != 0) {
            str2 = wordsCollectionListItem.emoji;
        }
        if ((i3 & 8) != 0) {
            type = wordsCollectionListItem.type;
        }
        if ((i3 & 16) != 0) {
            i2 = wordsCollectionListItem.position;
        }
        int i4 = i2;
        String str3 = str2;
        return wordsCollectionListItem.copy(i, str, str3, type, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* renamed from: component4, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public final WordsCollectionListItem copy(int id, String title, String emoji, Type type, int position) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(type, "type");
        return new WordsCollectionListItem(id, title, emoji, type, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsCollectionListItem)) {
            return false;
        }
        WordsCollectionListItem wordsCollectionListItem = (WordsCollectionListItem) other;
        return this.id == wordsCollectionListItem.id && Intrinsics.areEqual(this.title, wordsCollectionListItem.title) && Intrinsics.areEqual(this.emoji, wordsCollectionListItem.emoji) && this.type == wordsCollectionListItem.type && this.position == wordsCollectionListItem.position;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.emoji.hashCode()) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        return "WordsCollectionListItem(id=" + this.id + ", title=" + this.title + ", emoji=" + this.emoji + ", type=" + this.type + ", position=" + this.position + ")";
    }

    public WordsCollectionListItem(int i, String title, String emoji, Type type, int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i;
        this.title = title;
        this.emoji = emoji;
        this.type = type;
        this.position = i2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final Type getType() {
        return this.type;
    }

    public final int getPosition() {
        return this.position;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WordsCollectionListItem(com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r2 = r8.getId()
            java.lang.String r3 = r8.getTitle()
            java.lang.String r8 = r8.getEmoji()
            if (r8 != 0) goto L15
            java.lang.String r8 = ""
        L15:
            r4 = r8
            com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem$Type r5 = com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem.Type.USER_PACK
            r1 = r7
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem.<init>(com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack, int):void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: WordsCollectionListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "NEW_ITEM", "FAVORITES", "USER_PACK", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type NEW_ITEM = new Type("NEW_ITEM", 0);
        public static final Type FAVORITES = new Type("FAVORITES", 1);
        public static final Type USER_PACK = new Type("USER_PACK", 2);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{NEW_ITEM, FAVORITES, USER_PACK};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i) {
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

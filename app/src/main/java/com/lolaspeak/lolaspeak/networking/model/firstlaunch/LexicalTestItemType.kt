package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LexicalTestItemType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItemType;", "", "<init>", "(Ljava/lang/String;I)V", "LEX_WORD_BY_IMAGE", "LEX_COMBINE_WORDS_BY_IMAGES", "LEX_WORD_BY_IMAGE_TEXT", "LEX_COMBINE_IMAGES_BY_WORD", "LEX_POS_NEG", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LexicalTestItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LexicalTestItemType[] $VALUES;

    @SerializedName("lex_word_by_image")
    public static final LexicalTestItemType LEX_WORD_BY_IMAGE = new LexicalTestItemType("LEX_WORD_BY_IMAGE", 0);

    @SerializedName("lex_combine_words_by_images")
    public static final LexicalTestItemType LEX_COMBINE_WORDS_BY_IMAGES = new LexicalTestItemType("LEX_COMBINE_WORDS_BY_IMAGES", 1);

    @SerializedName("lex_word_by_image_text")
    public static final LexicalTestItemType LEX_WORD_BY_IMAGE_TEXT = new LexicalTestItemType("LEX_WORD_BY_IMAGE_TEXT", 2);

    @SerializedName("lex_combine_images_by_word")
    public static final LexicalTestItemType LEX_COMBINE_IMAGES_BY_WORD = new LexicalTestItemType("LEX_COMBINE_IMAGES_BY_WORD", 3);

    @SerializedName("lex_pos_neg")
    public static final LexicalTestItemType LEX_POS_NEG = new LexicalTestItemType("LEX_POS_NEG", 4);

    private static final /* synthetic */ LexicalTestItemType[] $values() {
        return new LexicalTestItemType[]{LEX_WORD_BY_IMAGE, LEX_COMBINE_WORDS_BY_IMAGES, LEX_WORD_BY_IMAGE_TEXT, LEX_COMBINE_IMAGES_BY_WORD, LEX_POS_NEG};
    }

    public static EnumEntries<LexicalTestItemType> getEntries() {
        return $ENTRIES;
    }

    public static LexicalTestItemType valueOf(String str) {
        return (LexicalTestItemType) Enum.valueOf(LexicalTestItemType.class, str);
    }

    public static LexicalTestItemType[] values() {
        return (LexicalTestItemType[]) $VALUES.clone();
    }

    private LexicalTestItemType(String str, int i) {
    }

    static {
        LexicalTestItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

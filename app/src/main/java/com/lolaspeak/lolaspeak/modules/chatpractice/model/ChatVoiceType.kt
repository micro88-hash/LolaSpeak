package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatVoiceType.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatVoiceType;", "", "<init>", "(Ljava/lang/String;I)V", "MALE", "FEMALE", "getVoiceNames", "", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatVoiceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatVoiceType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String DEFAULT_VOICE_NAME = "en-US-language";
    public static final ChatVoiceType MALE = new ChatVoiceType("MALE", 0);
    public static final ChatVoiceType FEMALE = new ChatVoiceType("FEMALE", 1);

    /* compiled from: ChatVoiceType.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatVoiceType.values().length];
            try {
                iArr[ChatVoiceType.MALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatVoiceType.FEMALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ ChatVoiceType[] $values() {
        return new ChatVoiceType[]{MALE, FEMALE};
    }

    public static EnumEntries<ChatVoiceType> getEntries() {
        return $ENTRIES;
    }

    public static ChatVoiceType valueOf(String str) {
        return (ChatVoiceType) Enum.valueOf(ChatVoiceType.class, str);
    }

    public static ChatVoiceType[] values() {
        return (ChatVoiceType[]) $VALUES.clone();
    }

    private ChatVoiceType(String str, int i) {
    }

    static {
        ChatVoiceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    public final List<String> getVoiceNames() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf((Object[]) new String[]{"en-us-x-iol-local", "en-us-x-iom-local", "en-us-x-tpd-local"});
        }
        if (i == 2) {
            return CollectionsKt.listOf((Object[]) new String[]{"en-us-x-iog-local", "en-us-x-iob-local", "en-us-x-tpc-local"});
        }
        throw new NoWhenBranchMatchedException();
    }

    /* compiled from: ChatVoiceType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatVoiceType$Companion;", "", "<init>", "()V", "DEFAULT_VOICE_NAME", "", "parse", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatVoiceType;", "value", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
        
            if (r1.equals("LOLA_SILKY") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r1.equals("LOLA_BUBBLY") != false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
        
            if (r1.equals("ELLEN") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
        
            if (r1.equals("MAE") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
        
            if (r1.equals("SASHA_SILKY") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        
            if (r1.equals("SASHA_BUBBLY") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
        
            if (r1.equals("FEMALE") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0057, code lost:
        
            return com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType.FEMALE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        
            if (r1.equals("CORTNEY") == false) goto L31;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType parse(java.lang.String r1) {
            /*
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                int r0 = r1.hashCode()
                switch(r0) {
                    case -1430130559: goto L4c;
                    case -1416254301: goto L43;
                    case 76081: goto L3a;
                    case 66062318: goto L31;
                    case 300480647: goto L28;
                    case 856329181: goto L1f;
                    case 1673215764: goto L16;
                    case 2070122316: goto Ld;
                    default: goto Lc;
                }
            Lc:
                goto L58
            Ld:
                java.lang.String r0 = "FEMALE"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L16:
                java.lang.String r0 = "CORTNEY"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L1f:
                java.lang.String r0 = "LOLA_SILKY"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L28:
                java.lang.String r0 = "LOLA_BUBBLY"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L58
                goto L55
            L31:
                java.lang.String r0 = "ELLEN"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L3a:
                java.lang.String r0 = "MAE"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L43:
                java.lang.String r0 = "SASHA_SILKY"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L4c:
                java.lang.String r0 = "SASHA_BUBBLY"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L55
                goto L58
            L55:
                com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType r0 = com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType.FEMALE
                return r0
            L58:
                com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType r0 = com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType.MALE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType.Companion.parse(java.lang.String):com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType");
        }
    }
}

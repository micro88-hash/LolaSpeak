package com.lolaspeak.lolaspeak.modules.readingchats.model;

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreviewProgress;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPreviewItem.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "", "id", "", "title", "", "cover", "preview", "previewFirstFrame", "progress", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreviewProgress;", "available", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreview;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreview;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCover", "getPreview", "setPreview", "(Ljava/lang/String;)V", "getPreviewFirstFrame", "getAvailable", "()Z", "getIsStarted", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "getIsCompleted", "getQuality", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPreviewItem {
    private final boolean available;
    private final String cover;
    private final int id;
    private String preview;
    private final String previewFirstFrame;
    private final List<ReadingChatPreviewProgress> progress;
    private final String title;

    public ChatPreviewItem(int i, String title, String cover, String preview, String previewFirstFrame, List<ReadingChatPreviewProgress> progress, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(previewFirstFrame, "previewFirstFrame");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.id = i;
        this.title = title;
        this.cover = cover;
        this.preview = preview;
        this.previewFirstFrame = previewFirstFrame;
        this.progress = progress;
        this.available = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final void setPreview(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preview = str;
    }

    public final String getPreviewFirstFrame() {
        return this.previewFirstFrame;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChatPreviewItem(com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview r10) {
        /*
            r9 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r2 = r10.getId()
            java.lang.String r3 = r10.getTitle()
            java.lang.String r0 = r10.getCover()
            java.lang.String r1 = ""
            if (r0 != 0) goto L17
            r4 = r1
            goto L18
        L17:
            r4 = r0
        L18:
            java.lang.String r0 = r10.getPreview()
            if (r0 != 0) goto L20
            r5 = r1
            goto L21
        L20:
            r5 = r0
        L21:
            java.lang.String r0 = r10.getPreviewFirstFrame()
            if (r0 != 0) goto L29
            r6 = r1
            goto L2a
        L29:
            r6 = r0
        L2a:
            java.util.List r7 = r10.getProgress()
            boolean r8 = r10.getAvailable()
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview):void");
    }

    public final boolean getIsStarted(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Object obj = null;
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
            Iterator<T> it = this.progress.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ReadingChatPreviewProgress) next).isGuidedSpeaking()) {
                    obj = next;
                    break;
                }
            }
            return obj != null;
        }
        Iterator<T> it2 = this.progress.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            ReadingChatPreviewProgress readingChatPreviewProgress = (ReadingChatPreviewProgress) next2;
            if (Intrinsics.areEqual(readingChatPreviewProgress.getEnglishLevel(), difficulty.toString()) && !readingChatPreviewProgress.isGuidedSpeaking()) {
                obj = next2;
                break;
            }
        }
        return obj != null;
    }

    public final boolean getIsCompleted(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Object obj = null;
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
            Iterator<T> it = this.progress.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ReadingChatPreviewProgress) next).isGuidedSpeaking()) {
                    obj = next;
                    break;
                }
            }
            ReadingChatPreviewProgress readingChatPreviewProgress = (ReadingChatPreviewProgress) obj;
            if (readingChatPreviewProgress != null) {
                return readingChatPreviewProgress.getCompleted();
            }
            return false;
        }
        Iterator<T> it2 = this.progress.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            ReadingChatPreviewProgress readingChatPreviewProgress2 = (ReadingChatPreviewProgress) next2;
            if (Intrinsics.areEqual(readingChatPreviewProgress2.getEnglishLevel(), difficulty.toString()) && !readingChatPreviewProgress2.isGuidedSpeaking()) {
                obj = next2;
                break;
            }
        }
        ReadingChatPreviewProgress readingChatPreviewProgress3 = (ReadingChatPreviewProgress) obj;
        if (readingChatPreviewProgress3 != null) {
            return readingChatPreviewProgress3.getCompleted();
        }
        return false;
    }

    public final float getQuality(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Object obj = null;
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
            Iterator<T> it = this.progress.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ReadingChatPreviewProgress) next).isGuidedSpeaking()) {
                    obj = next;
                    break;
                }
            }
            ReadingChatPreviewProgress readingChatPreviewProgress = (ReadingChatPreviewProgress) obj;
            if (readingChatPreviewProgress != null) {
                return readingChatPreviewProgress.getQuality();
            }
            return 0.0f;
        }
        Iterator<T> it2 = this.progress.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            ReadingChatPreviewProgress readingChatPreviewProgress2 = (ReadingChatPreviewProgress) next2;
            if (Intrinsics.areEqual(readingChatPreviewProgress2.getEnglishLevel(), difficulty.toString()) && !readingChatPreviewProgress2.isGuidedSpeaking()) {
                obj = next2;
                break;
            }
        }
        ReadingChatPreviewProgress readingChatPreviewProgress3 = (ReadingChatPreviewProgress) obj;
        if (readingChatPreviewProgress3 != null) {
            return readingChatPreviewProgress3.getQuality();
        }
        return 0.0f;
    }
}

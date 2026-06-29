package com.lolaspeak.lolaspeak.modules.readingchats.model

import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreviewProgress
import java.util.Iterator
import java.util.List
class ChatPreviewItem {
    private var xi: ,
    private val cover: String
    private val id: Int
    private var preview: String
    private val previewFirstFrame: String
    private val progress: List<ReadingChatPreviewProgress>
    private val title: String
    fun ChatPreviewItem(i: Int, title: String, cover: String, preview: String, previewFirstFrame: String, progress: List<ReadingChatPreviewProgress>, z: Boolean): public {
        id = i
        title = title
        cover = cover
        preview = preview
        previewFirstFrame = previewFirstFrame
        progress = progress
        available = z
    }
    fun getId(): Int {
        return id
    }
    fun getTitle(): String {
        return title
    }
    fun getCover(): String {
        return cover
    }
    fun getPreview(): String {
        return preview
    }
    fun setPreview(str: String): Unit {
        preview = str
    }
    fun getPreviewFirstFrame(): String {
        return previewFirstFrame
    }
    fun getAvailable(): Boolean {
        return available
    }
    fun ChatPreviewItem(r10: ReadingChatPreview): public {
        /*
        r9 = this
        val r0: String = "model"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
        val r2: Int = r10.getId()
        val r3: String = r10.getTitle()
        val r0: String = r10.getCover()
        val r1: String = ""
        if (r0 != 0) goto L17
        r4 = r1
        goto L18
        L17:
        r4 = r0
        L18:
        val r0: String = r10.getPreview()
        if (r0 != 0) goto L20
        r5 = r1
        goto L21
        L20:
        r5 = r0
        L21:
        val r0: String = r10.getPreviewFirstFrame()
        if (r0 != 0) goto L29
        r6 = r1
        goto L2a
        L29:
        r6 = r0
        L2a:
        val r7: List = r10.getProgress()
        val r8: Boolean = r10.getAvailable()
        r1 = r9
        r1.<init>(r2, r3, r4, r5, r6, r7, r8)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatPreview):void")
    }
    fun getIsStarted(difficulty: ChatDifficulty): Boolean {
        val obj: Any = null
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
        val it: Iterator<T> = progress.iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        if (((ReadingChatPreviewProgress) next).isGuidedSpeaking()) {
        obj = next
        break
        return obj != null
        val it2: Iterator<T> = progress.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next2: Any = it2.next()
        val readingChatPreviewProgress: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) next2
        if (Intrinsics.areEqual(readingChatPreviewProgress.getEnglishLevel(), difficulty.toString()) && !readingChatPreviewProgress.isGuidedSpeaking()) {
        obj = next2
        break
        return obj != null
    }
    fun getIsCompleted(difficulty: ChatDifficulty): Boolean {
        val obj: Any = null
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
        val it: Iterator<T> = progress.iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        if (((ReadingChatPreviewProgress) next).isGuidedSpeaking()) {
        obj = next
        break
        val readingChatPreviewProgress: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) obj
        if (readingChatPreviewProgress != null) {
        return readingChatPreviewProgress.getCompleted()
        return false
        val it2: Iterator<T> = progress.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next2: Any = it2.next()
        val readingChatPreviewProgress2: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) next2
        if (Intrinsics.areEqual(readingChatPreviewProgress2.getEnglishLevel(), difficulty.toString()) && !readingChatPreviewProgress2.isGuidedSpeaking()) {
        obj = next2
        break
        val readingChatPreviewProgress3: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) obj
        if (readingChatPreviewProgress3 != null) {
        return readingChatPreviewProgress3.getCompleted()
        return false
    }
    fun getQuality(difficulty: ChatDifficulty): Float {
        val obj: Any = null
        if (difficulty == ChatDifficulty.GUIDED_SPEAKING) {
        val it: Iterator<T> = progress.iterator()
        while (true) {
        if (!it.hasNext()) {
        break
        val next: Any = it.next()
        if (((ReadingChatPreviewProgress) next).isGuidedSpeaking()) {
        obj = next
        break
        val readingChatPreviewProgress: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) obj
        if (readingChatPreviewProgress != null) {
        return readingChatPreviewProgress.getQuality()
        return 0.0f
        val it2: Iterator<T> = progress.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next2: Any = it2.next()
        val readingChatPreviewProgress2: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) next2
        if (Intrinsics.areEqual(readingChatPreviewProgress2.getEnglishLevel(), difficulty.toString()) && !readingChatPreviewProgress2.isGuidedSpeaking()) {
        obj = next2
        break
        val readingChatPreviewProgress3: ReadingChatPreviewProgress = (ReadingChatPreviewProgress) obj
        if (readingChatPreviewProgress3 != null) {
        return readingChatPreviewProgress3.getQuality()
        return 0.0f
    }
}

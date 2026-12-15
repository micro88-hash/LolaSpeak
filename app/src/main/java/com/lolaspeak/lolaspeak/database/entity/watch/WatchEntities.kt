package com.lolaspeak.lolaspeak.database.entity.watch

import androidx.room.Entity
import androidx.room.PrimaryKey

/*
 * Watch tab content, saved from the API by BackendService.saveWatchVideo().
 * Only information is stored: video / image fields keep the server URLs, no files are downloaded.
 * User progress (status, viewed, completed counts) is not stored here.
 */

/** GET /api/v2/watch_packs -> watch_packs[] */
@Entity(tableName = "watch_pack_info")
data class WatchPackInfo(
    @PrimaryKey
    val id: Int,
    val title: String,
    val coverShape: String,
    val isWholeCollection: Boolean,
    val totalCount: Int,
    val meta: String?,
    val position: Int,
)

/** Which videos a pack contains, in order (GET /api/v1/watch_packs/{packId} -> items[]). */
@Entity(tableName = "watch_pack_video_map", primaryKeys = ["packId", "videoId"])
data class WatchPackVideoMap(
    val packId: Int,
    val videoId: Int,
    val position: Int,
)

/** One watch video: preview data from the pack + header data from GET /api/v1/watch_videos/{videoId}. */
@Entity(tableName = "watch_video_info")
data class WatchVideoInfo(
    @PrimaryKey
    val id: Int,
    val name: String,
    val coverImage: String?,
    val duration: Float,
    val available: Boolean,
    val episodeName: String?,
    val nextVideoId: Int?,
    val nextVideoName: String?,
    val nextVideoPackTitle: String?,
    val nextVideoCoverImage: String?,
)

/** GET /api/v2/watch_packs -> recommend_videos[] */
@Entity(tableName = "watch_recommended_video_info")
data class WatchRecommendedVideoInfo(
    @PrimaryKey
    val videoId: Int,
    val position: Int,
    val name: String,
    val coverVideo: String?,
    val coverImage: String?,
    val packId: Int?,
    val packTitle: String?,
    val available: Boolean,
)

/** GET /api/v1/watch_videos/{videoId} -> tips[] (the playable clips of a video). */
@Entity(tableName = "watch_tip_info")
data class WatchTipInfo(
    @PrimaryKey
    val id: Int,
    val videoId: Int,
    val position: Int,
    val name: String,
    val duration: Float,
    val video: String?,
)

/** tips[].timeline[]: subtitles / speaking segments of a clip. */
@Entity(tableName = "watch_segment_info")
data class WatchSegmentInfo(
    @PrimaryKey
    val id: Int,
    val tipId: Int,
    val startTime: Int,
    val endTime: Int,
    val recognition: Boolean,
    val position: Int,
    val subtitlesSource: String,
    val subtitlesAudio: String?,
    val wizardId: String?,
    val subtitlesTarget: String,
    /** JSON array of strings, null when the server sent null */
    val hiddenWords: String?,
    /** JSON array of strings, null when the server sent null */
    val listenAndSpeak: String?,
    val pronunciationId: Int?,
    val pronunciationText: String?,
    val pronunciationTranscription: String?,
    /** JSON array of {start, end, word} */
    val alignedText: String?,
)

/** GET /api/v1/youtube_videos -> data[] */
@Entity(tableName = "watch_youtube_video_info")
data class WatchYoutubeVideoInfo(
    @PrimaryKey
    val videoId: String,
    val position: Int,
    val image: String?,
)

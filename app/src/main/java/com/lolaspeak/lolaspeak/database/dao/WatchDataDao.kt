package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lolaspeak.lolaspeak.database.entity.watch.WatchPackInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchPackVideoMap
import com.lolaspeak.lolaspeak.database.entity.watch.WatchRecommendedVideoInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchSegmentInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchTipInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchVideoInfo
import com.lolaspeak.lolaspeak.database.entity.watch.WatchYoutubeVideoInfo

@Dao
interface WatchDataDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePacks(items: List<WatchPackInfo>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePackVideoMaps(items: List<WatchPackVideoMap>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveVideo(item: WatchVideoInfo)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveRecommendedVideos(items: List<WatchRecommendedVideoInfo>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTips(items: List<WatchTipInfo>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSegments(items: List<WatchSegmentInfo>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveYoutubeVideos(items: List<WatchYoutubeVideoInfo>)

    // Clean re-import: saveWatchVideo() replaces the whole Watch content.
    @Query("DELETE FROM watch_pack_info") suspend fun clearPacks()
    @Query("DELETE FROM watch_pack_video_map") suspend fun clearPackVideoMaps()
    @Query("DELETE FROM watch_video_info") suspend fun clearVideos()
    @Query("DELETE FROM watch_recommended_video_info") suspend fun clearRecommendedVideos()
    @Query("DELETE FROM watch_tip_info") suspend fun clearTips()
    @Query("DELETE FROM watch_segment_info") suspend fun clearSegments()
    @Query("DELETE FROM watch_youtube_video_info") suspend fun clearYoutubeVideos()

    @Query(
        """
        SELECT (SELECT COUNT(*) FROM watch_pack_info) || ' packs, '
            || (SELECT COUNT(*) FROM watch_video_info) || ' videos, '
            || (SELECT COUNT(*) FROM watch_tip_info) || ' clips, '
            || (SELECT COUNT(*) FROM watch_segment_info) || ' segments, '
            || (SELECT COUNT(*) FROM watch_recommended_video_info) || ' recommended, '
            || (SELECT COUNT(*) FROM watch_youtube_video_info) || ' youtube'
        """
    )
    suspend fun summary(): String
}

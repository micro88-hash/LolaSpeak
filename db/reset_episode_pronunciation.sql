-- Resets only Episode (courses / episodes / tips) and Pronunciation progress.
-- Words, Journey, Grammar and Speak progress are kept.
--
-- Usage:  sqlite3 backend.db < db/reset_episode_pronunciation.sql

PRAGMA foreign_keys = OFF;
BEGIN;

-- Episode progress
DELETE FROM episode_info_progress_info;
DELETE FROM segment_progress_info;
DELETE FROM episode_progress;
UPDATE tip_data_info_info SET completed = 0;
UPDATE episode_data_info_info SET courseEpisodesOscarFinishedCount = 0, lastOscarQuality = NULL;
UPDATE courses SET lastActivityDate = '';

-- Pronunciation progress
DELETE FROM pronunciation_progress;

DELETE FROM sqlite_sequence WHERE name IN (
    'episode_info_progress_info', 'segment_progress_info', 'episode_progress', 'pronunciation_progress'
);

COMMIT;
VACUUM;

-- Removes all user progress from backend.db so the app starts from scratch.
-- Content tables (episodes, grammar, words, journey structure, ...) are kept.
--
-- Usage:  sqlite3 db/backend.db < db/reset_progress.sql
-- For the app asset use tools/database/build_backend_db.py <name> (runs this script and the later migrations)
-- or push db/backend.db to the device (see db/README.txt).

PRAGMA foreign_keys = OFF;
BEGIN;

-- progress / history tables: delete everything
DELETE FROM chat_phrase_progress;
DELETE FROM episode_progress;
DELETE FROM episode_info_progress_info;
DELETE FROM segment_progress_info;
DELETE FROM free_speaking_chat_message;
DELETE FROM free_speaking_item_chat_map;
DELETE FROM free_speaking_item_progress;
DELETE FROM grammar_history;
DELETE FROM grammar_phrase_progress;
DELETE FROM grammar_theory_progress;
DELETE FROM grammar_topic_progress;
DELETE FROM pronunciation_progress;
DELETE FROM reading_chat_preview_progress;
DELETE FROM word_progress_info;
DELETE FROM words_favorite_info;
DELETE FROM words_selected_word_info;
DELETE FROM words_offline_response_info;          -- settings + journey words state
DELETE FROM words_user_pack_info_info;            -- user-created collections
DELETE FROM words_build_in_pack_progress_info;
DELETE FROM words_favorites_pack_progress_info;
DELETE FROM words_progress_pack_item_info;
DELETE FROM words_in_progress_pack_response_info_info;
DELETE FROM words_completed_pack_response_info_info;
DELETE FROM words_practice_data_response_info_info;
DELETE FROM words_data_response_info;
DELETE FROM words_achievement_info;

-- progress columns stored inside content tables: reset to initial values
UPDATE words_built_in_pack_item_info SET trainTotal = 0, mistakeTotal = 0, completed = 0;
UPDATE words_pack_progress_info SET completed = 0, inProgress = 0;
UPDATE words_offset_info SET learned = 0, isCurrent = 0, isCompleted = 0;

UPDATE journey_unit_item_info SET state = 'FUTURE', started = CASE WHEN started IS NULL THEN NULL ELSE 0 END;
UPDATE journey_unit_info_info SET completed = 0;
UPDATE journey_sections_item_info_progress SET completed = 0, isCompleted = 0;
UPDATE journey_response_info SET streaksCount = 0, unitsPassedCount = 0, streakActivated = 0,
                                 congratulationNeeded = 0, hasRecentActivity = 0;

-- grammar: first practice of every program is CURRENT, the rest AVAILABLE
UPDATE grammar_program_practice SET state = 'AVAILABLE';
UPDATE grammar_program_practice SET state = 'CURRENT'
 WHERE id IN (SELECT MIN(id) FROM grammar_program_practice GROUP BY programId);

UPDATE episode_data_info_info SET courseEpisodesOscarFinishedCount = 0, lastOscarQuality = NULL;
UPDATE tip_data_info_info SET completed = 0;
UPDATE courses SET lastActivityDate = '';

-- local achievements (table exists from DB version 7 on; same SQL as BackendDatabase.ACHIEVEMENTS_SCHEMA_SQL)
DROP TABLE IF EXISTS achievement_progress_info;
CREATE TABLE IF NOT EXISTS `achievement_progress_info` (`type` TEXT NOT NULL, `progress` INTEGER NOT NULL, `notifiedLevel` INTEGER NOT NULL, PRIMARY KEY(`type`));

-- activity time per day (DB version 11; same SQL as BackendDatabase.ACTIVITY_TIME_SCHEMA_SQL)
CREATE TABLE IF NOT EXISTS `activity_time_info` (`date` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`date`));
DELETE FROM activity_time_info;

-- user / app state (DB version 9; same SQL as BackendDatabase.APP_STATE_SCHEMA_SQL):
-- back to the captured server answers (AppStateRepository.DEFAULT_*), no languages / caches
CREATE TABLE IF NOT EXISTS `app_state_info` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, PRIMARY KEY(`key`));
DELETE FROM app_state_info;
INSERT INTO app_state_info (`key`, `value`) VALUES
    ('health_check', '{"ok":true,"is_language_set":true,"languages":[],"onboarding_finished":true,"promo":[],"subscription_is_active":true,"subscription_source":null}'),
    ('personal_offers', '{"expiration_at":null,"is_subscribed":true,"state":null,"subscription_source":"STRIPE"}'),
    ('promo_list', '{"promo":[]}');

-- restart AUTOINCREMENT counters of the emptied tables
DELETE FROM sqlite_sequence WHERE name IN (
    'chat_phrase_progress', 'episode_progress', 'episode_info_progress_info', 'segment_progress_info',
    'free_speaking_chat_message', 'grammar_history', 'grammar_phrase_progress', 'pronunciation_progress',
    'words_data_response_info', 'words_achievement_info', 'words_in_progress_pack_response_info_info',
    'words_practice_data_response_info_info', 'words_completed_pack_response_info_info'
);

COMMIT;
VACUUM;

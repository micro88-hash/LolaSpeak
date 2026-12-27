-- v20: pronunciation_phrase_info without coverVideo (the per-phrase mouth videos are CDN files that are not shipped; every phrase plays the same bundled clip). One statement per line.
CREATE TABLE IF NOT EXISTS `pronunciation_phrase_info_new` (`id` INTEGER NOT NULL, `packId` INTEGER, `position` INTEGER, `text` TEXT NOT NULL, `coverImage` TEXT, `transcription` TEXT NOT NULL, `audio` TEXT, `translation` TEXT NOT NULL, PRIMARY KEY(`id`))
INSERT INTO `pronunciation_phrase_info_new` (`id`, `packId`, `position`, `text`, `coverImage`, `transcription`, `audio`, `translation`) SELECT `id`, `packId`, `position`, `text`, `coverImage`, `transcription`, `audio`, `translation` FROM `pronunciation_phrase_info`
DROP TABLE `pronunciation_phrase_info`
ALTER TABLE `pronunciation_phrase_info_new` RENAME TO `pronunciation_phrase_info`
CREATE INDEX IF NOT EXISTS `index_pronunciation_phrase_info_packId_position` ON `pronunciation_phrase_info` (`packId`, `position`)

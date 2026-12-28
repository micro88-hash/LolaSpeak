"""
Builds a fresh, fully migrated copy of the app database (no user progress) for new installs.

    python tools/database/build_backend_db.py backend_2026_12_23

Steps:
  1. copy db/backend.db (the content DB, version 14)
  2. run db/reset_progress.sql (removes all user progress, default app state)
  3. apply the later Room migrations exactly as BackendDatabase does:
       14 -> 15  obb/content/database/asset_json_v15.sql (English test content, language list)
       15 -> 16  table language_test_result (BackendDatabase.LANGUAGE_TEST_RESULT_SCHEMA_SQL)
       16 -> 17  obb/content/database/word_cefr_v17.sql (cefrLevel of words, tools/words/build_word_cefr.py),
                 native language Korean (BackendDatabase.NATIVE_LANGUAGE_SQL)
       17 -> 18  table user_preferences (BackendDatabase.USER_PREFERENCES_SCHEMA_SQL) and
                 obb/content/database/first_launch_v18.sql (questionnaire content, tools/first_launch/build_first_launch.py)
       18 -> 19  table level_check_result (BackendDatabase.LEVEL_CHECK_RESULT_SCHEMA_SQL) and
                 obb/content/database/level_check_v19.sql (level check questions, tools/level_check/build_level_check.py)
       19 -> 20  pronunciation_phrase_info is rebuilt without its coverVideo column
                 (obb/content/database/pronunciation_v20.sql)
       20 -> 21  episodes play as audio only: episode_data_info_info.video / nativeVideo point at
                 obb/content/episode/ (BackendDatabase.EPISODE_AUDIO_SQL, tools/media/build_episode_audio.py)
  4. content patch (not a Room migration): tools/words/word_descriptions.sql, the short first-meaning description of
     every word that had none or a wrong one (tools/words/build_word_descriptions.py)
  5. local images: tools/database/local_media.sql points the image columns at the files of the OBB (media/),
     built by tools/media/build_local_media.py (statements for a column that no longer exists are skipped)
  5b. real pronunciation audio: tools/database/pronunciation_audio.sql points pronunciation_phrase_info.audio at the
     Opus files of the OBB (media/pronunciation_phrase_info/audio/), built by tools/media/build_pronunciation_audio.py
     (run it after build_local_media.py, which rebuilds the media folder)
  6. Reading Chat dialogues: tools/database/reading_chat_phrases.json.gz (tools/database/export_reading_chats.py) is
     imported into chat_phrase_info / chat_phrase_content, the content DB has none; after step 5 the actor pictures of the
     partner lines (CDN files) are replaced by the avatar of the chat partner
  7. stamp it as the current Room version: PRAGMA user_version and room_master_table identity hash
     (read from the generated BackendDatabase_Impl.kt, so build the app once first)
  8. VACUUM, then write db/<name>.db and obb/content/database/<name>.db

Afterwards point BackendDatabase.ASSET_DATABASE to "database/<name>.db".
When a new migration is added, add its step to MIGRATIONS below.
"""
import gzip
import json
import os
import re
import shutil
import sqlite3
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
SOURCE_DB = os.path.join(ROOT, "db", "backend.db")
RESET_SQL = os.path.join(ROOT, "db", "reset_progress.sql")
ASSETS = os.path.join(ROOT, "obb", "content", "database")
DATABASE_KT = os.path.join(ROOT, "app", "src", "main", "java", "com", "lolaspeak", "lolaspeak", "database", "BackendDatabase.kt")
ROOM_IMPL = os.path.join(ROOT, "app", "build", "generated", "ksp", "debug", "kotlin", "com", "lolaspeak", "lolaspeak",
                         "database", "BackendDatabase_Impl.kt")

WORD_DESCRIPTIONS_SQL = os.path.join(ROOT, "tools", "words", "word_descriptions.sql")
LOCAL_MEDIA_SQL = os.path.join(ROOT, "tools", "database", "local_media.sql")
PRONUNCIATION_AUDIO_SQL = os.path.join(ROOT, "tools", "database", "pronunciation_audio.sql")
READING_CHATS = os.path.join(ROOT, "tools", "database", "reading_chat_phrases.json.gz")

SOURCE_VERSION = 14


def sql_asset_lines(name):
    """Statements of an SQL asset, one per line (as BackendDatabase.execSqlAsset reads them)."""
    with open(os.path.join(ASSETS, name), encoding="utf-8") as fh:
        return [line.rstrip("\r\n") for line in fh if line.strip() and not line.startswith("--")]


def kotlin_string_const(name):
    """Value of a `const val NAME = "..." + "..."` string in BackendDatabase.kt."""
    text = open(DATABASE_KT, encoding="utf-8").read()
    literal = r"\"(?:[^\"\\]|\\.)*\""
    match = re.search(r"const val %s =\s*((?:%s\s*\+?\s*)+)" % (name, literal), text)
    if not match:
        raise SystemExit(f"{name} not found in BackendDatabase.kt")
    parts = re.findall(r"\"((?:[^\"\\]|\\.)*)\"", match.group(1))
    return "".join(re.sub(r"\\(.)", r"\1", part) for part in parts)


MIGRATIONS = [
    (15, lambda: sql_asset_lines("asset_json_v15.sql")),
    (16, lambda: [kotlin_string_const("LANGUAGE_TEST_RESULT_SCHEMA_SQL")]),
    (17, lambda: sql_asset_lines("word_cefr_v17.sql") + [kotlin_string_const("NATIVE_LANGUAGE_SQL")]),
    (18, lambda: [kotlin_string_const("USER_PREFERENCES_SCHEMA_SQL")] + sql_asset_lines("first_launch_v18.sql")),
    (19, lambda: [kotlin_string_const("LEVEL_CHECK_RESULT_SCHEMA_SQL")] + sql_asset_lines("level_check_v19.sql")),
    (20, lambda: sql_asset_lines("pronunciation_v20.sql")),
    (21, lambda: [kotlin_string_const("EPISODE_AUDIO_SQL")]),
]


def room_identity():
    """(version, identity hash) of the compiled Room schema."""
    if not os.path.exists(ROOM_IMPL):
        raise SystemExit("build the app first (BackendDatabase_Impl.kt is missing)")
    impl = open(ROOM_IMPL, encoding="utf-8").read()
    identity = re.search(r"INSERT OR REPLACE INTO room_master_table \(id,identity_hash\) VALUES\(42, '([0-9a-f]{32})'\)", impl)
    version = re.search(r"@Database\([\s\S]*?version = (\d+)", open(DATABASE_KT, encoding="utf-8").read())
    return int(version.group(1)), identity.group(1)


def column_exists(con, update_statement):
    """False for an `UPDATE `table` SET `column`=...` of a column that the table no longer has."""
    match = re.match(r"UPDATE `(\w+)` SET `(\w+)`=", update_statement)
    if not match:
        return True
    return any(row[1] == match.group(2) for row in con.execute(f"PRAGMA table_info(`{match.group(1)}`)"))


def import_reading_chats(con):
    """The dialogues of the Reading Chats (they are not in db/backend.db), without any progress."""
    with gzip.open(READING_CHATS, "rt", encoding="utf-8") as fh:
        data = json.load(fh)
    for table, part in data.items():
        columns = part["columns"]
        marks = ",".join("?" * len(columns))
        con.executemany(f"INSERT OR REPLACE INTO {table} ({','.join(columns)}) VALUES ({marks})", part["rows"])
        print(f"reading chats: {len(part['rows'])} rows -> {table}")


def local_partner_covers(con):
    """Offline the actor video / picture of a partner line (CDN) cannot be shown: its picture is the partner's avatar."""
    cursor = con.execute("""
        UPDATE chat_phrase_content SET coverSource = (
            SELECT p.cover FROM chat_phrase_info i
              JOIN reading_chat r ON r.id = i.chatId
              JOIN reading_chat_partner_info p ON p.id = r.partnerId
             WHERE i.id = chat_phrase_content.phraseId AND i.chatDifficulty = chat_phrase_content.chatDifficulty)
        WHERE coverSource LIKE 'http%'
          AND EXISTS (SELECT 1 FROM chat_phrase_info i WHERE i.id = chat_phrase_content.phraseId
                        AND i.chatDifficulty = chat_phrase_content.chatDifficulty AND i.isUserPhrase = 0)
    """)
    print(f"reading chats: {cursor.rowcount} partner pictures -> avatar of the partner")


def main():
    if len(sys.argv) != 2:
        raise SystemExit(__doc__)
    name = sys.argv[1].removesuffix(".db")
    version, identity = room_identity()
    if MIGRATIONS[-1][0] != version:
        raise SystemExit(f"Room is at version {version}, but MIGRATIONS ends at {MIGRATIONS[-1][0]}: add the missing step")

    target = os.path.join(ROOT, "db", name + ".db")
    shutil.copyfile(SOURCE_DB, target)
    con = sqlite3.connect(target)
    current = con.execute("PRAGMA user_version").fetchone()[0]
    if not SOURCE_VERSION <= current <= version:
        raise SystemExit(f"db/backend.db is version {current}, expected {SOURCE_VERSION}..{version}")

    con.executescript(open(RESET_SQL, encoding="utf-8").read())
    # every step runs, also when the source DB already has it: the reset above clears app_state_info, which
    # the 15 step fills again, and all steps can run twice (IF NOT EXISTS / INSERT OR IGNORE / empty-only UPDATE)
    for to_version, statements in MIGRATIONS:
        with con:
            lines = statements()
            for statement in lines:
                con.execute(statement)
        print(f"migration -> {to_version}: {len(lines)} statements")

    with con:
        descriptions = [line.rstrip("\r\n") for line in open(WORD_DESCRIPTIONS_SQL, encoding="utf-8")
                        if line.strip() and not line.startswith("--")]
        for statement in descriptions:
            con.execute(statement)
    print(f"word descriptions: {len(descriptions)} statements")

    with con:
        import_reading_chats(con)

    with con:
        images = [line.rstrip("\r\n") for line in open(LOCAL_MEDIA_SQL, encoding="utf-8")
                  if line.strip() and not line.startswith("--")]
        skipped = 0
        for statement in images:
            if not column_exists(con, statement):
                skipped += 1
                continue
            con.execute(statement)
    print(f"local image paths: {len(images) - skipped} statements ({skipped} skipped: their column was removed)")
    with con:
        audio = [line.rstrip("\r\n") for line in open(PRONUNCIATION_AUDIO_SQL, encoding="utf-8")
                 if line.strip() and not line.startswith("--")]
        for statement in audio:
            con.execute(statement)
    print(f"pronunciation audio: {len(audio)} phrases point at a bundled recording")
    with con:
        local_partner_covers(con)

    with con:
        con.execute(f"PRAGMA user_version = {version}")
        con.execute("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        con.execute("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, ?)", (identity,))
    con.execute("VACUUM")
    problems = con.execute("PRAGMA integrity_check").fetchone()[0]
    con.close()
    if problems != "ok":
        raise SystemExit(f"integrity check failed: {problems}")

    asset = os.path.join(ASSETS, name + ".db")
    shutil.copyfile(target, asset)
    print(f"version {version}, identity {identity}, {os.path.getsize(target):,} bytes")
    print(f"-> {target}\n-> {asset}")


if __name__ == "__main__":
    main()

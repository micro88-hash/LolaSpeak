"""
Exports the Reading Chat dialogues (chat_phrase_info + chat_phrase_content) of a content DB into
tools/database/reading_chat_phrases.json.gz, the source build_backend_db.py imports into the app DB.

The dialogues were captured from the server with BackendService.saveChat() (100 chats x 4 difficulties). The later
content DBs lost them (the chat screens opened empty offline), so they come from the DB of commit 4f85eb2f:

    git show 4f85eb2f:db/backend_v2_full.db > /tmp/backend_v2_full.db
    python tools/database/export_reading_chats.py /tmp/backend_v2_full.db

Only content is exported: progress ids are dropped (progressId = NULL, a fresh install has no progress).
"""
import gzip
import json
import os
import sqlite3
import sys

OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "reading_chat_phrases.json.gz")
TABLES = {
    "chat_phrase_info": "ORDER BY chatId, chatDifficulty, chatPhrasePos",
    "chat_phrase_content": "ORDER BY chatDifficulty, phraseId",
}


def main():
    if len(sys.argv) != 2:
        raise SystemExit(__doc__)
    con = sqlite3.connect(sys.argv[1])
    data = {}
    for table, order in TABLES.items():
        columns = [row[1] for row in con.execute(f"PRAGMA table_info({table})")]
        rows = [list(row) for row in con.execute(f"SELECT {','.join(columns)} FROM {table} {order}")]
        if table == "chat_phrase_info":
            index = columns.index("progressId")
            for row in rows:
                row[index] = None
        data[table] = {"columns": columns, "rows": rows}
        print(f"{table}: {len(rows)} rows")
    with gzip.open(OUT, "wt", encoding="utf-8", compresslevel=9) as fh:
        json.dump(data, fh, ensure_ascii=False, separators=(",", ":"))
    print(f"-> {OUT} ({os.path.getsize(OUT):,} bytes)")


if __name__ == "__main__":
    main()

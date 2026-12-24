"""
Offline content of the level check ("Welcome! Let's confirm your level", LevelCheckActivity): the questions are
the DB table asset_json row  level_check/questions.json , added by migration 18 -> 19 from
app/src/main/assets/database/level_check_v19.sql (this script's output). The user's answers and the result are
kept in the table level_check_result (LevelCheckRepository).

Source: tools/level_check/level_check_content.json (questions of the current app, read from a screen recording).

usage:  python tools/level_check/build_level_check.py
"""
import json
import os

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
SOURCE = os.path.join(ROOT, "tools", "level_check", "level_check_content.json")
OUT = os.path.join(ROOT, "app", "src", "main", "assets", "database", "level_check_v19.sql")


def sql_str(text):
    """Exact text as a hex literal (as tools/build_asset_json_sql.py)."""
    return "CAST(X'%s' AS TEXT)" % text.encode("utf-8").hex().upper()


def check(content):
    for question in content["questions"]:
        assert question["type"] in content["types"], question
        assert len(question["options"]) == 4 and 0 <= question["answer"] < 4, question
        assert question["cefr"] in ("A1", "A2", "B1", "B2", "C1"), question
        if question["type"] == "COMPLETE":
            assert "___" in question["prompt"], question
    ids = [q["id"] for q in content["questions"]]
    assert ids == sorted(set(ids)), "question ids must be unique and ascending"


def main():
    content = json.load(open(SOURCE, encoding="utf-8"))
    check(content)
    document = {"types": content["types"], "questions": content["questions"]}
    data = json.dumps(document, ensure_ascii=False, separators=(",", ":"))
    lines = [
        "-- level check content (asset_json level_check/questions.json), built by tools/level_check/build_level_check.py",
        "-- one statement per line (BackendDatabase.execSqlAsset)",
        "INSERT OR REPLACE INTO `asset_json` (`name`, `data`) VALUES ('level_check/questions.json', %s)" % sql_str(data),
    ]
    with open(OUT, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("\n".join(lines) + "\n")
    print(f"{len(content['questions'])} questions -> {OUT}")


if __name__ == "__main__":
    main()

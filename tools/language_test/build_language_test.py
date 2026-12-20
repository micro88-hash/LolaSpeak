"""
Offline content of the English test ("Test Your English": vocabulary, grammar and lexical tests).

The test screens (LanguageTestActivity) read the server answers of
    GET /api/v1/vocab_test    GET /api/v1/grammar-test    GET /api/v1/lex-test
In offline mode these answers come from the DB table asset_json, rows
    language_test/vocab_test.json   language_test/grammar_test.json   language_test/lex_test.json
added by migration 14 -> 15 from app/src/main/assets/database/asset_json_v15.sql (this script's output).

The same SQL also seeds the app language list (GET /api/v1/languages, app_state_info "supported_languages",
INSERT OR IGNORE so a list cached from the server is kept) for the language screen that follows the test; its
flag icons are bundled in app/src/main/assets/languages/.

Source: the test content of ai.lolaspeak.com (same backend; data.json -> test_words, grammar_test, lex_test),
kept in tools/language_test/test_content_web.json. Question images are bundled in app/src/main/assets/language_test/
and referenced as file:///android_asset/... so nothing is downloaded at runtime.

usage:
    python tools/language_test/build_language_test.py                        # build the SQL from test_content_web.json
    python tools/language_test/build_language_test.py --data-json <file>     # also refresh the source + images
"""
import json
import os
import re
import sys
import urllib.parse
import urllib.request

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
SOURCE = os.path.join(ROOT, "tools", "language_test", "test_content_web.json")
IMAGES = os.path.join(ROOT, "app", "src", "main", "assets", "language_test")
OUT = os.path.join(ROOT, "app", "src", "main", "assets", "database", "asset_json_v15.sql")
ASSET_URI = "file:///android_asset/language_test/"
FLAGS = os.path.join(ROOT, "app", "src", "main", "assets", "languages")
FLAG_URI = "file:///android_asset/languages/"


def sql_str(text):
    """Exact text as a hex literal (as tools/build_asset_json_sql.py)."""
    return "CAST(X'%s' AS TEXT)" % text.encode("utf-8").hex().upper()


def local_name(url):
    """https://cdn-eu.lolaenglish.com/lextTest%2FMeat_.webp?alt=... -> lex_meat_.webp"""
    path = urllib.parse.unquote(urllib.parse.urlparse(url).path)
    folder, file = path.rsplit("/", 2)[-2:]
    prefix = "lex" if folder.lower().startswith("lext") else "grammar"
    return prefix + "_" + re.sub(r"[^a-z0-9_.]", "_", file.lower())


def refresh_source(data_json):
    """Keeps the three test sections of the website's data.json and downloads every image they use."""
    data = json.load(open(data_json, encoding="utf-8"))
    content = {key: data[key] for key in ("test_words", "grammar_test", "lex_test", "languages")}
    with open(SOURCE, "w", encoding="utf-8", newline="\n") as fh:
        json.dump(content, fh, ensure_ascii=False, indent=1)
    os.makedirs(IMAGES, exist_ok=True)
    for url in sorted(set(image_urls(content))):
        target = os.path.join(IMAGES, local_name(url))
        if os.path.exists(target):
            continue
        request = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
        with urllib.request.urlopen(request, timeout=60) as response, open(target, "wb") as fh:
            fh.write(response.read())
        print("image", local_name(url))
    os.makedirs(FLAGS, exist_ok=True)
    for language in content["languages"]:
        target = os.path.join(FLAGS, language["iso"] + ".png")
        if os.path.exists(target):
            continue
        request = urllib.request.Request(language["icon"], headers={"User-Agent": "Mozilla/5.0"})
        with urllib.request.urlopen(request, timeout=60) as response, open(target, "wb") as fh:
            fh.write(response.read())
        print("flag", language["iso"])


def image_urls(content):
    for question in content["grammar_test"]["questions"]:
        for option in question["options"]:
            if option.get("emoji"):
                yield option["emoji"]
    for question in content["lex_test"]["questions"]:
        if question.get("image"):
            yield question["image"]
        yield from question.get("images") or []
        for option in question.get("options") or []:
            if option.get("image"):
                yield option["image"]


def local(url):
    if not url:
        return url
    name = local_name(url)
    if not os.path.exists(os.path.join(IMAGES, name)):
        raise SystemExit(f"missing image {name} ({url}): run with --data-json to download it")
    return ASSET_URI + name


def build_documents(content):
    words = content["test_words"]
    vocab = {level: [{"id": w["id"], "title": w["title"]} for w in words[level]]
             for level in ("beginner", "intermediate", "advanced")}

    grammar = []
    for q in content["grammar_test"]["questions"]:
        # the app shows one question text: English; image questions also carry their translations
        # (picked by the app language, like the website does)
        grammar.append({
            "id": q["id"],
            "type": q["type"],
            "question": (q.get("translations") or {}).get("en") or q["question"]["en"],
            "options": [{"id": o["id"], "text": o["text"], "emoji": local(o.get("emoji"))} for o in q["options"]],
            "correct_answer": q["correct_answer"],
            "translations": q.get("translations") or {},
        })

    lexical = []
    for q in content["lex_test"]["questions"]:
        item = dict(q)
        item["image"] = local(q.get("image"))
        item["images"] = [local(u) for u in q["images"]] if q.get("images") else None
        item["options"] = [dict(o, image=local(o.get("image"))) for o in q["options"]] if q.get("options") else None
        lexical.append(item)

    return {
        "language_test/vocab_test.json": vocab,
        "language_test/grammar_test.json": {"grammar_test": grammar},
        "language_test/lex_test.json": {"data": lexical},
    }


def main():
    args = sys.argv[1:]
    if args[:1] == ["--data-json"]:
        refresh_source(args[1])
    content = json.load(open(SOURCE, encoding="utf-8"))
    documents = build_documents(content)
    lines = ["DELETE FROM `asset_json` WHERE `name` LIKE 'language_test/%'"]
    for name, document in documents.items():
        text = json.dumps(document, ensure_ascii=False, separators=(",", ":"))
        lines.append("INSERT INTO `asset_json` (`name`, `data`) VALUES ('%s', %s)" % (name, sql_str(text)))
    languages = {"data": [
        {"id": l["id"], "iso": l["iso"], "name": l["name"], "icon": FLAG_URI + l["iso"] + ".png"}
        for l in content["languages"]
    ]}
    for language in content["languages"]:
        if not os.path.exists(os.path.join(FLAGS, language["iso"] + ".png")):
            raise SystemExit(f"missing flag {language['iso']}: run with --data-json to download it")
    lines.append("INSERT OR IGNORE INTO `app_state_info` (`key`, `value`) VALUES ('supported_languages', %s)"
                 % sql_str(json.dumps(languages, ensure_ascii=False, separators=(",", ":"))))
    with open(OUT, "w", encoding="utf-8", newline="\n") as fh:
        for line in lines:
            fh.write(line + "\n")
    print(f"{len(documents)} documents -> {OUT} ({os.path.getsize(OUT)} bytes)")
    for name, document in documents.items():
        print(" ", name, json.dumps(document)[:160])


if __name__ == "__main__":
    main()

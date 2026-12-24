"""
Builds the offline tutor content for LolaSpeak's AI Speaking (offline mode).

Source of the engine content and models: the LolaSpeak Tutor project
(AI_chatting/lola_chatting, app/src/main/assets/{content,models}).
Source of the role plays: LolaSpeak's AI Speaking items in the local DB
(free_speaking_item_info + private_free_speaking_item_ai_content + categories / sections).

Output: app/src/main/assets/tutor/models (ONNX models, read as files by ONNX Runtime) and
        app/src/main/assets/database/tutor_content_v13.sql (all content as rows of the tutor_* DB tables,
        run by migration 12 -> 13). The merged content files are written to tools/tutor/build/content:
  - the tutor content as it is, plus
  - questions/lola_<topic>.json : one scenario per AI Speaking item ("lola.<itemId>"), in the tutor topic
    that fits the item. Entry question = the item's opening line (aiMessage); the item's task (aiTask) stays
    LolaSpeak's on-screen task, the tutor continues with its own follow-ups. Scenario weight 0: the role plays start only when the learner opens
    them in LolaSpeak, never as a random scenario inside another conversation.
  - templates_lolaspeak.json : role-play flavoured CONTINUE lines per topic (used when a role play's own
    questions are done and the tutor goes on with the topic).
  - lolaspeak_items.json : item id -> scenario, topic, LolaSpeak category / section (for the app and checks).

Usage: python tools/tutor/build_tutor_content.py [tutor_project_dir] [lolaspeak_db]
"""
import json
import os
import re
import shutil
import sqlite3
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
TUTOR = sys.argv[1] if len(sys.argv) > 1 else os.path.join(ROOT, "..", "AI_chatting", "lola_chatting")
DB = sys.argv[2] if len(sys.argv) > 2 else os.path.join(ROOT, "db", "backend_12_16.db")
SRC_CONTENT = os.path.join(TUTOR, "app", "src", "main", "assets", "content")
SRC_MODELS = os.path.join(TUTOR, "app", "src", "main", "assets", "models")
OUT = os.path.join(ROOT, "app", "src", "main", "assets", "tutor")
OUT_MODELS = os.path.join(OUT, "models")
# The content is not shipped as files any more (v13): it goes into the DB through this SQL file.
BUILD = os.path.join(ROOT, "tools", "tutor", "build")
OUT_CONTENT = os.path.join(BUILD, "content")
OUT_SQL = os.path.join(ROOT, "app", "src", "main", "assets", "database", "tutor_content_v13.sql")
MODEL_FILES = ["minilm_l6_v2_qint8.onnx", "vocab.txt", "gec_t5_small_encoder_int8.onnx",
               "gec_t5_small_decoder_int8.onnx", "gec_spiece.tsv"]

# LolaSpeak AI Speaking category -> preferred tutor topic (used as a tie breaker / fallback)
CATEGORY_PRIOR = {
    "Basics": "daily_life", "IELTS / TOEFL": "education", "Booking": "travel", "Dining": "restaurants",
    "Restaurants": "restaurants", "Making Friends": "friends", "Asking For Help": "daily_life",
    "About You": "personal_development", "Restaurant": "restaurants", "Job Interview": "job_interviews",
    "Career": "work", "Shopping": "shopping", "Travel": "travel", "Health": "health", "Embassy": "travel",
    "Romance": "relationships", "Holidays": "friends", "Friendship": "friends", "Culture": "entertainment",
    "Daily Life": "daily_life",
}

# Extra keywords for LolaSpeak role plays (on top of the tutor topics' own keywords)
EXTRA_KEYWORDS = {
    "health": ["dentist", "drug store", "medication", "medicine", "pharmacy", "doctor", "sick", "massage", "fitness",
               "trainer", "pain", "headache", "skydiving", "workout"],
    "travel": ["visa", "embassy", "consulate", "passport", "flight", "hotel", "rv", "road trip", "trip", "naturalization",
               "green card", "directions", "driver", "taxi", "city", "las vegas", "beach", "new york", "rebook"],
    "restaurants": ["food", "menu", "order", "bill", "allergy", "vegetarian", "takeaway", "brunch", "chef", "drink",
                    "drinks", "bar", "coffee", "cafe", "dinner", "appetizer", "recipe", "dish", "special", "gourmet"],
    "shopping": ["gift", "size", "sizes", "mall", "colors", "store", "buy", "garage sale", "couch", "helpline", "shopping list"],
    "work": ["office", "colleague", "colleagues", "pitch", "business trip", "conference", "hackathon", "first day",
             "secret santa", "changing the job", "boss"],
    "business": ["marketing", "campaign", "startup", "customer", "client"],
    "education": ["homework", "class", "college", "school", "teacher", "learning", "english", "ielts", "toefl", "mythology"],
    "entertainment": ["movie", "film", "music", "concert", "dance", "dancing", "bachata", "festival", "casting", "book",
                      "books", "shows", "role", "roles"],
    "job_interviews": ["interview", "hr", "resume", "paperwork", "risky questions"],
    "relationships": ["date", "dating", "feelings", "partner", "romantic", "girl", "boy", "dating app", "icebreakers"],
    "friends": ["friend", "friends", "party", "surprise party", "gossip", "movie night", "neighbor", "birthday",
                "making friends", "compliment", "all-nighter"],
    "family": ["family", "kids", "nephew", "parents", "family gathering", "christmas"],
    "daily_life": ["plumber", "car service", "routine", "weekend", "weekends", "kitchen", "moving", "machine", "lost",
                   "repeat", "slowly", "hometown"],
    "hobbies": ["hobby", "hobbies", "postmarks", "collecting", "picnic", "costume", "costumes", "halloween", "decoration"],
    "money": ["price", "budget", "cost", "cancellation policy", "refund"],
    "weather": ["season", "weather", "sunny", "rain"],
    "personal_development": ["future plans", "goals", "languages spoken", "free time", "name, age"],
    "technology": ["app", "mobile app", "online", "ai", "robot"],
    "sports": ["sport", "sports", "football", "tennis", "match"],
}

# Role-play flavoured continuation lines (TemplateCategory.CONTINUE), per tutor topic
CONTINUE_LINES = {
    "restaurants": ["While we're here, let me ask you something else about food.", "Let's keep chatting while we wait for the food."],
    "travel": ["Before your trip, I have another question for you.", "Let's keep talking about travelling."],
    "shopping": ["While we're shopping, here's another question.", "Let's keep looking around. Tell me something else."],
    "work": ["Back to work talk for a moment.", "Before the next meeting, I have another question."],
    "business": ["Let's talk a bit more about business.", "Before we wrap up this meeting, one more thing."],
    "health": ["While we're talking about health, here's another question.", "Let's keep talking about staying healthy."],
    "friends": ["We're friends here, so let me ask you something else.", "Let's keep chatting like old friends."],
    "relationships": ["Let's keep talking about this, it's interesting.", "I'm curious about something else, too."],
    "daily_life": ["Let's keep talking about everyday life.", "Here's another everyday question for you."],
    "education": ["Let's keep practising. Here's another question.", "Good practice! Let's try another question."],
    "entertainment": ["Let's keep talking about fun things.", "Speaking of fun, here's another question."],
    "job_interviews": ["Let's continue the interview.", "Good. Let's move on to the next interview question."],
    "family": ["Let's keep talking about family.", "I'd love to hear a bit more about your family."],
    "hobbies": ["Let's keep talking about free time.", "Here's another question about hobbies."],
    "money": ["Let's keep talking about money for a moment.", "Here's another question about spending and saving."],
    "personal_development": ["Let's keep talking about you.", "I'd like to know a bit more about you."],
    "technology": ["Let's keep talking about technology.", "Here's another question about gadgets and apps."],
    "sports": ["Let's keep talking about sports.", "Here's another question about sports."],
    "weather": ["Let's keep talking about the weather.", "Here's another question about seasons and weather."],
}


def words(text):
    return re.findall(r"[a-z][a-z'\-]*", text.lower())


def score_topic(text, topics):
    low = " " + " ".join(words(text)) + " "
    scores = {}
    for tid, kws in topics.items():
        s = 0
        for kw in kws:
            if " " + kw.lower() + " " in low:
                s += 2 if " " in kw else 1
        scores[tid] = s
    return scores


STOP = set("a an the your you of to in on at for and or is are do does what how can could would will with about this that it my me i".split())


def repeats(question, opening):
    """True when most content words of the task question are already in the opening line."""
    q = [w for w in words(question) if w not in STOP and len(w) > 2]
    o = set(words(opening))
    stem = lambda w: w[:5]
    os_ = {stem(w) for w in o}
    return bool(q) and sum(1 for w in q if stem(w) in os_) / len(q) >= 0.5


def task_question(task):
    """'Share your usual cafe order.' -> 'Could you share your usual cafe order?'"""
    t = task.strip().rstrip(".!").strip()
    if not t:
        return None
    if t.endswith("?"):
        return t
    first, rest = t.split(" ", 1) if " " in t else (t, "")
    keep = first in ("I", "I'm") or first.isupper()
    first = first if keep else first[0].lower() + first[1:]
    return ("Could you " + first + (" " + rest if rest else "")).strip() + "?"


def sql_str(v):
    if v is None:
        return "NULL"
    if isinstance(v, (int, float)) and not isinstance(v, bool):
        return str(v)
    t = str(v).replace("'", "''").replace("\r", "")
    return "'" + t.replace("\n", "' || char(10) || '") + "'"


def compact(obj):
    return json.dumps(obj, ensure_ascii=False, separators=(",", ":"))


def write_sql(content_dir, out_path):
    """All tutor content as rows of the tutor_* tables (one SQL statement per line)."""
    def load(name):
        return json.load(open(os.path.join(content_dir, name), encoding="utf-8"))
    manifest = load("manifest.json")
    lines = ["DELETE FROM `%s`" % t for t in ("tutor_topic", "tutor_scenario", "tutor_question", "tutor_template",
             "tutor_intent", "tutor_entity_category", "tutor_entity", "tutor_vocabulary", "tutor_grammar_rule",
             "tutor_grammar_pattern", "tutor_lexicon", "tutor_info")]
    counts = {}

    def ins(table, cols, vals):
        lines.append("INSERT INTO `%s` (%s) VALUES (%s)" % (table, ", ".join("`%s`" % c for c in cols),
                                                         ", ".join(sql_str(v) for v in vals)))
        counts[table] = counts.get(table, 0) + 1

    for i, t in enumerate(load(manifest["topics"])["topics"]):
        ins("tutor_topic", ["id", "position", "data"], [t["id"], i, compact(t)])
    sp = qp = 0
    for f in manifest["questions"]:
        tc = load(f)
        for sc in tc.get("scenarios", []):
            ins("tutor_scenario", ["id", "topic", "position", "data"], [sc["id"], tc["topic"], sp, compact(sc)]); sp += 1
        for q in tc["questions"]:
            ins("tutor_question", ["id", "topic", "position", "data"], [q["id"], tc["topic"], qp, compact(q)]); qp += 1
    n = 0
    for f in manifest["templates"]:
        for t in load(f)["templates"]:
            ins("tutor_template", ["id", "category", "position", "data"], [t["id"], t["cat"], n, compact(t)]); n += 1
    n = 0
    for f in manifest["intents"]:
        for it in load(f)["intents"]:
            ins("tutor_intent", ["id", "kind", "position", "data"], [it["id"], it["kind"], n, compact(it)]); n += 1
    cp = ep = 0
    for f in manifest["entities"]:
        ec = load(f)
        for c in ec.get("categories", []):
            ins("tutor_entity_category", ["id", "position", "data"], [c["id"], cp, compact(c)]); cp += 1
        for e in ec["entities"]:
            ins("tutor_entity", ["id", "category", "position", "data"], [e["id"], e["c"], ep, compact(e)]); ep += 1
    n = 0
    for f in manifest["vocabulary"]:
        for w in load(f)["words"]:
            ins("tutor_vocabulary", ["position", "word", "topic", "level", "data"], [n, w["w"], w["topic"], w["lv"], compact(w)]); n += 1
    g = load(manifest["grammar"])
    for i, r in enumerate(g["rules"]):
        ins("tutor_grammar_rule", ["id", "position", "data"], [r["id"], i, compact(r)])
    for i, pt in enumerate(g["patterns"]):
        ins("tutor_grammar_pattern", ["id", "rule", "position", "data"], [pt["id"], pt["rule"], i, compact(pt)])
    for name, value in load(manifest["lexicon"]).items():
        ins("tutor_lexicon", ["name", "data"], [name, compact(value)])
    ins("tutor_info", ["key", "value"], ["version", manifest["version"]])
    ins("tutor_info", ["key", "value"], ["source", "LolaSpeak Tutor content + LolaSpeak AI Speaking role plays"])
    os.makedirs(os.path.dirname(out_path), exist_ok=True)
    with open(out_path, "w", encoding="utf-8", newline="\n") as fh:
        for line in lines:
            assert "\n" not in line
            fh.write(line + "\n")
    return counts


def main():
    if not os.path.isdir(SRC_CONTENT):
        sys.exit("tutor content not found: " + SRC_CONTENT)
    # 1. fresh copy of the tutor content + models
    # empty the output folder (not remove it: an open shell / IDE may hold it) and copy the tutor content
    os.makedirs(OUT_CONTENT, exist_ok=True)
    for name in os.listdir(OUT_CONTENT):
        path = os.path.join(OUT_CONTENT, name)
        shutil.rmtree(path) if os.path.isdir(path) else os.remove(path)
    shutil.copytree(SRC_CONTENT, OUT_CONTENT, dirs_exist_ok=True)
    os.makedirs(OUT_MODELS, exist_ok=True)
    for f in MODEL_FILES:
        shutil.copy2(os.path.join(SRC_MODELS, f), os.path.join(OUT_MODELS, f))

    topics = json.load(open(os.path.join(OUT_CONTENT, "topics.json"), encoding="utf-8"))["topics"]
    topic_kw = {t["id"]: list(t["keywords"]) for t in topics if t["id"] != "free"}
    for tid, extra in EXTRA_KEYWORDS.items():
        topic_kw.setdefault(tid, []).extend(extra)

    # 2. LolaSpeak AI Speaking items
    con = sqlite3.connect(DB)
    rows = con.execute("""
        SELECT i.id, i.description, a.aiMessage, a.aiTask, c.name, m.sectionId, m.topicId
        FROM free_speaking_item_info i
        LEFT JOIN private_free_speaking_item_ai_content a ON a.itemId = i.id AND a.msgPos = 0
        LEFT JOIN free_speaking_item_map m ON m.itemId = i.id
        LEFT JOIN free_speaking_category_info c ON c.id = m.topicId
        ORDER BY i.id""").fetchall()

    by_topic = {}
    items = {}
    skipped = []
    for item_id, desc, msg, task, category, section, cat_id in rows:
        if not msg:
            skipped.append(item_id)
            continue
        text = " ".join(x for x in (desc, msg, task) if x)
        scores = score_topic(text, topic_kw)
        prior = CATEGORY_PRIOR.get(category or "")
        if prior:
            scores[prior] = scores.get(prior, 0) + 1.5
        best = max(scores.items(), key=lambda kv: (kv[1], kv[0] == prior))
        topic = best[0] if best[1] > 0 else (prior or "daily_life")

        sid = "lola.%d" % item_id
        open_id = "lola.%d.open" % item_id
        task_id = "lola.%d.task" % item_id
        kw = sorted(set(w for w in words(desc or "") if len(w) > 3))[:6]
        open_q = {"id": open_id, "lv": "*", "type": "open", "t": [msg.strip()], "kw": kw}
        questions = [open_q]
        # The item's task (aiTask) is shown by LolaSpeak with the opening message. It is not asked again as a
        # tutor question: the learner has usually done it already in the first answer ("Could you choose one food
        # item?" right after ordering a burger). After the opening the tutor continues with its own follow-ups.
        tq = None
        if tq:
            open_q["n"] = {"any": [task_id]}
            questions.append({"id": task_id, "lv": "*", "type": "open", "t": [tq], "kw": kw})
        scenario = {"id": sid, "title": (desc or "Role play").strip(), "lv": "A1-C2", "entry": [open_id], "w": 0.0}
        bucket = by_topic.setdefault(topic, {"topic": topic, "scenarios": [], "questions": []})
        bucket["scenarios"].append(scenario)
        bucket["questions"].extend(questions)
        items[str(item_id)] = {"scenario": sid, "topic": topic, "title": desc, "task": task,
                               "category": category, "section": section if section != -1 else None}

    # LolaSpeak content fixes for role plays
    ent_path = os.path.join(OUT_CONTENT, "entities.json")
    entities = json.load(open(ent_path, encoding="utf-8"))
    for e in entities["entities"]:
        if e["id"] == "board_games":
            # "pay by card" / "credit card" must not become board games
            e["forms"] = [f for f in e["forms"] if f != "cards"]
    with open(ent_path, "w", encoding="utf-8", newline="\n") as fh:
        json.dump(entities, fh, ensure_ascii=False, separators=(",", ":"))

    manifest_path = os.path.join(OUT_CONTENT, "manifest.json")
    manifest = json.load(open(manifest_path, encoding="utf-8"))
    for topic, data in sorted(by_topic.items()):
        name = "questions/lola_%s.json" % topic
        with open(os.path.join(OUT_CONTENT, name), "w", encoding="utf-8", newline="\n") as fh:
            json.dump(data, fh, ensure_ascii=False, indent=1)
        manifest["questions"].append(name)

    templates = []
    for topic, lines in sorted(CONTINUE_LINES.items()):
        for n, line in enumerate(lines, 1):
            templates.append({"id": "lola_continue_%s_%d" % (topic, n), "cat": "CONTINUE", "t": line, "lv": "*",
                              "topics": [topic], "w": 2.0})
    with open(os.path.join(OUT_CONTENT, "templates_lolaspeak.json"), "w", encoding="utf-8", newline="\n") as fh:
        json.dump({"templates": templates}, fh, ensure_ascii=False, indent=1)
    manifest["templates"].append("templates_lolaspeak.json")
    with open(manifest_path, "w", encoding="utf-8", newline="\n") as fh:
        json.dump(manifest, fh, ensure_ascii=False, indent=2)
    with open(os.path.join(BUILD, "lolaspeak_items.json"), "w", encoding="utf-8", newline="\n") as fh:
        json.dump(items, fh, ensure_ascii=False, indent=1)

    counts = write_sql(OUT_CONTENT, OUT_SQL)
    print("items:", len(items), "skipped (no opening line):", skipped)
    print("DB rows:", counts, "->", OUT_SQL, os.path.getsize(OUT_SQL), "bytes")
    print("per topic:", {t: len(d["scenarios"]) for t, d in sorted(by_topic.items())})
    print("templates:", len(templates))


if __name__ == "__main__":
    main()

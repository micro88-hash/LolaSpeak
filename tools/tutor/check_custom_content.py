"""
Checks your own AI Speaking content (docs/AI_CHAT_CONTENT.md) before you ship it.

    python tools/tutor/check_custom_content.py [file_or_folder ...]

Default: every *.json in obb/content/tutor/custom/. The shipped content it is checked against is
tools/tutor/build/content/ (what tools/tutor/build_tutor_content.py put in the DB).

Errors (exit code 1): bad JSON, unknown keys, unknown template category, bad level ("*", "A1", "A2-C1"), missing
text, a question id used twice, `n` / `entry` pointing at a question that does not exist, an unknown topic,
a placeholder that the category never fills (the learner would see "{x}" literally).
Warnings: an id that replaces a shipped item (fine if you meant it), a `remove` id that matches nothing.
"""
import glob
import json
import os
import re
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
SHIPPED = os.path.join(ROOT, "tools", "tutor", "build", "content")
DEFAULT = os.path.join(ROOT, "obb", "content", "tutor", "custom")

CATEGORIES = """GREETING GREETING_RETURN INTRODUCTION ASK_NAME NAME_ACK TOPIC_INTRO TOPIC_DISCOVERY OPINION_QUESTION
COMPARISON_QUESTION GIVE_OPINION AGREE DISAGREE SHOW_INTEREST EMPATHY ENCOURAGE ASK_CLARIFICATION CLARIFY_REPHRASE
SURPRISE SUGGESTION SHARE_EXPERIENCE EXPLAIN_REASON CHANGE_TOPIC CONTINUE WRAP_UP_OFFER END DONT_KNOW_REASSURE
ANSWER_BACK MEMORY_REFERENCE VOCAB_INTRO REVIEW_TIP GENERIC_FOLLOWUP WHY_FOLLOWUP MEANING RETURN_TO_QUESTION
SHORT_ANSWER_NUDGE THANKS_REPLY USER_QUESTION_REPLY ENTITY_COMMENT TOPIC_FOLLOW THIRD_PERSON_FOLLOWUP""".split()
TEMPLATE_KEYS = {"id", "cat", "t", "lv", "w", "mood", "topics", "tags"}
QUESTION_KEYS = {"id", "lv", "sub", "type", "t", "s", "b", "n", "slot", "kw", "opts", "tense", "easy"}
SCENARIO_KEYS = {"id", "title", "lv", "entry", "w"}
TOPIC_KEYS = {"id", "name", "icon", "description", "keywords", "subtopics", "subjects", "pairs", "opinions", "grammar"}
FILE_KEYS = {"newTopics", "templates", "topics", "remove"}
LEVEL = re.compile(r"^(\*|(A1|A2|B1|B2|C1|C2)(-(A1|A2|B1|B2|C1|C2))?)$")
NEXT_KEY = re.compile(r"^(yes|no|positive|negative|unknown|any|opt:\d+|cat:[a-z_]+|int:[a-z_.]+)$")
PLACEHOLDER = re.compile(r"{[A-Za-z_]+}")


def load(path):
    with open(path, encoding="utf-8") as fh:
        return json.load(fh)


def shipped():
    manifest = load(os.path.join(SHIPPED, "manifest.json"))
    topics = {t["id"] for t in load(os.path.join(SHIPPED, manifest["topics"]))["topics"]}
    questions, scenarios, templates = {}, {}, {}
    for f in manifest["questions"]:
        tc = load(os.path.join(SHIPPED, f))
        for q in tc["questions"]:
            questions[q["id"]] = tc["topic"]
        for s in tc.get("scenarios", []):
            scenarios[s["id"]] = tc["topic"]
    placeholders = {}
    for f in manifest["templates"]:
        for t in load(os.path.join(SHIPPED, f))["templates"]:
            templates[t["id"]] = t["cat"]
            placeholders.setdefault(t["cat"], set()).update(PLACEHOLDER.findall(t["t"]))
    return topics, questions, scenarios, templates, placeholders


def main():
    targets = sys.argv[1:] or [DEFAULT]
    files = []
    for target in targets:
        files += sorted(glob.glob(os.path.join(target, "*.json"))) if os.path.isdir(target) else [target]
    if not files:
        print("no custom content files in", targets)
        return
    topics, questions, scenarios, templates, placeholders = shipped()
    errors, warnings = [], []
    custom_q, custom_s, custom_t, removed = {}, {}, {}, []
    parsed = []
    for path in files:
        try:
            name = os.path.relpath(path, ROOT)
        except ValueError:  # another drive
            name = path
        try:
            data = load(path)
        except Exception as e:  # noqa: BLE001
            errors.append(f"{name}: not valid JSON: {e}")
            continue
        parsed.append((name, data))
        for key in set(data) - FILE_KEYS:
            errors.append(f"{name}: unknown key '{key}' (allowed: {sorted(FILE_KEYS)})")
        for t in data.get("newTopics", []):
            for key in ("id", "name", "icon", "description", "keywords"):
                if key not in t:
                    errors.append(f"{name}: new topic {t.get('id')} needs '{key}'")
            for key in set(t) - TOPIC_KEYS:
                errors.append(f"{name}: new topic {t.get('id')}: unknown key '{key}'")
            topics.add(t.get("id"))
        removed += data.get("remove", [])

    for name, data in parsed:
        for t in data.get("templates", []):
            tid = t.get("id")
            where = f"{name}: template {tid}"
            if not tid:
                errors.append(f"{name}: a template has no id")
                continue
            for key in set(t) - TEMPLATE_KEYS:
                errors.append(f"{where}: unknown key '{key}'")
            if t.get("cat") not in CATEGORIES:
                errors.append(f"{where}: unknown category '{t.get('cat')}'")
            if not str(t.get("t", "")).strip():
                errors.append(f"{where}: empty text 't'")
            if not LEVEL.match(str(t.get("lv", "*"))):
                errors.append(f"{where}: bad level '{t.get('lv')}'")
            for topic in t.get("topics", []):
                if topic not in topics:
                    errors.append(f"{where}: unknown topic '{topic}'")
            allowed = placeholders.get(t.get("cat"), set())
            for ph in PLACEHOLDER.findall(str(t.get("t", ""))):
                if ph not in allowed:
                    errors.append(f"{where}: placeholder {ph} is never filled in category {t.get('cat')} "
                                  f"(allowed there: {' '.join(sorted(allowed)) or 'none'})")
            if tid in custom_t:
                warnings.append(f"{where}: defined again (the later file wins)")
            elif tid in templates:
                warnings.append(f"{where}: replaces the shipped template")
            custom_t[tid] = t
        for tc in data.get("topics", []):
            topic = tc.get("topic")
            if topic not in topics:
                errors.append(f"{name}: unknown topic '{topic}' (add it under newTopics)")
            for q in tc.get("questions", []):
                qid = q.get("id")
                where = f"{name}: question {qid}"
                if not qid:
                    errors.append(f"{name}: a question in {topic} has no id")
                    continue
                for key in set(q) - QUESTION_KEYS:
                    errors.append(f"{where}: unknown key '{key}'")
                if not q.get("t") or not isinstance(q["t"], list) or not all(str(x).strip() for x in q["t"]):
                    errors.append(f"{where}: 't' must be a list of question texts")
                if q.get("type", "open") not in ("open", "yes_no", "choice"):
                    errors.append(f"{where}: type must be open, yes_no or choice")
                if q.get("type") == "choice" and not q.get("opts"):
                    errors.append(f"{where}: a choice question needs 'opts'")
                if not LEVEL.match(str(q.get("lv", "*"))):
                    errors.append(f"{where}: bad level '{q.get('lv')}'")
                for key in q.get("n", {}):
                    if not NEXT_KEY.match(key):
                        errors.append(f"{where}: unknown answer type '{key}' in 'n'")
                if qid in custom_q:
                    errors.append(f"{where}: id used twice in the custom files")
                elif qid in questions:
                    warnings.append(f"{where}: replaces the shipped question")
                custom_q[qid] = q
            for s in tc.get("scenarios", []):
                sid = s.get("id")
                where = f"{name}: scenario {sid}"
                for key in set(s) - SCENARIO_KEYS:
                    errors.append(f"{where}: unknown key '{key}'")
                if not s.get("title") or not s.get("entry"):
                    errors.append(f"{where}: needs 'title' and 'entry'")
                if sid in scenarios:
                    warnings.append(f"{where}: replaces the shipped scenario")
                custom_s[sid] = s

    known_q = (set(questions) | set(custom_q)) - set(removed)
    for qid, q in custom_q.items():
        for key, targets_ in q.get("n", {}).items():
            for target in targets_:
                if target not in known_q:
                    errors.append(f"question {qid}: n.{key} -> '{target}' does not exist")
    for sid, s in custom_s.items():
        for target in s.get("entry", []):
            if target not in known_q:
                errors.append(f"scenario {sid}: entry '{target}' does not exist")
    everything = set(topics) | set(questions) | set(scenarios) | set(templates) | set(custom_q) | set(custom_s) | set(custom_t)
    for rid in removed:
        if rid not in everything:
            warnings.append(f"remove '{rid}': no such id")

    for w in warnings:
        print("warning:", w)
    for e in errors:
        print("ERROR:", e)
    print(f"{len(files)} files: {len(custom_t)} templates, {len(custom_q)} questions, {len(custom_s)} scenarios, "
          f"{len(removed)} removed - {len(errors)} errors, {len(warnings)} warnings")
    sys.exit(1 if errors else 0)


if __name__ == "__main__":
    main()

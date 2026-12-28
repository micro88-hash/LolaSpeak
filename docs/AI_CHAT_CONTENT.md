# Adding or editing AI chat templates and questions

The AI Speaking chat runs fully offline. The tutor engine (`app/src/main/java/com/lolaspeak/engine`) has no
fixed sentences in code: everything it says comes from **content**.

| content | what it is | example |
|---|---|---|
| **template** | one tutor line, picked by *category* (greeting, reaction, follow-up, goodbye, ...) | `"Oh, {x}! That sounds like a great trip."` |
| **question** | a question in a *topic*, with suggested answers and the next question per kind of answer | `"Do you usually pack light?"` |
| **scenario** | a short conversation in a topic: its title and the question(s) it starts with | `"Packing for a trip"` |
| **topic** | a subject the tutor can talk about (travel, food, work, ...) | `travel` |

The built-in content (10,800 templates, about 3,000 questions, 20 topics) is in the app database. **Your own
content goes in JSON files.** The app reads them every time the tutor starts. You don't change the database or
the code, and you don't rebuild the APK.

---

## 1. Where the files go

| place | when to use it | how it reaches the app |
|---|---|---|
| `obb/content/tutor/custom/*.json` | content you ship | `gradlew :app:packageObb`, then install the new OBB (`tools\obb\push_obb.bat`) |
| `/sdcard/Android/data/com.lolaspeak.lolaspeak/files/tutor_custom/*.json` | quick tests on a phone or emulator | `adb push my.json /sdcard/Android/data/com.lolaspeak.lolaspeak/files/tutor_custom/`, then restart the app |

- Files are read in name order: first the OBB folder, then the device folder.
- When two files define the same id, the later file wins. Name them `10_food.json`, `20_travel.json`, ... to control the order.
- A file with a mistake is skipped. It never breaks the chat. The reason is in the log: `adb logcat -s TutorCustom OfflineTutor`.

The example file `obb/content/tutor/custom/my_content.json` is shipped with the app. Copy it as a starting point.

## 2. File format

```json
{
  "newTopics": [],
  "templates": [],
  "topics":    [ { "topic": "travel", "scenarios": [], "questions": [] } ],
  "remove":    []
}
```

Every part is optional.

- **Same id as a built-in item:** your item **replaces** it.
- **New id:** your item is **added**.
- **`remove`:** a list of built-in ids to hide.

Give your ids a prefix of your own, like `my.` or `kr.`, so you never replace a built-in item by accident.

### 2.1 Templates (tutor lines)

```json
{ "id": "my.encourage_1", "cat": "ENCOURAGE", "t": "You're doing really well. Keep going!", "lv": "A1-B1" }
```

| key | required | meaning |
|---|---|---|
| `id` | yes | unique id |
| `cat` | yes | category, see the table below |
| `t` | yes | the sentence |
| `lv` | no | learner levels: `"*"` (all, default), `"A2"`, `"A1-B1"` |
| `w` | no | weight: how often it is picked compared with the other lines of the same category (default 1.0; 2.0 = twice as often) |
| `topics` | no | only use it in these topics, e.g. `["travel"]` |
| `mood` | no | `positive`, `negative` or `neutral`: only after an answer with that mood (for `SHOW_INTEREST`, `EMPATHY`, ...) |
| `tags` | no | advanced conditions, copied from built-in lines (`time:morning`, `ctx:cat:food`, ...) |

**Placeholders.** The engine fills these in. Use only the ones a category supports, or the learner will see
`{x}` as plain text. `tools/tutor/check_custom_content.py` checks this for you.

| category | when the tutor says it | placeholders |
|---|---|---|
| `GREETING` | first line of a new chat | – |
| `GREETING_RETURN` | first line when the learner comes back | `{name}` |
| `INTRODUCTION`, `ASK_NAME`, `NAME_ACK` | getting to know the learner | `{name}` (NAME_ACK) |
| `TOPIC_INTRO`, `CHANGE_TOPIC`, `TOPIC_DISCOVERY` | starting / switching a topic | `{topic}` |
| `SHOW_INTEREST`, `SURPRISE` | reaction to an answer | `{x}` (what the learner mentioned), `{X}` (same, capitalised) |
| `GENERIC_FOLLOWUP`, `WHY_FOLLOWUP`, `THIRD_PERSON_FOLLOWUP`, `TOPIC_FOLLOW` | follow-up question | `{x}` |
| `EMPATHY`, `ENCOURAGE`, `AGREE`, `DISAGREE` | reaction | – |
| `OPINION_QUESTION` | "What do you think about ...?" | `{subject}` |
| `COMPARISON_QUESTION` | "Do you prefer ... or ...?" | `{a}`, `{b}` |
| `GIVE_OPINION`, `SHARE_EXPERIENCE`, `EXPLAIN_REASON` | the tutor's own view | `{opinion}` (GIVE_OPINION) |
| `ANSWER_BACK`, `USER_QUESTION_REPLY` | answer to "what about you?" | `{answer}`, `{x}` |
| `MEMORY_REFERENCE` | "Last time you told me ..." | `{mem}` |
| `MEANING`, `VOCAB_INTRO` | explaining a word | `{word}`, `{definition}`, `{example}` |
| `SUGGESTION`, `REVIEW_TIP` | a tip | `{tip}` |
| `ASK_CLARIFICATION`, `CLARIFY_REPHRASE`, `RETURN_TO_QUESTION`, `SHORT_ANSWER_NUDGE`, `DONT_KNOW_REASSURE` | when the answer was unclear, short or "I don't know" | – |
| `CONTINUE` | going on after a question chain is done | – |
| `THANKS_REPLY` | reply to "thank you" | – |
| `WRAP_UP_OFFER`, `END` | ending the chat | `{name}` |

For more placeholders, look at the built-in lines of the same category in
`tools/tutor/build/content/templates.json`.

### 2.2 Questions

```json
{
  "id": "my.travel.pack_light",
  "lv": "A2-C2",
  "type": "yes_no",
  "t": ["Do you usually pack light?", "Do you travel with just a small bag?"],
  "s": ["Yes, just a backpack.", "No, I always take a big suitcase."],
  "b": ["I try to pack light, but I usually fail!"],
  "n": { "yes": ["my.travel.light_tip"], "no": ["my.travel.heavy_why"] },
  "kw": ["light", "bag"],
  "easy": "Do you take a small bag?"
}
```

| key | required | meaning |
|---|---|---|
| `id` | yes | unique id (the topic is in the id by convention: `my.travel.xxx`) |
| `t` | yes | one or more ways to ask the same thing; the tutor picks one |
| `type` | no | `open` (default), `yes_no`, `choice` (then also `opts`) |
| `lv` | no | levels, as for templates |
| `s` | no | suggested answers, shown as hints to the learner |
| `b` | no | the tutor's own answer when the learner asks back ("What about you?") |
| `n` | no | the next question for each kind of answer: `yes`, `no`, `positive`, `negative`, `unknown` ("I don't know"), `any`, `opt:1` (first option of a choice question), `cat:<entity category>` (e.g. `cat:food`) |
| `kw` | no | keywords that help the tutor recognise that an answer is on topic |
| `opts` | choice only | the options, in the order they appear in the text |
| `slot` | no | remembers the answer (`job`, `hometown`, ...) for later `{mem}` lines |
| `tense` | no | `present` (default), `past`, `future` |
| `easy` | no | a simpler version, used when the learner asks "What?" / "I don't understand" |

Questions go in a **topic block**:

```json
"topics": [
  { "topic": "travel", "scenarios": [ ... ], "questions": [ ... ] }
]
```

Topic ids: `daily_life family friends work business shopping restaurants travel technology education health
entertainment hobbies sports weather relationships personal_development job_interviews money free`.

### 2.3 Scenarios (a conversation that starts with your questions)

```json
{ "id": "my.travel.packing", "title": "Packing for a trip", "lv": "A1-B2", "entry": ["my.travel.pack_first"], "w": 1.0 }
```

- `entry`: the first question or questions; the tutor follows the `n` links from there.
- `w`: how often this scenario is chosen inside its topic. `0` means never at random. This is how the AI Speaking role plays (`lola.<itemId>`) are built.

### 2.4 A new topic

You only need this for a topic id that does not exist yet:

```json
"newTopics": [
  { "id": "space", "name": "Space", "icon": "🚀", "description": "Planets, stars and space travel",
    "keywords": ["space", "planet", "star", "rocket", "astronaut", "moon"] }
]
```

Then add a `{ "topic": "space", ... }` block with its questions under `topics`.

### 2.5 Changing or hiding built-in content

- **Change** a built-in line or question: use its id. Find ids in `tools/tutor/build/content/templates.json` and `tools/tutor/build/content/questions/*.json`.
- **Change the follow-ups of an AI Speaking role play:** its scenario is `lola.<itemId>`, and its opening question is `lola.<itemId>.open`. Replace that question and add an `n` to it. The item ids are in `tools/tutor/build/lolaspeak_items.json`.
- **Hide** something: `"remove": ["show_interest_17", "travel.dream_trip"]`.

## 3. Check before you ship

```
python tools/tutor/check_custom_content.py                 # all files in obb/content/tutor/custom/
python tools/tutor/check_custom_content.py my_file.json    # one file
```

The script catches:

- bad JSON
- unknown keys or categories
- bad levels
- links (`n`, `entry`) to questions that do not exist
- unknown topics
- placeholders the category never fills

It warns when you replace a built-in item. Exit code 0 means the file is OK.

## 4. Ship it

1. Edit or add files in `obb/content/tutor/custom/`.
2. `python tools/tutor/check_custom_content.py`
3. `gradlew :app:packageObb`. This writes `obb/build/main.<versionCode>.com.lolaspeak.lolaspeak.obb`.
4. Install the OBB with `tools\obb\push_obb.bat [adb serial]`, or ship it with the APK.
5. Start the app and open an AI Speaking chat. To check what was loaded:

   ```
   adb logcat -s TutorCustom OfflineTutor
   TutorCustom: tutor/custom/my_content.json: 4 templates, 4 questions, 1 scenarios, 0 new topics, 0 removed
   OfflineTutor: tutor content from DB + 1 custom files: topics=20 scenarios=... questions=... templates=...
   ```

You don't need a new APK: the app reads the files at start. The same goes for the device folder: push the file
and restart the app.

## 5. Making it part of the built-in content (optional)

To move your content into the database for good, add it to the tutor content project and run
`tools/tutor/build_tutor_content.py`. That rebuilds `obb/content/database/tutor_content_v13.sql`, which a
migration loads. Then rebuild the DB with `tools/database/build_backend_db.py`. For everyday edits, the custom
files above are simpler.

## 6. How it works (for developers)

- `database/entity/tutor/TutorCustomContent.kt` finds the files (`ObbAssets.list("tutor/custom/")` and `getExternalFilesDir("tutor_custom")`), parses them (`TutorCustomFile`), and merges them by id into the `ContentBundle`.
- `TutorContentLoader.load(custom)` builds the bundle from the `tutor_*` tables, then applies the custom files.
- `services/tutor/OfflineTutor.load()` calls it once per engine start.
- Sentence vectors for new texts are computed on first use and cached in the `tutor_vector_cache` table.

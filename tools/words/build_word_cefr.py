"""
Fills the empty CEFR level of the app's words (table word_item_data, column cefrLevel) with standard codes
A1 ... C2, and writes them as the DB migration 16 -> 17 (app/src/main/assets/database/word_cefr_v17.sql).

    python tools/words/build_word_cefr.py [--words-data DIR] [--db db/backend.db]

Only words whose cefrLevel is empty or NULL get a value; the 670 values that came from the server
(digits 1-5 and letters A/B/C) are kept as they are.

Level of a word, first source that knows it:
  1. CEFR-J Vocabulary Profile 1.5 (A1-B2)        cefrj-vocabulary-profile-1.5.csv
  2. Octanove Vocabulary Profile C1/C2 1.0        octanove-vocabulary-profile-c1c2-1.0.csv
  3. Kelly list, English (A1-C2, Sharoff)          en_m3.xls
  4. word frequency (wordfreq Zipf value), with cut points calibrated on the words the lists know
A word with several entries (parts of speech) gets its easiest level. Inflected forms are looked up by their
base form (socks -> sock, cities -> city, used -> use, making -> make, went -> go, bigger -> big). For phrases
("thank you") the hardest word decides. Entries without Latin letters (Greek letter pairs) are left empty.

Also writes tools/words/word_cefr_levels.csv (id, word, level, source) for review.
Needs: pip install wordfreq xlrd==2.0.1
"""
import argparse
import csv
import io
import os
import re
import sqlite3
from collections import Counter, defaultdict

import xlrd
from wordfreq import zipf_frequency

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
LEVELS = ["A1", "A2", "B1", "B2", "C1", "C2"]
RANK = {lv: i for i, lv in enumerate(LEVELS)}
C2_ZIPF = 3.0
SQL_OUT = os.path.join(ROOT, "app", "src", "main", "assets", "database", "word_cefr_v17.sql")
CSV_OUT = os.path.join(ROOT, "tools", "words", "word_cefr_levels.csv")


def easiest(a, b):
    return a if a and (not b or RANK[a] <= RANK[b]) else b


def load_profile(path):
    levels = {}
    for row in csv.DictReader(io.open(path, encoding="utf-8-sig")):
        level = row["CEFR"].strip()
        if level not in RANK:
            continue
        for word in row["headword"].split("/"):
            word = word.strip().lower()
            if word:
                levels[word] = easiest(levels.get(word), level)
    return levels


def load_kelly(path):
    levels = {}
    sheet = xlrd.open_workbook(path).sheet_by_index(0)
    for i in range(1, sheet.nrows):
        word = str(sheet.cell_value(i, 1)).strip().lower()
        level = re.sub(r"[^A-C0-9]", "", str(sheet.cell_value(i, 3)))
        if word and level in RANK:
            levels[word] = easiest(levels.get(word), level)
    return levels


IRREGULAR = {
    "went": "go", "gone": "go", "took": "take", "taken": "take", "came": "come", "said": "say", "made": "make",
    "got": "get", "gotten": "get", "gave": "give", "given": "give", "told": "tell", "knew": "know", "known": "know",
    "felt": "feel", "fell": "fall", "fallen": "fall", "met": "meet", "born": "bear", "broke": "break",
    "broken": "break", "drove": "drive", "driven": "drive", "saw": "see", "seen": "see", "thought": "think",
    "brought": "bring", "bought": "buy", "caught": "catch", "taught": "teach", "found": "find", "left": "leave",
    "kept": "keep", "slept": "sleep", "spent": "spend", "sent": "send", "built": "build", "lost": "lose",
    "paid": "pay", "sold": "sell", "stood": "stand", "understood": "understand", "wrote": "write",
    "written": "write", "ran": "run", "began": "begin", "begun": "begin", "ate": "eat", "eaten": "eat",
    "drank": "drink", "drunk": "drink", "sang": "sing", "sung": "sing", "swam": "swim", "flew": "fly",
    "flown": "fly", "wore": "wear", "worn": "wear", "chose": "choose", "chosen": "choose", "spoke": "speak",
    "spoken": "speak", "stole": "steal", "stolen": "steal", "forgot": "forget", "forgotten": "forget",
    "hid": "hide", "hidden": "hide", "rode": "ride", "ridden": "ride", "rose": "rise", "risen": "rise",
    "shook": "shake", "woke": "wake", "won": "win", "held": "hold", "heard": "hear", "meant": "mean",
    "led": "lead", "fed": "feed", "fought": "fight", "sought": "seek", "threw": "throw", "thrown": "throw",
    "grew": "grow", "grown": "grow", "blew": "blow", "drew": "draw", "drawn": "draw", "children": "child",
    "men": "man", "women": "woman", "people": "person", "feet": "foot", "teeth": "tooth", "mice": "mouse",
    "geese": "goose", "better": "good", "best": "good", "worse": "bad", "worst": "bad",
    "won't": "will", "can't": "can", "cannot": "can", "don't": "do", "doesn't": "do", "didn't": "do",
    "isn't": "be", "aren't": "be", "wasn't": "be", "weren't": "be", "gonna": "go", "wanna": "want",
}


def base_forms(word):
    """The word, then likely base forms of an inflected word."""
    forms = [word]
    if word in IRREGULAR:
        forms.append(IRREGULAR[word])
    for suffix in ("est", "er"):  # bigger -> big, largest -> large, easier -> easy
        if word.endswith(suffix) and len(word) > len(suffix) + 2:
            stem = word[: -len(suffix)]
            forms += [stem, stem + "e"]
            if stem.endswith("i"):
                forms.append(stem[:-1] + "y")
            if len(stem) > 2 and stem[-1] == stem[-2]:
                forms.append(stem[:-1])
    if word.endswith("ies") and len(word) > 4:
        forms.append(word[:-3] + "y")
    if word.endswith("es") and len(word) > 3:
        forms.append(word[:-2])
    if word.endswith("s") and not word.endswith("ss") and len(word) > 3:
        forms.append(word[:-1])
    if word.endswith("ied") and len(word) > 4:
        forms.append(word[:-3] + "y")
    if word.endswith("ed") and len(word) > 4:
        forms += [word[:-2], word[:-1], word[:-3] if word[-3] == word[-4] else word[:-2]]
    if word.endswith("ing") and len(word) > 5:
        forms += [word[:-3], word[:-3] + "e", word[:-4] if word[-4] == word[-5] else word[:-3]]
    return forms


class Leveller:
    def __init__(self, cefrj, octanove, kelly):
        self.sources = [("cefr-j", cefrj), ("octanove", octanove), ("kelly", kelly)]
        self.cuts = None

    def from_lists(self, word):
        for form in base_forms(word):
            for name, levels in self.sources:
                if form in levels:
                    return levels[form], name if form == word else name + " (" + form + ")"
        return None, None

    def calibrate(self, words):
        """
        Zipf cut points A1|A2 ... B2|C1: midpoint of the median Zipf of neighbouring levels, measured on the
        words the lists know. The lists' C1 and C2 words are equally frequent (both about 3.7), so C2 is kept
        for really rare words: Zipf below C2_ZIPF (fewer than about one use per million words).
        """
        by_level = defaultdict(list)
        for word in words:
            level, _ = self.from_lists(word)
            if level and " " not in word:
                by_level[level].append(zipf_frequency(word, "en"))
        medians = [sorted(by_level[lv])[len(by_level[lv]) // 2] for lv in LEVELS]
        self.cuts = [(medians[i] + medians[i + 1]) / 2 for i in range(len(LEVELS) - 2)] + [C2_ZIPF]
        return medians

    def from_frequency(self, word):
        zipf = min((zipf_frequency(part, "en") for part in word.split()), default=0.0)
        for level, cut in zip(LEVELS, self.cuts):
            if zipf >= cut:
                return level
        return LEVELS[-1]

    def level(self, word):
        word = word.strip().lower()
        level, source = self.from_lists(word)
        if level:
            return level, source
        parts = word.split()
        if len(parts) > 1:
            known = [self.from_lists(part)[0] for part in parts]
            if all(known):
                return max(known, key=RANK.get), "phrase (lists)"
        return self.from_frequency(word), "frequency"


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--words-data", default=os.path.join(ROOT, "..", "upload_2026_11_02", "words_data"))
    parser.add_argument("--db", default=os.path.join(ROOT, "db", "backend.db"))
    args = parser.parse_args()

    leveller = Leveller(
        load_profile(os.path.join(args.words_data, "cefrj-vocabulary-profile-1.5.csv")),
        load_profile(os.path.join(args.words_data, "octanove-vocabulary-profile-c1c2-1.0.csv")),
        load_kelly(os.path.join(args.words_data, "en_m3.xls")),
    )
    con = sqlite3.connect(args.db)
    rows = con.execute("SELECT id, word FROM word_item_data WHERE cefrLevel IS NULL OR cefrLevel = '' ORDER BY id").fetchall()
    con.close()
    medians = leveller.calibrate([word.lower() for _, word in rows])
    print("median zipf per level:", dict(zip(LEVELS, ["%.2f" % m for m in medians])))
    print("zipf cut points:", ["%.2f" % c for c in leveller.cuts])

    # entries without Latin letters (e.g. Greek letter pairs) are not English words: left empty
    skipped = [word for _, word in rows if not re.search(r"[A-Za-z]", word)]
    results = [(word_id, word) + leveller.level(word) for word_id, word in rows if re.search(r"[A-Za-z]", word)]
    print("left empty (not English):", len(skipped), skipped)
    with io.open(SQL_OUT, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("-- CEFR level (A1-C2) of the words that had none (tools/words/build_word_cefr.py), DB migration 16 -> 17\n")
        for word_id, _, level, _ in results:
            fh.write("UPDATE `word_item_data` SET `cefrLevel` = '%s' WHERE `id` = %d AND (`cefrLevel` IS NULL OR `cefrLevel` = '')\n"
                     % (level, word_id))
    with io.open(CSV_OUT, "w", encoding="utf-8", newline="") as fh:
        writer = csv.writer(fh)
        writer.writerow(["id", "word", "cefrLevel", "source"])
        writer.writerows(results)

    print("%d words -> %s" % (len(results), SQL_OUT))
    print("levels:", dict(sorted(Counter(r[2] for r in results).items())))
    print("sources:", dict(Counter(r[3].split(" (")[0] for r in results).most_common()))


if __name__ == "__main__":
    main()

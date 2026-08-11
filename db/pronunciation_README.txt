--- IPA
IPA: International Phonetic Alphabet.

--- CEFR level
-- General 
CEFR: Common European Framework of Reference for Languages.

It’s a scale that describes how well someone can use a language, from beginner to advanced:

Level	Name	Rough meaning
A1 Beginner; Simple phrases, introduce yourself
A2 Elementary; Basic everyday needs
B1 Intermediate; Handle most travel/work situations
B2 Upper intermediate; Argue a point, understand complex text
C1 Advanced; Fluent, nuanced, professional use
C2 Proficiency; Near-native mastery

When we say a sentence or idiom is B2, we mean it’s language learners typically meet and use comfortably at that stage — not that the grammar is hard, but that the vocabulary/idiom (like pig out) fits that band.


CEFR can apply to a word (or phrase), not only to a whole person or text.

Person: “I’m B2 in English.”
Word/phrase: “pig out is B2 vocabulary.”
Sentence/text: “This sentence is about B2 overall.”

Word levels are estimates from learner dictionaries and corpora (e.g. how early students usually learn it). The same word can shift by sense:

Item	Typical CEFR
pizza; A1–A2
every time; B1
pig out; B2
buffet (meal); B1–B2

So CEFR for words = how advanced that vocabulary usually is, not a grade for one sentence alone.

-- Estimate Level for sentences
- What to look at
*Vocabulary* — hardest/rarest words and idioms (often the main driver)
    I like pizza. → A1–A2
    I pig out every time there's pizza. → B2 because of pig out
*Grammar / structure* — tense, clauses, passives, conditionals
    If I had known… pushes toward B2–C1 even with simple words
*Length & density* — more clauses, modifiers, and abstract ideas → higher
*Register* — slang/idioms (pig out) often rated higher than formal equivalents (eat a lot)
*Overall* — usually take the highest demanding element, not the average

- Practical ways to detect it
Method	How it works	Good for
Word lists; Map each word to a CEFR list (e.g. English Profile, CEFR-J, Oxford 3000/5000 tagged by level) → sentence ≈ max or top-percentile word level; Apps, fast scoring
Readability + rules; Combine word levels with syntax features (clause count, tense, etc.); More stable than words alone
ML / LLM classifier; Train or prompt a model: “Rate this sentence A1–C2”; Flexible, needs calibration
Human judgment; Teacher/rater using CEFR descriptors; Gold standard, slow

- Simple rule many apps use
sentence_level ≈ max(word_levels) 
                 raised by grammar complexity
                 raised by idioms/phrasal verbs
Example: all words A2 except pig out (B2) → sentence B2.

- Caveats
Ambiguous words (buffet, set) need sense disambiguation
Spoken informal English can look “hard” on paper but be easy in context
One sentence ≠ a learner’s true CEFR; it’s only an item difficulty estimate
If you want this in LolaSpeak, the usual stack is: *CEFR-tagged lexicon* + *idiom list* + *light grammar features* (and optionally an LLM as a second opinion). I can sketch that pipeline next if you want.
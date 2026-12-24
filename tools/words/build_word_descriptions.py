"""
Fills the missing / wrong short description of the app's words (table word_item_data, column description).

    python tools/words/build_word_descriptions.py [--db db/backend.db]

A description is rewritten when it is empty or is not a description at all (a single token such as "s8", "verb",
"animal", "adjective,feeling"). The ~670 real descriptions that came from the server are kept.

New descriptions are short (one clause, at most ~80 characters) and give the FIRST (most common) meaning:
  * WordNet: of all senses of the word, the one used most (WordNet lemma counts; the WordNet order on a tie),
    its definition cut at the first ';' and without parentheses;
  * MANUAL below: function words, abbreviations and compounds that WordNet does not have.
Output: tools/words/word_descriptions.sql (one UPDATE per line), applied by tools/database/build_backend_db.py.

Needs: pip install nltk; python -c "import nltk; nltk.download('wordnet')"
"""
import argparse
import io
import os
import re
import sqlite3

from nltk.corpus import wordnet as wn

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
OUT = os.path.join(ROOT, "tools", "words", "word_descriptions.sql")
MAX_LEN = 70

MANUAL = {
    "admin": "A person who manages a system or an organization.",
    "aftershave": "A lotion put on the face after shaving.",
    "against": "In opposition to someone or something.",
    "airbag": "A safety bag in a car that inflates in a crash.",
    "although": "In spite of the fact that.",
    "amid": "In the middle of something.",
    "amidst": "In the middle of something.",
    "among": "Surrounded by or included in a group.",
    "amongst": "Surrounded by or included in a group.",
    "and": "Used to join words or parts of a sentence.",
    "anybody": "Any person at all.",
    "anyone": "Any person at all.",
    "anything": "Any thing at all.",
    "anytime": "At any time you like.",
    "archenemy": "A person's main enemy.",
    "artsy": "Interested in or related to the arts.",
    "babysit": "To take care of a child while the parents are away.",
    "because": "For the reason that.",
    "beside": "At the side of; next to.",
    "bicep": "The large muscle at the front of the upper arm.",
    "biggie": "Something or someone important or big.",
    "bono": "Latin for 'good'; used in names and phrases.",
    "bro": "Informal word for a brother or a male friend.",
    "burnout": "Extreme tiredness caused by too much work or stress.",
    "cannot": "Is not able to; is not allowed to.",
    "carpool": "To share a car ride with other people.",
    "celeb": "A famous person.",
    "Cinco": "Spanish for 'five', as in Cinco de Mayo.",
    "coed": "Including both male and female students.",
    "comedic": "Related to comedy; funny.",
    "could": "Past form of can; used for a possibility or a polite request.",
    "councilor": "A member of a council.",
    "countermaneuver": "A move made to answer or block another move.",
    "curation": "Choosing and organizing items for a collection or display.",
    "cutie": "An attractive or lovable person.",
    "cutover": "A switch from an old system to a new one.",
    "diy": "Do it yourself: making or fixing something without an expert.",
    "during": "Throughout the time that something lasts.",
    "else": "In addition; other than what was mentioned.",
    "everybody": "Every person.",
    "everyone": "Every person.",
    "everything": "All things.",
    "fajita": "A Mexican dish of grilled meat and vegetables in a tortilla.",
    "fest": "A festival or a large event.",
    "feta": "A soft white salty cheese from Greece.",
    "foley": "Sound effects added to a film.",
    "for": "Used to show purpose or who something is meant for.",
    "foundational": "Forming the basis of something.",
    "globalism": "The idea of acting on a worldwide scale.",
    "gonna": "Informal form of 'going to'.",
    "gratin": "A baked dish topped with cheese or breadcrumbs.",
    "guarana": "A plant whose seeds are used in energy drinks.",
    "hairdryer": "A machine that blows hot air to dry hair.",
    "hairspray": "A spray used to keep hair in place.",
    "handprint": "A mark made by a hand.",
    "hardcopy": "A printed paper copy of a document.",
    "her": "Belonging to or about a woman or girl.",
    "herself": "That same woman or girl.",
    "hey": "Used to get someone's attention or to greet them.",
    "himself": "That same man or boy.",
    "his": "Belonging to a man or boy.",
    "hoodie": "A sweatshirt with a hood.",
    "how": "In what way; by what means.",
    "huh": "Used to show surprise or to ask for repetition.",
    "if": "Used to talk about a condition.",
    "into": "To the inside of something.",
    "itself": "That same thing or animal.",
    "jasmin": "A plant with sweet-smelling white flowers.",
    "jawline": "The outline of the lower jaw.",
    "keyword": "A word that is important or used to search.",
    "kickball": "A game like baseball played with a large rubber ball.",
    "knowhow": "Practical knowledge and skill.",
    "latina": "A woman or girl from Latin America.",
    "lawnmower": "A machine for cutting grass.",
    "likability": "The quality of being easy to like.",
    "login": "The act of entering a computer system with a name and password.",
    "logout": "The act of leaving a computer system you were logged into.",
    "manmade": "Made by people, not natural.",
    "marketability": "How easy something is to sell.",
    "mixup": "A mistake caused by confusion.",
    "moisturizer": "A cream that keeps the skin soft.",
    "multifunctional": "Able to do several jobs.",
    "multimillion": "Worth several million.",
    "my": "Belonging to me.",
    "myself": "Me, used when I am also the doer.",
    "nah": "Informal way of saying no.",
    "nametag": "A badge showing a person's name.",
    "nerdy": "Interested in studying or technology in a way others find odd.",
    "nevermind": "Used to say something is not important.",
    "nitty": "Related to small details, as in nitty-gritty.",
    "nocturn": "A night prayer or service.",
    "nonimmigrant": "A foreign visitor who is not staying permanently.",
    "nonprofitable": "Not making a profit.",
    "nope": "Informal way of saying no.",
    "nostalgy": "A warm feeling about the past.",
    "offline": "Not connected to the internet.",
    "onboard": "On a ship, plane or train, or part of a team.",
    "oneself": "The same person as the one who acts.",
    "onto": "To a position on a surface.",
    "ought": "Used to say what is right or the best thing to do.",
    "our": "Belonging to us.",
    "ourselves": "Us, used when we are also the doers.",
    "overreliance": "Depending too much on someone or something.",
    "oversell": "To praise or promote something too much.",
    "overthink": "To think about something too much.",
    "payout": "A sum of money that is paid.",
    "per": "For each.",
    "pinup": "A picture of an attractive person put on a wall.",
    "playdate": "A planned time for children to play together.",
    "polycarbonate": "A strong clear plastic.",
    "portobello": "A large brown edible mushroom.",
    "postgraduation": "Happening after finishing a degree.",
    "postproduction": "Work done on a film or recording after it is shot.",
    "prequel": "A story that takes place before an earlier story.",
    "presale": "A sale held before the general sale begins.",
    "promo": "An advertisement for a product or event.",
    "pullup": "An exercise of lifting yourself up on a bar.",
    "pushbutton": "A button that is pressed to work a machine.",
    "quinoa": "A grain-like seed eaten as food.",
    "raincheck": "A promise to do something at a later time.",
    "rancho": "A ranch, or small farm, in Spanish-speaking regions.",
    "reattach": "To fasten something again.",
    "rebook": "To make a reservation again.",
    "rebrand": "To give a company or product a new image.",
    "reconnect": "To connect again.",
    "redirection": "Sending something in a new direction.",
    "redraw": "To draw again.",
    "refundable": "Able to be paid back.",
    "rehab": "Treatment to recover from addiction or injury.",
    "relatable": "Easy to understand and feel connected to.",
    "remix": "A new version of a song made by changing the original.",
    "rewind": "To wind a recording back to an earlier point.",
    "ripoff": "Something that costs far too much; a cheap copy.",
    "rosen": "German word for roses; used in names.",
    "rulebook": "A book that lists the rules.",
    "sautee": "To fry food quickly in a little oil.",
    "shall": "Used to offer or suggest something, or to talk about the future.",
    "she": "A woman or girl already mentioned.",
    "shirtless": "Not wearing a shirt.",
    "should": "Used to say what is right or a good idea.",
    "showoff": "A person who tries to impress others.",
    "since": "From a time in the past until now.",
    "something": "A thing that is not named.",
    "spake": "Old form of 'spoke'.",
    "standup": "Comedy performed by one person standing before an audience.",
    "stonecraft": "The skill of working with stone.",
    "storytelling": "The activity of telling stories.",
    "stuntman": "A person who does dangerous acts in films.",
    "subcategory": "A smaller group inside a category.",
    "subgenre": "A smaller type inside a genre.",
    "subplot": "A secondary story inside a main story.",
    "subproduct": "A product made as part of making another.",
    "supercar": "A very fast and expensive sports car.",
    "superhero": "A hero with special powers.",
    "than": "Used to compare two things.",
    "that": "Used to point to a thing farther away.",
    "the": "Used before a noun that is known or specific.",
    "their": "Belonging to them.",
    "themselves": "Them, used when they are also the doers.",
    "these": "Used to point to things that are near.",
    "they": "The people or things already mentioned.",
    "this": "Used to point to a thing that is near.",
    "those": "Used to point to things that are farther away.",
    "toolkit": "A set of tools.",
    "topograpgy": "The shape and features of the land.",
    "toward": "In the direction of.",
    "towards": "In the direction of.",
    "tracksuit": "Loose clothing worn for exercise.",
    "trailblaze": "To be the first to do something new.",
    "transformative": "Causing a big change.",
    "turbo": "A device that makes an engine more powerful.",
    "uncountable": "Too many to be counted.",
    "unless": "Except if.",
    "unsubscribe": "To cancel a subscription.",
    "until": "Up to the time that.",
    "unto": "Old word for 'to'.",
    "upon": "On top of something.",
    "versus": "Against.",
    "via": "By way of; through.",
    "waitlist": "A list of people waiting for a place.",
    "wanna": "Informal form of 'want to'.",
    "watchout": "A warning to be careful.",
    "we": "The speaker and other people.",
    "what": "Used to ask about a thing.",
    "when": "At what time.",
    "whenever": "At any time that.",
    "where": "In or to which place.",
    "whereas": "While in contrast.",
    "whether": "Used to talk about two possibilities.",
    "which": "Used to ask about one of a group.",
    "whilst": "At the same time as.",
    "whitespace": "Empty space on a page.",
    "whoa": "Used to say stop or to show surprise.",
    "whoever": "Any person who.",
    "whom": "Used as the object to ask which person.",
    "whose": "Belonging to which person.",
    "with": "Together; having.",
    "without": "Not having.",
    "won't": "Short form of 'will not'.",
    "wornout": "Too used or tired to be used again.",
    "would": "Used for a possible or polite action.",
    "yo": "Informal greeting.",
    "you": "The person being spoken to.",
    "your": "Belonging to you.",
    "yourself": "You, used when you are also the doer.",
    "yup": "Informal way of saying yes.",
    "α": "The first letter of the Greek alphabet (alpha).",
    "β": "The second letter of the Greek alphabet (beta).",
    "γ": "The third letter of the Greek alphabet (gamma).",
    "δ": "The fourth letter of the Greek alphabet (delta).",
    "ε": "The fifth letter of the Greek alphabet (epsilon).",
    "ζ": "The sixth letter of the Greek alphabet (zeta).",
    "η": "The seventh letter of the Greek alphabet (eta).",
    "ι": "The ninth letter of the Greek alphabet (iota).",
    "κ": "The tenth letter of the Greek alphabet (kappa).",
    "λ": "The eleventh letter of the Greek alphabet (lambda).",
    "μ": "The twelfth letter of the Greek alphabet (mu).",
    "ν": "The thirteenth letter of the Greek alphabet (nu).",
    "ξ": "The fourteenth letter of the Greek alphabet (xi).",
    "ο": "The fifteenth letter of the Greek alphabet (omicron).",
    "π": "The sixteenth letter of the Greek alphabet (pi).",
    "ρ": "The seventeenth letter of the Greek alphabet (rho).",
    "σ": "The eighteenth letter of the Greek alphabet (sigma).",
    "τ": "The nineteenth letter of the Greek alphabet (tau).",
    "υ": "The twentieth letter of the Greek alphabet (upsilon).",
    "φ": "The twenty-first letter of the Greek alphabet (phi).",
    "χ": "The twenty-second letter of the Greek alphabet (chi).",
    "ψ": "The twenty-third letter of the Greek alphabet (psi).",
    "ω": "The last letter of the Greek alphabet (omega).",
}
MANUAL = {key.lower(): value for key, value in MANUAL.items()}

DANGLING = {"a", "an", "the", "of", "to", "and", "or", "in", "on", "by", "for", "with", "that", "which", "is", "as",
            "used", "such", "like", "into", "also", "from", "at", "than", "its", "their", "one"}
# a long definition is cut before one of these (when enough text is left before it)
CUT_BEFORE = re.compile(r"\s+(?:especially|usually|typically|such as|used (?:for|to|in|as|by)|of the (?:genus|family)|"
                        r"consisting of|characterized by|that (?:is|are|has|have|can|may)\b|which)\b")


def shorten(text):
    text = re.sub(r"\([^)]*\)", "", text)
    text = re.sub(r"\s+", " ", text.split(";")[0]).strip(" ,")
    match = CUT_BEFORE.search(text, 22)
    if match:
        text = text[:match.start()]
    if len(text) > 45 and ", " in text[25:MAX_LEN]:
        text = text[:25 + text[25:].index(", ")]
    if len(text) > MAX_LEN:
        cut = text[:MAX_LEN]
        comma = cut.rfind(", ")
        cut = cut[:comma] if comma >= 30 else cut[:cut.rfind(" ")]
        text = cut
    words = text.split()
    while len(words) > 2 and words[-1].lower().strip(",") in DANGLING:
        words.pop()
    text = " ".join(words).rstrip(", ")
    text = text.rstrip(":")
    return text[:1].upper() + text[1:] + ("" if text.endswith(".") else ".")


# Common words whose most used WordNet sense is not the meaning a learner expects first.
OVERRIDE = {
    "castle": "A large strong building where kings once lived.",
    "clown": "A funny performer with a painted face.",
    "bonus": "An extra payment or something extra.",
    "complaint": "A statement that you are not happy about something.",
    "alright": "Satisfactory; OK.",
    "auto": "A car.",
    "anxious": "Worried and nervous.",
    "bored": "Not interested; tired of something.",
    "ceo": "The person in charge of a company.",
    "anyway": "In spite of that.",
    "May": "The fifth month of the year.",
    "March": "The third month of the year.",
    "was": "Past form of 'be'.",
    "no": "Not any.",
    "some": "An amount or number of something.",
    "one": "The number 1.",
    "two": "The number 2.",
    "nine": "The number 9.",
    "long": "Measuring a great distance.",
    "short": "Measuring a small distance.",
    "present": "The time that is happening now.",
    "who": "Used to ask which person.",
    "or": "Used to show a choice.",
    "kite": "A toy that flies in the wind on a string.",
    "tiger": "A large wild cat with orange and black stripes.",
    "lion": "A large wild cat that lives in Africa.",
    "shoes": "Things you wear on your feet.",
    "things": "More than one thing.",
    "must": "To have to do something.",
    "ok": "All right; fine.",
    "okay": "All right; fine.",
    "mine": "Belonging to me.",
    "key": "A small metal tool for opening a lock.",
    "hobby": "Something you enjoy doing in your free time.",
    "home": "The place where you live.",
    "pen": "A tool for writing with ink.",
    "shy": "Nervous with other people.",
    "shaker": "A container for shaking things.",
    "drove": "Past form of 'drive'.",
    "broke": "Past form of 'break'.",
    "dressing": "A sauce for salads.",
    "forgotten": "Past form of 'forget'.",
    "grown": "Past form of 'grow'.",
    "grew": "Past form of 'grow'.",
    "sum": "A total amount.",
    "luck": "Good or bad things that happen by chance.",
    "lucky": "Having good things happen by chance.",
    "idea": "A thought or plan.",
    "insider": "A person who is part of a group.",
    "ideal": "Perfect; the best possible.",
    "late": "After the expected or usual time.",
    "lazy": "Not wanting to work.",
    "list": "A series of names or items written down.",
    "live": "To have your home in a place.",
    "join": "To become a part of something.",
    "keep": "To continue to have something.",
    "make": "To create or produce something.",
    "mail": "To send a letter by post.",
    "moved": "Past form of 'move'.",
    "new": "Not old; recently made.",
    "note": "A short written message.",
    "opener": "A tool for opening things.",
    "outside": "The outer side of something.",
    "pardon": "To forgive someone.",
    "pop": "To burst with a short sound.",
    "post": "A strong pole fixed in the ground.",
    "pray": "To speak to God.",
    "put": "To place something somewhere.",
    "place": "A particular area or position.",
    "rain": "Water falling from the clouds.",
    "reader": "A person who reads.",
    "ride": "To travel on a horse or a bike.",
    "role": "The part someone plays.",
    "same": "Exactly alike.",
    "said": "Past form of 'say'.",
    "save": "To keep safe from harm.",
    "saw": "Past form of 'see'.",
    "share": "A part of something that you give or get.",
    "sir": "A polite way to address a man.",
    "so": "Very; to a great degree.",
    "spell": "To say the letters of a word.",
    "stay": "To remain in a place.",
    "stand": "To be on your feet.",
    "still": "Not moving; up to now.",
    "straight": "Without a bend or curve.",
    "strict": "Demanding that rules be obeyed.",
    "subject": "A topic or a school class.",
    "super": "Very good.",
    "survey": "A set of questions asked of many people.",
    "take": "To get or carry something.",
    "team": "A group playing or working together.",
    "test": "An exam to check what you know.",
    "thing": "An object that is not named.",
    "time": "What is measured in hours and days.",
    "too": "Also; more than needed.",
    "truck": "A large vehicle that carries goods.",
    "turkey": "A large bird kept for its meat.",
    "tv": "A machine with a screen that shows programs.",
    "very": "To a high degree.",
    "wake": "To stop sleeping.",
    "wear": "To have clothes on your body.",
    "well": "In a good way.",
    "why": "For what reason.",
    "work": "Something you do as a job or an effort.",
    "worry": "To feel anxious about something.",
    "writer": "A person who writes books or articles.",
    "yes": "Used to agree or say OK.",
    "yet": "Up to now.",
    "mum": "A mother.",
    "mom": "A mother.",
    "mommy": "A mother.",
    "mummy": "A mother.",
    "daddy": "A father.",
    "breaker": "Something that breaks.",
    "gray": "The color between black and white.",
    "younger": "Not as old as another person.",
    "classmate": "A student in the same class.",
    "underline": "To draw a line under a word.",
    "rabbit": "A small animal with long ears.",
    "ribbon": "A long thin strip of cloth.",
    "cloudy": "Covered with clouds.",
    "email": "Messages sent by computer.",
    "interview": "A meeting where someone is asked questions.",
    "hold": "To have something in your hands.",
    "matter": "A problem or a subject.",
    "lot": "A large number or amount.",
    "history": "The study of the past.",
    "holiday": "A day or time off from work or school.",
    "homework": "School work done at home.",
    "horse": "A large animal that people ride.",
    "jewellery": "Rings and necklaces worn for decoration.",
    "jewelry": "Rings and necklaces worn for decoration.",
    "language": "The words people use to communicate.",
    "knee": "The joint in the middle of the leg.",
    "juice": "The liquid from fruit or vegetables.",
    "king": "A man who rules a country.",
    "just": "Only; exactly.",
    "many": "A large number of.",
    "medicine": "Something you take to treat an illness.",
    "mind": "The part of you that thinks.",
    "mouth": "The opening in the face used for eating.",
    "music": "Sounds arranged to be pleasant to hear.",
    "movie": "A story shown on a screen.",
    "name": "The word someone or something is called.",
    "need": "To require something.",
    "not": "Used to make a word mean the opposite.",
    "now": "At the present time.",
    "nurse": "A person who cares for sick people.",
    "off": "Away from a place or not on.",
    "often": "Many times; frequently.",
    "open": "To make something not closed.",
    "other": "Different from the one already mentioned.",
    "past": "The time before now.",
    "people": "Men, women and children.",
    "phone": "A device used to talk to people far away.",
    "telephone": "A device used to talk to people far away.",
    "pig": "A farm animal with a curly tail.",
    "plane": "A vehicle that flies in the air.",
    "airplane": "A vehicle that flies in the air.",
    "pleasure": "A feeling of enjoyment.",
    "pocket": "A small bag sewn into clothes.",
    "pool": "A place filled with water for swimming.",
    "poor": "Having very little money.",
    "practice": "To do something again to get better.",
    "pretty": "Nice to look at.",
    "price": "The amount of money something costs.",
    "program": "A show on TV or radio.",
    "programme": "A show on TV or radio.",
    "radio": "A device that plays music and news.",
    "real": "Existing; not imaginary.",
    "reason": "The cause of something.",
    "red": "The color of blood.",
    "result": "What happens because of something.",
    "rice": "Small white grains cooked as food.",
    "rich": "Having a lot of money.",
    "row": "A line of people or things.",
    "rude": "Not polite.",
    "rule": "An instruction about what you must do.",
    "salad": "Cold vegetables mixed in a bowl.",
    "science": "The study of the natural world.",
    "seat": "A place to sit.",
    "section": "A part of something.",
    "self": "Your own person.",
    "sheep": "A farm animal with thick wool.",
    "sick": "Not well; ill.",
    "side": "A left or right part of something.",
    "sign": "A board with words or a picture.",
    "sing": "To make music with your voice.",
    "sky": "The space above the Earth.",
    "small": "Not big.",
    "smart": "Clever and quick to learn.",
    "snake": "A long animal with no legs.",
    "snow": "White frozen rain that falls in winter.",
    "social": "Connected with meeting other people.",
    "something": "A thing that is not named.",
    "song": "Words and music to sing.",
    "sorry": "Feeling sad about a mistake.",
    "soup": "A hot liquid food.",
    "special": "Better or different from usual.",
    "speech": "A talk given to an audience.",
    "spot": "A small mark or a place.",
    "stage": "A raised floor for performers.",
    "star": "A bright light in the night sky.",
    "start": "To begin.",
    "step": "A movement of the foot.",
    "stone": "A small piece of rock.",
    "stop": "To end a movement.",
    "store": "A place where things are sold.",
    "story": "A tale about real or imaginary events.",
    "strange": "Unusual or unexpected.",
    "street": "A road in a town with buildings.",
    "strong": "Having great power.",
    "student": "A person who studies at a school.",
    "study": "To learn about a subject.",
    "successful": "Having achieved what you wanted.",
    "sugar": "A sweet white food for flavor.",
    "sweet": "Tasting like sugar.",
    "tea": "A hot drink made from leaves.",
    "tooth": "A hard white part in the mouth for biting.",
    "tool": "An object used to do a job.",
    "toy": "An object children play with.",
    "tree": "A tall plant with a trunk and branches.",
    "try": "To attempt to do something.",
    "type": "A kind or sort of something.",
    "use": "To do something with an object.",
    "video": "Moving pictures recorded on a device.",
    "vegetable": "A plant used as food, such as a carrot.",
    "visit": "To go and see a person or place.",
    "wait": "To stay until something happens.",
    "wall": "A side of a room or a building.",
    "want": "To wish to have something.",
    "water": "The clear liquid we drink.",
    "way": "A path or a method.",
    "weather": "Sun, rain, wind and snow.",
    "week": "Seven days.",
    "weekend": "Saturday and Sunday.",
    "welcome": "To greet someone with kindness.",
    "wheel": "A round object that turns.",
    "white": "The color of snow.",
    "wife": "A woman who is married.",
    "window": "An opening in a wall with glass.",
    "wish": "To hope for something.",
    "woman": "An adult female person.",
    "word": "A group of letters with a meaning.",
    "world": "The Earth and all its people.",
    "write": "To put words on paper.",
    "wrong": "Not correct.",
    "yard": "A small area next to a house.",
    "year": "Twelve months.",
    "yellow": "The color of a lemon.",
    "young": "Not old.",
    "about": "Approximately; close to.",
    "address": "The place where a person lives or works.",
    "all": "The whole number or amount of.",
    "am": "A form of the verb 'be' used with 'I'.",
    "August": "The eighth month of the year.",
    "bath": "The act of washing your body in water.",
    "be": "To exist or to have a quality.",
    "bye": "A short way to say goodbye.",
    "cat": "A small furry animal kept as a pet.",
    "circle": "A round shape.",
    "clever": "Quick to learn and understand things.",
    "cream": "The thick, fatty part of milk.",
    "delicious": "Having a very pleasant taste.",
    "dish": "A plate or bowl for food.",
    "each": "Every one of two or more things.",
    "either": "One or the other of two.",
    "example": "A thing that shows what others are like.",
    "excuse": "A reason given to explain a mistake.",
    "ghost": "The spirit of a dead person.",
    "gold": "A shiny yellow metal of great value.",
    "grass": "A green plant that covers lawns and fields.",
    "hair": "The thin strands that grow on the head.",
    "headache": "A pain in the head.",
    "he": "Used for a man or boy.",
    "i": "Used by a speaker to talk about themselves.",
    "it": "Used for a thing or an animal.",
    "is": "A form of the verb 'be' used with he, she or it.",
    "another": "One more; a different one.",
    "any": "One or some, no matter which.",
    "again": "One more time.",
    "board": "A flat piece of wood or other hard material.",
    "band": "A group of musicians.",
    "brain": "The organ in the head used for thinking.",
    "but": "Used to show a difference or contrast.",
    "camp": "A place where people stay in tents.",
    "cop": "A police officer.",
    "cake": "A sweet food made from flour, eggs and sugar.",
    "bear": "A large heavy wild animal with thick fur.",
    "fan": "A machine that moves the air to cool you.",
    "field": "An open area of land for crops or sports.",
    "fire": "The heat and light of something burning.",
    "form": "A shape, or a printed paper to fill in.",
    "hi": "A friendly way to say hello.",
    "job": "The work that a person does for money.",
    "kind": "Friendly and caring toward others.",
    "bank": "A place where people keep their money.",
    "bat": "A flying animal that is active at night.",
    "fine": "Very good; of high quality.",
    "set": "To put something in a place.",
    "run": "To move fast on foot.",
    "green": "The color of grass.",
    "light": "Brightness from the sun or a lamp.",
    "play": "To do something for fun.",
    "kind": "Friendly and caring toward others.",
    "right": "Correct; true.",
    "left": "On the side opposite to the right.",
    "watch": "To look at something for a time.",
    "like": "To enjoy or find pleasant.",
    "can": "To be able to.",
    "may": "To be allowed or possibly to.",
    "will": "Used to talk about the future.",
    "mean": "To have a certain meaning.",
    "match": "A game between two teams or players.",
    "date": "A particular day of the month or year.",
    "rock": "A hard piece of stone.",
    "ring": "A small circle of metal worn on a finger.",
    "bark": "The sound a dog makes.",
    "bear": "A large heavy wild animal with thick fur.",
    "cold": "Having a low temperature.",
    "close": "To shut something.",
    "fair": "Treating people equally and in a just way.",
    "second": "A short unit of time; 1/60 of a minute.",
    "number": "A word or figure used for counting.",
    "tire": "To become in need of rest.",
    "wave": "A moving line of water on the sea.",
    "park": "A public green area with trees and grass.",
    "spring": "The season after winter.",
    "train": "A line of railway cars pulled by an engine.",
    "turn": "To change direction.",
    "book": "A set of printed pages bound together.",
    "left": "On the side opposite to the right.",
}

POS_HINT = (("verb", "v"), ("adjective", "a"), ("noun", "n"), ("adverb", "r"))


def pos_hint(old):
    old = (old or "").lower()
    for prefix, pos in POS_HINT:
        if old.startswith(prefix):
            return pos
    return None


def inflection(key, pos):
    """'came' -> A form of the verb 'come'. (no WordNet sense of its own, only the base word's)"""
    base = wn.morphy(key, pos)
    if not base or base == key:
        return None
    if pos == "n":
        return "More than one %s." % base
    if pos == "v":
        return "A form of the verb '%s'." % base
    if key.endswith("est"):
        return "Superlative form of '%s'." % base
    return "Comparative form of '%s'." % base if key.endswith("er") else "A form of '%s'." % base


def first_meaning(word, old=""):
    raw = word.strip().replace(" ", "_")
    key = raw.lower()
    for candidate in (raw, key if raw == key else None):
        if candidate in OVERRIDE:
            return OVERRIDE[candidate]
    # senses that have the word itself as a lemma (case-sensitive first: "He" is helium, "he" is a pronoun)
    senses = [s for s in wn.synsets(key) if key in [l.name() for l in s.lemmas()]]
    if not senses and raw != key:
        senses = [s for s in wn.synsets(key) if raw in [l.name() for l in s.lemmas()]]
    if not senses:
        senses = [s for s in wn.synsets(key) if key in [l.name().lower() for l in s.lemmas()]
                  and not s.instance_hypernyms()]
    if not senses:
        senses = wn.synsets(key)
        if not senses:
            return None
        pos = pos_hint(old) or senses[0].pos()
        pos = "a" if pos == "s" else pos
        return inflection(key, pos) or shorten(senses[0].definition())
    pos = pos_hint(old)
    if pos:
        senses = [s for s in senses if s.pos() == pos or (pos == "a" and s.pos() == "s")] or senses

    def uses(synset):
        return sum(l.count() for l in synset.lemmas() if l.name().lower() == key)

    best = max(range(len(senses)), key=lambda i: (uses(senses[i]), -i))
    synset = senses[best]
    text = shorten(synset.definition())
    if synset.pos() == "v" and not text.lower().startswith("to "):
        text = "To " + text[:1].lower() + text[1:]
    return text


def needs_description(description):
    """Empty, or a single token ("s8", "verb", "animal", "adjective,feeling"): not a real description."""
    description = (description or "").strip()
    return not description or " " not in description


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--db", default=os.path.join(ROOT, "db", "backend.db"))
    args = parser.parse_args()
    con = sqlite3.connect(args.db)
    rows = con.execute("SELECT id, word, description FROM word_item_data ORDER BY id").fetchall()
    con.close()

    lines, missing, manual = [], [], 0
    for word_id, word, description in rows:
        if not needs_description(description):
            continue
        new = MANUAL.get(word.strip().lower())
        if new:
            manual += 1
        else:
            new = first_meaning(word, description)
        if not new:
            missing.append(word)
            continue
        lines.append("UPDATE `word_item_data` SET `description` = '%s' WHERE `id` = %d" % (new.replace("'", "''"), word_id))

    with io.open(OUT, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("-- Short first-meaning descriptions of the words that had none or a wrong one "
                 "(tools/words/build_word_descriptions.py)\n")
        fh.write("\n".join(lines) + "\n")
    print("rewritten: %d (manual %d, WordNet %d); no description: %d %s" %
          (len(lines), manual, len(lines) - manual, len(missing), missing))
    print("->", OUT)


if __name__ == "__main__":
    main()

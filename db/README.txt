these first 2 api should called once completed Onboarding. And confirm it by 3rd api. But sometimes it is not working properly.
{{baseUrl}}/api/v1/users_preferences/onboarding
{{baseUrl}}/api/v1/users_preferences/second_languages
{{baseUrl}}/api/v1/health_check?secs_from_gmt=10800
{
  "ok": true,
  "subscription_is_active": false,
  "is_language_set": true,
  "languages": [],
  "onboarding_finished": true,
  "subscription_source": null,
  "promo": []
}


- backend_v1_grammar.db
    Grammar logic completed

- after complete all Reading Chat lessons
	23910 xp - I think every post has 10 points,
	20408 words spoken - 
	1259 min speaking

-- DB backup and copy to another files
- backup table name from second db
SELECT name
FROM sqlite_master
WHERE type = 'table'
ORDER BY name;

- Attach db to first db (SQL)
ATTACH DATABASE 'C:\Users\DongDong\Downloads\WORKS\LolaSpeakProj\LolaSpeak\db\backend_v1_grammar_working.db' AS gm;

- add data into main  (SQL)
INSERT INTO main.grammar_cefr_level
SELECT *
FROM gm.grammar_cefr_level;
...

- Detach second db (sql)
DETACH DATABASE gm;


-- Adb to push db files
adb push backend.db /sdcard/Android/data/com.lolaspeak.lolaspeak/files/database/
adb shell ls /sdcard/Android/data/com.lolaspeak.lolaspeak/files/database -la
adb shell chown u0_a0:ext_data_rw /sdcard/Android/data/com.lolaspeak.lolaspeak/files/database/backend.db
adb shell chmod 777 /sdcard/Android/data/com.lolaspeak.lolaspeak/files/database/backend.db


-- Typical available logic
val currentItemIndex = flatNetworkItems.indexOfFirst { item ->
	item.available && /*!item.locked &&*/
		(item.progress == null || !item.progress.completed)
val items = section.items.map { networkItem ->
	val state = when {
		networkItem == currentNetworkItem -> FreeSpeakingProgramItemState.CURRENT
		//networkItem.locked -> FreeSpeakingProgramItemState.LOCKED
		networkItem.available -> FreeSpeakingProgramItemState.NORMAL
		else -> FreeSpeakingProgramItemState.FUTURE
	}
}

-- last chat ai task
"ai_task": "Say a polite goodbye to someone."
"ai_task": "Write a polite goodbye message.",

-- task completed time
"ai_task": "Say thank you politely."


-- Free Speaking(id=231) AI task testing - log_freespeaking_chat_ai_task_test.proxymanlogv2
  "description": "Directions In a City",
- chat 1 (all task never completed) id=706874
    "ai_task": "Tell me a place you want to visit.",
    "ai_task": "Say the name of a place.",
    "ai_task": "Describe the type of place.",
    "ai_task": "Explain your reason for going.",
    "ai_task": "Describe the place's appearance.",
    "ai_task": "Guess the distance to the place.",
    "ai_task": "Say the name of a place.",
    "ai_task": "Describe the type of place.",
    "ai_task": "Explain an activity you'll do.",
    "ai_task": "Guess the walking time.",
    "ai_task": "Say goodbye politely.",
    "ai_task": "Say goodbye politely.",
	
- chat 2 (task completed after 4 message) id=706883
    "ai_task": "Ask for directions to a park.",
    "ai_task": "Ask for a place by name.",
    "ai_task": "Describe the type of place you need.",
    "ai_task": "Name a place you want to visit.",
    "ai_task": "Say thank you politely.",
    "ai_task": "Say goodbye politely.",
    "ai_task": "Politely end a conversation.",
    "ai_task": "Say goodbye politely.",
    "ai_task": "Politely finish this chat.",
    "ai_task": "Politely finish this chat.",
    "ai_task": "Say goodbye politely.",

- chat 2 (all task never completed) id=706900
    "ai_task": "Ask about a famous spot.",
    "ai_task": "Ask about a place nearby.",
    "ai_task": "Describe your reason for visiting.",
    "ai_task": "Talk about a place you like.",
    "ai_task": "Share a place you plan to visit.",
    "ai_task": "Mention something unique about this city.",
    "ai_task": "Describe a favorite activity.",
    "ai_task": "Share something surprising about this city.",
    "ai_task": "Talk about exploring cities.",
    "ai_task": "Compare this city to another.",
    "ai_task": "Say goodbye politely.",


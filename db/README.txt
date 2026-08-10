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
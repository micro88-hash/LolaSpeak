package com.lolaspeak.lolaspeak

import com.lolaspeak.lolaspeak.services.offlinespeech.OfflineHint
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineHintTest {

    @Test
    fun chooseOffersTheOptionsOfTheMessage() {
        val hint = OfflineHint.generate(
            "Welcome! What would you like to order today? We have burgers, fries, and cold drinks!",
            "Choose one food item.",
        )
        assertTrue(hint, hint.contains("I'd like the burgers, please."))
        assertTrue(hint, hint.contains("I'd like the cold drinks, please."))
    }

    @Test
    fun shareUsesTheTopicOfTheTask() {
        val hint = OfflineHint.generate("What's your favorite thing to order at a cafe?", "Share your usual cafe order.")
        assertTrue(hint, hint.contains("My usual cafe order is ..."))
    }

    @Test
    fun suggestAndUnknownTasksStillGiveAHint() {
        assertTrue(OfflineHint.generate("Should we start with an appetizer?", "Suggest an appetizer.").contains("How about an appetizer?"))
        assertTrue(OfflineHint.generate("Hi", "").isNotBlank())
    }
}

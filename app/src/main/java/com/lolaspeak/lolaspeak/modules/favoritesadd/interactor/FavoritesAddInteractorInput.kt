package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor



interface FavoritesAddInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestAdd(): Unit
    fun requestPlay(): Unit
    fun requestRemove(): Unit
    fun requestSpeechFinished(): Unit
    fun requestStop(): Unit
    fun setCurrentWordByTextClick(index: Int): Unit
    fun setCurrentWordIndex(index: Int): Unit
}

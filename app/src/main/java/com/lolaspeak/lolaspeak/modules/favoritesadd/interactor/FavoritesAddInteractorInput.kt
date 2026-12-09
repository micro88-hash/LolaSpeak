package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor

interface FavoritesAddInteractorInput {
    fun initialize()
    fun close()
    fun requestPlay()
    fun requestStop()
    fun requestSpeechFinished()
    fun requestAdd()
    fun requestRemove()
    fun setCurrentWordIndex(index: Int)
    fun setCurrentWordByTextClick(index: Int)
}

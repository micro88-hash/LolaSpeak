package com.lolaspeak.lolaspeak.modules.favoritesadd.router

import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import java.lang.ref.WeakReference

class FavoritesAddRouter(
    private val activity: WeakReference<FavoritesAddActivity>
) : FavoritesAddRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}

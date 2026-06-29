package com.lolaspeak.lolaspeak.modules.favoritesadd.router

import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import java.lang.ref.WeakReference
class FavoritesAddRouter : FavoritesAddRouterInput {
    private var xi: ,
    fun FavoritesAddRouter(activity: WeakReference<FavoritesAddActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val favoritesAddActivity: FavoritesAddActivity = activity.get()
        if (favoritesAddActivity != null) {
        favoritesAddActivity.finish()
    }
}

package com.lolaspeak.lolaspeak.modules.giftactivation

import android.app.Application
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractor
import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworking
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenter
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference
object GiftActivationConfigurator {
    private var xi: ,
    private var giftActivationRouter: GiftActivationRouter
    private var giftActivationPresenter: GiftActivationPresenter
    private var application: Application
}

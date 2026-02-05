package com.dating.ui.start

import com.dating.data.DataManager
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.disposables.CompositeDisposable
import javax.inject.Inject

class SplashModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<SplashNavigator>(dataManager, schedulerProvider, mCompositeDisposable) {

    // Check if user is logged in
    fun isUserLoggedIn(): Boolean {
        // Example: check if access token exists
        return getAccessToken().isNotEmpty()
    }
}

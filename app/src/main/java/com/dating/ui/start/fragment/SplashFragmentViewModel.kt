package com.dating.ui.start.fragment

import com.dating.data.DataManager
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class SplashFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<SplashFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    fun config() {
//        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Config request>>> "
        )
        val disposable: Disposable = getDataManager()
            .config()
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Config response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    response.response.userMediaBaseURL?.let { getDataManager().setMediaUrl(it) }.also {
                        getNavigator()?.navigateToNextScreen()
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.navigateToNextScreen()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }
}

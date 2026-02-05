package com.dating.ui.explore.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.UserListRequest
import com.dating.data.model.login.ProfileRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class ExploreFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<ExploreFragmentNavigator>(
    dataManager, schedulerProvider, mCompositeDisposable
) {
    val isSubcribe =  ObservableField<Int>(0)
    val totalGems = ObservableField<Int>()

    var isDataEmpty = ObservableBoolean(false)
    var isRefreshing = ObservableBoolean(false)
    fun userList() {
        getNavigator()?.showLoading()
        val disposable: Disposable =
            getDataManager()
                .userList(UserListRequest())
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "User List response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.exploreDataFetchSuccessfully(response.response)
                        } else {
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }

    fun profile(profileRequest: ProfileRequest) {
        getNavigator()?.log(
            "Profile request>>> $profileRequest"
        )
        val disposable: Disposable =
            getDataManager().profile(profileRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
//                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "Profile response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            isSubcribe.set(response.response.subscriptionStatus)
                            totalGems.set(response.response.totalGems)
//                            getNavigator()?.showMessage(response.getMessage())
//                        getNavigator()?.navigateToNextScreen()
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }
}
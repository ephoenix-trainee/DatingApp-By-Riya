package com.dating.ui.like.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.login.ProfileRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.CommonUtils.log
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class LikeFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<LikeFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    val videoUrl = ObservableField<String>()
    var isDataEmpty = ObservableBoolean(false)
    var isRefreshing = ObservableBoolean(false)
    var from = ObservableField<String>("")
    val selectedOption = ObservableField<Int>(0)
    val totalGems = ObservableField<Int>()
    val isSubscribe = ObservableField<Int>(0)

    val isLastPosition = ObservableBoolean(false)
    val isFirstPosition = ObservableBoolean(false)

    fun onOptionSelected(option: Int) {
        selectedOption.set(option)
    }

    fun favouriteList() {
        if (!isRefreshing.get())
            getNavigator()?.showLoading()
        val disposable: Disposable =
            getDataManager()
                .favouriteList()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "FavouriteList response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.favouriteListFetchSuccessfully(response.response)
                        } else {
                            getNavigator()?.favouriteListFetchSuccessfully(ArrayList())
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }

    fun likedMeList() {
        getNavigator()?.showLoading()
        val disposable: Disposable =
            getDataManager()
                .likedMeList()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "LikedMe response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.likedMeListFetchSuccessfully(response.response)
                        } else {
                            getNavigator()?.likedMeListFetchSuccessfully(ArrayList())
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
//        getNavigator()?.showLoading()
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
                            totalGems.set(response.response.totalGems)
                            isSubscribe.set(response.response.subscriptionStatus)
                            log("After Update Total Gems: ${totalGems.get()}")
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }

    fun checkCallAvailable(checkCallAvailableRequest: CheckCallAvailableRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "CheckCallAvailable request>>> $checkCallAvailableRequest"
        )
        val disposable: Disposable = getDataManager()
            .checkCallAvailable(checkCallAvailableRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "CheckCallAvailable response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.onIsCallAvailableSuccessfully(checkCallAvailableRequest.videoOwnerId, response.response)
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
}
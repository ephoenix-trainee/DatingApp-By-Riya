package com.dating.ui.setting.blocklist.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.UserBlockRequest
import com.dating.data.model.intro.UserUnBlockRequest
import com.dating.data.model.login.ProfileRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class BlockListFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<BlockListFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var isDataEmpty = ObservableBoolean(false)
    var isRefreshing = ObservableBoolean(false)
    var from = ObservableField<String>("")
    val totalGems = ObservableField<Int>()
//    val selectedOption = ObservableField<Int>(0)
//
//    fun onOptionSelected(option: Int) {
//        selectedOption.set(option)
//    }

    fun blockedUserList() {
        if (!isRefreshing.get())
            getNavigator()?.showLoading()
        val disposable: Disposable =
            getDataManager()
                .blockedUserList()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "BlockedUserList response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.blockedUserListFetchSuccessfully(response.response)
                        } else {
                            getNavigator()?.blockedUserListFetchSuccessfully(ArrayList())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }

    fun userUnBlock(userUnBlockRequest: UserUnBlockRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "UserUnBlock request>>> $userUnBlockRequest"
        )
        val disposable: Disposable =
            getDataManager().userUnBlock(userUnBlockRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "UserUnBlock response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.log("User UnBlocked successfully.")
                            getNavigator()?.userUnBlockSuccess(userUnBlockRequest.userId.toString())
                            getNavigator()?.showMessage(response.getMessage())
                        } else {
                            getNavigator()?.log("Failed to UnBlock User.")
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
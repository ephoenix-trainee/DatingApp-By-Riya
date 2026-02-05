package com.dating.ui.message.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.chat.ChatListRequest
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.CommonUtils.log
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class MessageFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<MessageFragmentNavigator>(
    dataManager, schedulerProvider, mCompositeDisposable
) {
    val userData = ObservableField<UserData>()
    var isDataEmpty = ObservableBoolean(false)
    var isRefreshing = ObservableBoolean(false)
    val selectedOption = ObservableField<Int>(0)
    val totalGems = ObservableField<Int>()
    val isSubscribe = ObservableField<Int>(0)

    fun isUserLoggedIn(): Boolean {
        return getUserId() != null
    }

    fun onOptionSelected(option: Int) {
        selectedOption.set(option)
    }

    fun chatList(chatListRequest: ChatListRequest) {
        if (!isRefreshing.get())
            getNavigator()?.showLoading()
        getNavigator()?.log(
            "Chatlist request>>> $chatListRequest"
        )
        val disposable: Disposable =
            getDataManager()
                .chatList(chatListRequest)
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "Chatlist response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.chatListFetchSuccessfully(response.response)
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

    fun callHistory() {
        if (!isRefreshing.get())
            getNavigator()?.showLoading()
        val disposable: Disposable =
            getDataManager()
                .callHistory()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "callHistory response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.callHistoryListFetchSuccessfully(response.response)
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
                            isSubscribe.set(response.response.subscriptionStatus)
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
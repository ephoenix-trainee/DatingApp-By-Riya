package com.dating.ui.profile.fragment


import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.AddToFavouriteRequest
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.RemoveToFavouriteRequest
import com.dating.data.model.intro.UserBlockRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class ProfileDetailsFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<ProfileDetailsFragmentNavigator>(
    dataManager, schedulerProvider, mCompositeDisposable
) {
    var userData = ObservableField<UserData>()
    var isDataEmpty = ObservableBoolean(true)

    fun profile(profileRequest: ProfileRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Profile request>>>>> $profileRequest"
        )
        val disposable: Disposable =
            getDataManager().profile(profileRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "Profile response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.profileSuccess(response.response)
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


    fun addToFav(addToFavouriteRequest: AddToFavouriteRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "AddToFavourite request>>>>> $addToFavouriteRequest"
        )
        val disposable: Disposable =
            getDataManager().addToFav(addToFavouriteRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "AddToFavourite response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.addToFavouriteSuccess()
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

    fun removeToFav(removeToFavouriteRequest: RemoveToFavouriteRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "RemoveToFavourite request>>>>> $removeToFavouriteRequest"
        )
        val disposable: Disposable =
            getDataManager().removeToFav(removeToFavouriteRequest)
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "RemoveToFavourite response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.removeFromFavouriteSuccess()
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


    fun userBlock(userBlockRequest: UserBlockRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "UserBlock request>>> $userBlockRequest"
        )
        val disposable: Disposable =
            getDataManager().userBlock(userBlockRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "UserBlock response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.log("User Blocked successfully.")
                            getNavigator()?.userBlockSuccess()
                            getNavigator()?.showMessage(response.getMessage())
                        } else {
                            getNavigator()?.log("Failed to Block User.")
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


}
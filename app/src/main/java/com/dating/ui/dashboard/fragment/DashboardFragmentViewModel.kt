package com.dating.ui.dashboard.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.R
import com.google.gson.Gson
import com.dating.data.DataManager
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.UserListRequest
import com.dating.data.model.login.ProfileRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.ui.base.BaseViewModel
import com.dating.utils.AppConstants
import com.dating.utils.CommonUtils.log
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class DashboardFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<DashboardFragmentNavigator>(
    dataManager, schedulerProvider, mCompositeDisposable
) {
    val totalGems = ObservableField<Int>()
    val isSubcribe =  ObservableField<Int>(0)

    var isDataEmpty = ObservableBoolean(false)
    var isRefreshing = ObservableBoolean(false)
    var from = ObservableField<String>("")
    val selectedOption = ObservableField<Int>(0)
    val selectedCountry = ObservableField<CommonKeyValue>()
    val isLastPosition = ObservableBoolean(false)

    val isFirstPosition = ObservableBoolean(false)

    val minAge = ObservableField<Int>(AppConstants.DefaultValues.MIN_AGE)
    val maxAge = ObservableField<Int>(AppConstants.DefaultValues.MAX_AGE)

    fun onOptionSelected(option: Int) {
        selectedOption.set(option)
    }

    fun userList() {
        getNavigator()?.showLoading()
        val userFilerRequest = UserListRequest(
            minAge = minAge.get(), maxAge = maxAge.get(), country = selectedCountry.get()?.text
        )
        getNavigator()?.log(
            "User list request>>> $userFilerRequest"
        )
        val disposable: Disposable =
            getDataManager()
                .userList(userFilerRequest)
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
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
                            getNavigator()?.recommendedDataFetchSuccessfully(response)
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

//    fun userList1() {
//        getNavigator()?.showLoading()
//        val userFilerRequest = UserListRequest1(
//            minAge = minAge.get(), maxAge = maxAge.get(), country = selectedCountry.get()?.text
//        )
//        getNavigator()?.log(
//            "User list request>>> $userFilerRequest"
//        )
//        val disposable: Disposable =
//            getDataManager()
//                .userList1(userFilerRequest)
//                .subscribeOn(schedulerProvider.io())
//                .observeOn(schedulerProvider.ui())
//                .subscribe({ response ->
//                    getNavigator()?.hideLoading()
//                    if (response != null) {
//                        getNavigator()?.log(
//                            "User List response>>> ${
//                                Gson().toJson(
//                                    response.response[0].videoItem
//                                )
//                            }"
//                        )
//                        println( "User List response>>> ${
//                            Gson().toJson(
//                                response
//                            )
//                        }")
//                        if (response.isSuccess()) {
//                            getNavigator()?.recommendedDataFetchSuccessfully(response)
//                        } else {
//                            getNavigator()?.showMessage(response.getMessage())
//                        }
//                    }
//                }, { throwable ->
//                    getNavigator()?.hideLoading()
//                    getNavigator()?.handleError(throwable)
//                })
//        mCompositeDisposable.add(disposable)
//    }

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
                            log("After Update Total Gems: ${totalGems.get()}")
                            isSubcribe.set(response.response.subscriptionStatus)
//                        getNavigator()?.profileSuccess(
//                            response.response
//                        )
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
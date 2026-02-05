package com.dating.ui.dashboard.fragment.slider

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.google.gson.Gson
import com.dating.data.DataManager
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class DashboardSliderFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<DashboardSliderFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    val selectedOption = ObservableField<Int>(1)

    val video = ObservableField<String>("")

    var currentPosition = ObservableField<Int>()
    var toolListSize = ObservableField<Int>()
    val isLastPosition = ObservableBoolean(false)
    val isFirstPosition = ObservableBoolean(false)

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
                        getNavigator()?.onIsCallAvailableSuccessfully(response.response)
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
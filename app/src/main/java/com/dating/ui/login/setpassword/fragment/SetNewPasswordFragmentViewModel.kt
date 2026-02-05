package com.dating.ui.login.setpassword.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.R
import com.dating.data.DataManager
import com.dating.data.model.intro.Photo
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.LoginRequest
import com.dating.data.model.login.SetPasswordRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class SetNewPasswordFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<SetNewPasswordFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var lastEmailId = ObservableField<String>()
    var from = ObservableField<String>("")

    var isPasswordVisible = ObservableBoolean(true)
    var isConfirmPasswordVisible = ObservableBoolean(true)


    fun setPassword(setPasswordRequest: SetPasswordRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Set Password request>>> $setPasswordRequest"
        )
        val disposable: Disposable = getDataManager()
            .setPassword(setPasswordRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Set Password response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.log("Set Password was successful.")
                        getNavigator()?.navigateToNextScreen()
                    }else {
                        getNavigator()?.log("Set Password failed: ${response.getMessage()}")
                    }
                    getNavigator()?.showMessage(response.getMessage())
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }



}
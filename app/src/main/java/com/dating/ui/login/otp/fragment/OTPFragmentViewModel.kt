package com.dating.ui.login.otp.fragment

import com.dating.data.DataManager
import com.dating.data.model.login.MobileOtpVerifyRequest
import com.dating.data.model.login.SignUpVerifyOtpRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class OTPFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<OTPFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {

    fun forgetPasswordVerifyOtp(mobileOtpVerifyRequest: MobileOtpVerifyRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Forget Password request>>> $mobileOtpVerifyRequest"
        )
        val disposable: Disposable = getDataManager()
            .forgetPasswordVerifyOtp(mobileOtpVerifyRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Forget Password response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.forgetPasswordVerifyOtpSuccess(
                            response
                        )
                        getNavigator()?.showMessage(response.getMessage())
//                        getNavigator()?.navigateToNextScreen()
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun signupVerifyOtp(signUpVerifyOtpRequest: SignUpVerifyOtpRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Sign up Verify OTP request>>> $signUpVerifyOtpRequest"
        )
        val disposable: Disposable = getDataManager()
            .signupVerifyOtp(signUpVerifyOtpRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Sign up Verify OTP response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.success == 1) {
                        response.data.let {
                            it.userID?.let {
                                getDataManager().setUserId(it)
                            }
                            it.email?.let {
                                getDataManager().setEmailId(it)
                            }
                        }
                        response.accessToken?.let { getDataManager().setAccessToken(it) }.also {
                            getNavigator()?.navigateToNextScreen()
                        }
                        getNavigator()?.showMessage(response.getMessage())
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
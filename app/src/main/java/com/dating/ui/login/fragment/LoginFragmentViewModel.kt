package com.dating.ui.login.fragment

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.LoginRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.ui.base.BaseViewModel
import com.dating.utils.AppConstants
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class LoginFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<LoginFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var lastEmailId = ObservableField<String>()
    var from = ObservableField<String>("")


    var selectedGender = ObservableField<CommonKeyValue>()
    var selectedDOB = ObservableField<CommonKeyValue>()
    var birthYear = ObservableField<Int>()
    var birthMonth = ObservableField<Int>()
    var birthDay = ObservableField<Int>()
    var birthDate = ObservableField<String>()
    var isPasswordVisible = ObservableBoolean(true)

    val isLoginSelected = ObservableField<Int>(AppConstants.IS_LOGIN_SIGNUP.LOGIN)

    fun onOptionSelected(option: Int) {
        isLoginSelected.set(option)
    }

    fun login(loginRequest: LoginRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Login request>>> $loginRequest"
        )
        val disposable: Disposable = getDataManager()
            .login(loginRequest)//   call api
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Login response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.log("Login was successful.")
                        response.data.let {
                            it.id?.let {
                                getDataManager().setUserId(it)
                            }
                            it.email?.let {
                                getDataManager().setEmailId(it)
                            }

                        }
                        getNavigator()?.loginSuccess(
                            response.data,loginRequest
                        )//got response tells fragment
                    } else {
                        getNavigator()?.log("Login failed: ${response.getMessage()}")
                        getNavigator()?.showMessage(response.getMessage())
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }


    fun signup(signUpRequest: SignUpRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "SignUp request>>> $signUpRequest"
        )
        val disposable: Disposable = getDataManager()
            .signup(signUpRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "SignUp response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.signupSuccess(response.data)
                        response.data?.let {
                            it.id?.let {
                                getDataManager().setUserId(it)
                            }
                        }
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


    fun guestUser() {
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .guestUser()
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "GuestUser response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        response.data.id?.let {
                            getDataManager().setUserId(it)
                        }
                        getNavigator()?.guestUserSuccess(response.data)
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

    fun forgetPassword(forgetPasswordRequest: ForgetPasswordRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Forget Password request>>> $forgetPasswordRequest"
        )
        val disposable: Disposable = getDataManager()
            .forgetPassword(forgetPasswordRequest)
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
                        getNavigator()?.forgetPasswordSuccess(
                            response
//                                .data
                        )
//                        getNavigator()?.navigateToNextScreen()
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
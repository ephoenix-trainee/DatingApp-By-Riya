package com.dating.ui.loginnew.fragment

import android.text.InputType
import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.login.LoginNewRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.ui.base.BaseViewModel
import com.dating.utils.AppConstants
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class LoginNewFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<LoginNewFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {

    // -------------------------
    // OBSERVABLES
    // -------------------------
    val email = ObservableField<String>()
    val password = ObservableField<String>()
    val lastEmailId = ObservableField<String>()
    val selectedGender = ObservableField<CommonKeyValue>()
    val birthYear = ObservableField<Int>()
    val birthMonth = ObservableField<Int>()
    val birthDay = ObservableField<Int>()
    val birthDate = ObservableField<String>()
    val isPasswordVisible = ObservableBoolean(false)
    val isLoginSelected = ObservableField(AppConstants.IS_LOGIN_SIGNUP.LOGIN)
    val passwordInputType = ObservableField(
        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD

    )
    val selectedGenderText = ObservableField<String>("")
   // val isLoginMode = ObservableBoolean(true)



    // -------------------------
    // UI HELPERS
    // -------------------------

//    val loginVisible = ObservableBoolean(isLoginSelected.get() == AppConstants.IS_LOGIN_SIGNUP.LOGIN)
//    val signUpVisible = ObservableBoolean(isLoginSelected.get() == AppConstants.IS_LOGIN_SIGNUP.SIGNUP)

//    fun onOptionSelected(option: Int) {
//        isLoginMode.set(option == AppConstants.IS_LOGIN_SIGNUP.LOGIN)
//    }



    fun isPasswordVisibleForBinding(): Boolean = isPasswordVisible.get()

    fun fetchGenderList(): List<CommonKeyValue> = getDataManager().getGenderList()
    fun togglePasswordVisibility() {
        isPasswordVisible.set(!isPasswordVisible.get())
        passwordInputType.set(
            if (isPasswordVisible.get())
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            else
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        )
    }



    // -------------------------
    // LOGIN
    // -------------------------
    fun loginNew(loginNewRequest: LoginNewRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log("LoginNew request >>> $loginNewRequest")

        val disposable: Disposable = getDataManager()
            .loginNew(loginNewRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log("LoginNew response >>> ${Gson().toJson(response)}")
                    if (response.isSuccess()) {
                        response.data?.let { user ->
                            user.id?.let { getDataManager().setUserId(it) }
                            user.email?.let { getDataManager().setEmailId(it) }
                            user.accessToken?.let { getDataManager().setAccessToken(it) }
                        }
                        getNavigator()?.loginSuccess(response.data, loginNewRequest)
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

    // -------------------------
    // SIGN UP
    // -------------------------
    fun signup(signUpRequest: SignUpRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log("Signup request >>> $signUpRequest")

        val disposable: Disposable = getDataManager()
            .signup(signUpRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log("Signup response >>> ${Gson().toJson(response)}")
                    if (response.isSuccess()) {
                        response.data?.id?.let { getDataManager().setUserId(it) }
                        getNavigator()?.signupSuccess(response.data)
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
//    fun toggleLoginMode() {
//        isLoginMode.set(!isLoginMode.get())
//    }


    // -------------------------
    // FORGET PASSWORD
    // -------------------------
    fun forgetPassword(request: ForgetPasswordRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log("Forget password request >>> $request")

        val disposable: Disposable = getDataManager()
            .forgetPassword(request)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log("Forget password response >>> ${Gson().toJson(response)}")
                    if (response.isSuccess()) {
                        getNavigator()?.forgetPasswordSuccess(response)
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

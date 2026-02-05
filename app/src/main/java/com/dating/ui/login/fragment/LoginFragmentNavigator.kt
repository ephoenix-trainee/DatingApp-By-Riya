package com.dating.ui.login.fragment

import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.LoginRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.login.response.LoginResponse
import com.dating.ui.base.BaseNavigator

interface LoginFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()
    fun navigateToOtpScreen()
    fun loginSuccess(data: UserData, loginRequest: LoginRequest)
    fun forgetPasswordSuccess(data: ForgetPasswordResponseData)
    fun signupSuccess(data: UserData)
    fun guestUserSuccess(response: UserData)
}


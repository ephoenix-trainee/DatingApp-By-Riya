package com.dating.ui.loginnew.fragment

import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.LoginNewRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData

import com.dating.ui.base.BaseNavigator

interface LoginNewFragmentNavigator : BaseNavigator {
    fun loginSuccess(data: UserData?, loginRequest: LoginNewRequest?)
    fun signupSuccess(data: UserData?)
    fun guestUserSuccess(response: UserData)  // Optional if not already in BaseNavigator
    fun navigateToNextScreen()
    fun navigateToOtpScreen()
    fun forgetPasswordSuccess(data: ForgetPasswordResponseData?)
}

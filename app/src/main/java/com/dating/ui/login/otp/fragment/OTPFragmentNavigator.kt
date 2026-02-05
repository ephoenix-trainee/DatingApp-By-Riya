package com.dating.ui.login.otp.fragment

import com.dating.data.model.login.otp.VerifyOtpResponseData
import com.dating.ui.base.BaseNavigator

interface OTPFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()
    fun forgetPasswordVerifyOtpSuccess(data: VerifyOtpResponseData)


}


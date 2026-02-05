package com.dating.ui.login.setpassword.fragment

import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.login.response.LoginResponseData
import com.dating.ui.base.BaseNavigator

interface SetNewPasswordFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()

}


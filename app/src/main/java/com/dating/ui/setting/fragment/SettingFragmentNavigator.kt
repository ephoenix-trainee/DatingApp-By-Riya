package com.dating.ui.setting.fragment

import com.dating.data.model.intro.response.UserSettingResponseData
import com.dating.data.model.login.response.StaticPages
import com.dating.ui.base.BaseNavigator

interface SettingFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()
    fun accountDeleteSuccess()
    fun userSettingSuccessfully(response: UserSettingResponseData)


}


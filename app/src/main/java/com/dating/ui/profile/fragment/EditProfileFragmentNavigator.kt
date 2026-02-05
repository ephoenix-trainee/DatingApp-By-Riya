package com.dating.ui.profile.fragment

import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface EditProfileFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()
    fun profileUpdateSuccess(userData: UserData)
    fun imageDeleteSuccess()
    fun profileSuccess(data: UserData)


}


package com.dating.ui.profile.fragment

import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface ProfileDetailsFragmentNavigator :
    BaseNavigator {
    fun profileSuccess(userData: UserData)
    fun addToFavouriteSuccess()
    fun removeFromFavouriteSuccess()
    fun userBlockSuccess()
    fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    )
}


package com.dating.ui.like.fragment

import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface LikeFragmentNavigator :
    BaseNavigator {
    fun favouriteListFetchSuccessfully(dataList: List<UserData>?)
    fun likedMeListFetchSuccessfully(dataList: List<UserData>?)
    fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    )

}


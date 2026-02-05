package com.dating.ui.setting.blocklist.fragment

import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface BlockListFragmentNavigator :
    BaseNavigator {
    fun blockedUserListFetchSuccessfully(dataList: List<UserData>?)
    fun userUnBlockSuccess(userId: String)

}


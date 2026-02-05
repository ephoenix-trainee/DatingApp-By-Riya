package com.dating.ui.videocallchatscreen.fragment

import com.dating.data.model.intro.response.CreateVideoHistoryResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface VideoCallChatScreenFragmentNavigator :
    BaseNavigator {
    fun profileSuccess(userData: UserData)
    fun videoCreateHistorySuccessfully(response: CreateVideoHistoryResponseData)


}


package com.dating.ui.videocallchatscreen.fragment

import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface VoiceCallScreenFragmentNavigator :
    BaseNavigator {
    fun profileSuccess(userData: UserData)


}


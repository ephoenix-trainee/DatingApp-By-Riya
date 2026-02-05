package com.dating.ui.dashboard.fragment.slider

import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.ui.base.BaseNavigator


interface DashboardSliderFragmentNavigator :
    BaseNavigator {
    fun onIsCallAvailableSuccessfully(
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    )

}
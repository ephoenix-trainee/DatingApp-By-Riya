package com.dating.ui.dashboard.fragment

import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.intro.response.UserListResponse
import com.dating.ui.base.BaseNavigator

interface DashboardFragmentNavigator :
    BaseNavigator {
    fun recommendedDataFetchSuccessfully(response: UserListResponse)
    fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    )

}


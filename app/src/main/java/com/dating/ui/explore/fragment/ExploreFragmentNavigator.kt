package com.dating.ui.explore.fragment

import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface ExploreFragmentNavigator :
    BaseNavigator {
    fun exploreDataFetchSuccessfully(dataList: List<UserData>)

}


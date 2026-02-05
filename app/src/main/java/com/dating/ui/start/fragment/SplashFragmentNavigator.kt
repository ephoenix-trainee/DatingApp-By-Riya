package com.dating.ui.start.fragment

import com.dating.data.model.lookup.application.AppVersion
import com.dating.ui.base.BaseNavigator

interface SplashFragmentNavigator :
    BaseNavigator {
    fun displayAppUpdateDialog(androidAppVersion: AppVersion)
    fun navigateToNextScreen()
}
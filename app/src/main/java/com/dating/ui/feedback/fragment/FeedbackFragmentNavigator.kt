package com.dating.ui.feedback.fragment

import com.dating.ui.base.BaseNavigator

interface FeedbackFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()
    fun clearFields()


}


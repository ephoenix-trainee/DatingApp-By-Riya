package com.dating.ui.base

import androidx.annotation.StringRes
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.lookup.DropdownResponseData

interface BaseNavigator {
    fun handleError(throwable: Throwable?)
    fun showLoading()
    fun hideLoading()
    fun onBack()
    fun isNetworkConnected(): Boolean
    fun showMessage(message: String?)
    fun showCenterMessage(message: String?)
    fun log(message: String?)
    fun showMessage(@StringRes messageId: Int)
    fun showAlert(message: String?)
    fun showComingSoon()
    fun dropdownFetchSuccess(dropdownResponseData: DropdownResponseData)
    fun logout()
    fun refreshApp()
    fun languageUpdated(language: String)
    fun onImageUploadSuccess(imageUrl: String?)
    fun userInfoFetchSuccess(user: UserData?)
    fun activityTypesFetchSuccessfully(list: List<ActivityTypes>)
    fun logoutSuccess()
    fun sendHiMessageSuccess(sendMessageResponseData: SendMessageResponseData, userData: UserData?)
}

package com.dating.ui.message.fragment

import com.dating.data.model.chat.call.CallHistoryItem
import com.dating.data.model.chat.response.ChatListItem
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseNavigator

interface MessageFragmentNavigator :
    BaseNavigator {
    fun chatListFetchSuccessfully(dataList: List<ChatListItem>?)
    fun callHistoryListFetchSuccessfully(dataList: List<CallHistoryItem>?)
    fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    )
}


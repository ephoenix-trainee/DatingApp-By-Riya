package com.dating.ui.message.chatdetails.fragment


import com.dating.data.model.chat.response.ChatListItem
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.ui.base.BaseNavigator

interface ChatDetailsFragmentNavigator :
    BaseNavigator {
    fun chatListDetailsFetchSuccessfully(chatList: List<ChatListItem>?)

}


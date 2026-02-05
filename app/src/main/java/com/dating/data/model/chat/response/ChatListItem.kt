package com.dating.data.model.chat.response


import com.dating.data.local.db.AppDatabase
import com.dating.utils.CommonUtils.log
import com.dating.utils.DateTimeUtils
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ChatListItem(
    @SerializedName("id")
    var id: Int? = null,

    @SerializedName("channel_id")
    var channelId: String? = "",

    @SerializedName("from_id")
    var fromId: Int? = null,

    @SerializedName("to_id")
    var toId: Int? = null,

    @SerializedName("message")
    var message: String? = "",

    @SerializedName("message_type")
    var messageType: String? = "",

    @SerializedName("is_read")
    var isRead: Int? = null,

    @SerializedName("totalUnreadMessages")
    var totalUnreadMessages: Int? = 0,

    @SerializedName("created_at")
    var createdAt: String? = "",

    @SerializedName("updated_at")
    var updatedAt: String? = "",

    @SerializedName("deleted_at")
    var deletedAt: String? = "",

    @SerializedName("get_from_user")
    var getFromUser: ChatListUser? = null,

    @SerializedName("get_to_user")
    var getToUser: ChatListUser? = null,

    ) : Serializable {
    fun getDate() = createdAt?.let {
        DateTimeUtils.getPostDate(
            it
        )
    }

    fun messageUser() =
        if (getToUser?.id != AppDatabase.db.userDao().getById()?.id) getToUser else getFromUser

        fun isLoggedInUser() = fromId == AppDatabase.db.userDao().getById()?.id
//    fun isLoggedInUser(): Boolean {
//        val currentUserId = AppDatabase.db.userDao().getById()?.id
//        log("isLoggedInUser: fromId=$fromId, currentUserId=$currentUserId")
//        val user = AppDatabase.db.userDao().getById()
//        log("Stored User Data: id=${user?.id}, name=${user?.name}, email=${user?.email}")
//        return fromId == currentUserId
//    }
}

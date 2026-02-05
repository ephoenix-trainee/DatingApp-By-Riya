package com.dating.data.model.chat.response

import com.dating.data.model.intro.response.UserData
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class SendMessageResponseData {
    @SerializedName("id")
    var id: Int? = 0

    @SerializedName("channel_id")
    var channelId: String? = ""

    @SerializedName("from_id")
    var fromId: Int? = 0

    @SerializedName("to_id")
    var toId: Int? = 0

    @SerializedName("message")
    var message: String? = ""

    @SerializedName("message_type")
    var messageType: String? = ""

    @SerializedName("is_read")
    var isRead: Int? = null

    @SerializedName("created_at")
    var createdAt: String? = null

    @SerializedName("updated_at")
    var updatedAt: String? = null

    @SerializedName("deleted_at")
    var deletedAt: String? = null

     @SerializedName("get_from_user")
     var getFromUser: UserData? = null

}


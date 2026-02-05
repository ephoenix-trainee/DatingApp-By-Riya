package com.dating.data.model

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


open class BaseResponse {

//    @SerializedName("code")
//    @Expose
//    private var code: Int = 0

    @SerializedName("status")
    @Expose
    private var status: Boolean = false

    @SerializedName("message")
    @Expose
    private var message: String = ""
//
//    @SerializedName("data")
//    @Expose
//    var data: Any? = null

    open fun isSuccess(): Boolean {
//        return (status != 0 && status != 404 && status != 400 && status != 500)
//        return (code == 200 || code == 201 || code == 202 || code == 302) && status
        return status
    }

    open fun getMessage(): String {
        return message
    }

    open fun setMessage(message: String) {
        this.message = message
    }

//    open fun getStatus(): Int {
//        return code
//    }
//
//    open fun setStatus(status: Int) {
//        this.code = status
//    }
}
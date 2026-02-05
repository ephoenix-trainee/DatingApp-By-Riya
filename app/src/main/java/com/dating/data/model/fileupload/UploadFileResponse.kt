package com.dating.data.model.fileupload

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class UploadFileResponse : BaseResponse() {
    @SerializedName("data")
    var data: UploadFileResponseData = UploadFileResponseData()
}
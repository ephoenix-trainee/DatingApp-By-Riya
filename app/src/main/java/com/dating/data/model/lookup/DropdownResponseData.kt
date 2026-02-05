package com.dating.data.model.lookup

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class DropdownResponseData : BaseResponse() {
    @SerializedName("jamatList")
    var jamatList: List<CommonKeyValue> = ArrayList()

    @SerializedName("surnameList")
    var surnameList: List<CommonKeyValue> = ArrayList()

    @SerializedName("bloodgroupList")
    var bloodgroupList: List<CommonKeyValue> = ArrayList()

    @SerializedName("filetypeList")
    var filetypeList: List<CommonKeyValue> = ArrayList()

    @SerializedName("genderList")
    var genderList: List<CommonKeyValue> = ArrayList()

    @SerializedName("maritialstatusList")
    var maritialstatusList: List<CommonKeyValue> = ArrayList()

    @SerializedName("relationtypeList")
    var relationtypeList: List<CommonKeyValue> = ArrayList()

    @SerializedName("homeTypeList")
    var homeTypeList: List<CommonKeyValue> = ArrayList()

    @SerializedName("occupationTypesList")
    var occupationTypesList: List<CommonKeyValue> = ArrayList()

    @SerializedName("educationTypeList")
    var educationTypeList: List<CommonKeyValue> = ArrayList()

    @SerializedName("cityList")
    var cityList: List<CommonKeyValue> = ArrayList()
}
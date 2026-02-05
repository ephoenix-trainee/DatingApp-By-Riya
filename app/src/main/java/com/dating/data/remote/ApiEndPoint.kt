package com.dating.data.remote

import com.dating.BuildConfig

object ApiEndPoint {

//    const val PRIVACY_URL: String = BuildConfig.DOMAIN + ".eco/privacy-policy"
//    const val TNC_URL: String = BuildConfig.DOMAIN + ".eco/terms-of-service"
//    const val ABOUT_URL: String = BuildConfig.DOMAIN + ".eco/#about"

    /*
     * USER
     */
    private const val BASE_URL_API: String =
        BuildConfig.DOMAIN + BuildConfig.DOMAIN_SUFFIX
    private const val BASE_URL_DROP_DOWN: String = BASE_URL_API + "dropdown/"
    private const val BASE_URL_DISTRICT: String = BASE_URL_API + "DistrictMaster/"
    const val ENDPOINT_GET_ALL_DISTRICT = BASE_URL_DISTRICT + "Select"

    private const val BASE_URL_BLOCK: String = BASE_URL_API + "BlockMaster/"
    const val ENDPOINT_GET_BLOCK_BY_DISTRICT_ID = BASE_URL_BLOCK + "SelectDistrictID"

    private const val BASE_URL_CLUSTER: String = BASE_URL_API + "ClusterMaster/"
    const val ENDPOINT_GET_CLUSTER = BASE_URL_CLUSTER + "Select"

    //DATING APP BASE URL
    private const val BASE_URL_DATING_APP: String = BASE_URL_API

    const val ENDPOINT_CONFIG = BASE_URL_DATING_APP + "config"
    const val ENDPOINT_LOGIN_NEW = BASE_URL_DATING_APP + "signin"
    const val ENDPOINT_SIGN_UP_NEW = BASE_URL_DATING_APP + "signup"   // new modern signup


    const val ENDPOINT_LOGIN = BASE_URL_DATING_APP + "signin"
    const val GUEST_LOGIN = BASE_URL_DATING_APP + "guest-user"
    const val ENDPOINT_SIGNUP = BASE_URL_DATING_APP + "signup"
    const val ENDPOINT_SIGNUP_VERIFY_OTP = BASE_URL_DATING_APP + "signup-verify-otp"

    const val ENDPOINT_FORGET_PASSWORD = BASE_URL_DATING_APP + "forgot-password"
    const val ENDPOINT_FORGET_PASSWORD_VERIFY_OTP =
        BASE_URL_DATING_APP + "forgot-password-verify-otp"
    const val ENDPOINT_SET_PASSWORD = BASE_URL_DATING_APP + "set-password"

    const val ENDPOINT_USER_LIST = BASE_URL_DATING_APP + "users"
    const val ENDPOINT_PROFILE = BASE_URL_DATING_APP + "profile"
    const val ENDPOINT_PROFILE_UPDATE = BASE_URL_DATING_APP + "profile"

    const val ENDPOINT_CHAT_LIST = BASE_URL_DATING_APP + "chatList"
    const val ENDPOINT_CREATE_VIDEO_HISTORY = BASE_URL_DATING_APP + "create-video-history"
    const val ENDPOINT_CALL_HISTORY_LIST = BASE_URL_DATING_APP + "video-history"
    const val ENDPOINT_CHECK_CALL_AVAILABLE = BASE_URL_DATING_APP + "check-call-avilable"
    const val ENDPOINT_FAVOURITE_LIST = BASE_URL_DATING_APP + "my-favourites"
    const val ENDPOINT_LIKED_ME_LIST = BASE_URL_DATING_APP + "who-likes-me"
    const val ENDPOINT_PRODUCT_LIST = BASE_URL_DATING_APP + "products"

    const val ENDPOINT_ADD_TO_FAV = BASE_URL_DATING_APP + "add-to-favourite"
    const val ENDPOINT_REMOVE_TO_FAV = BASE_URL_DATING_APP + "remove-to-favourite"

    const val ENDPOINT_SEND_MESSAGE = BASE_URL_DATING_APP + "sendMessage"
    const val ENDPOINT_UPLOAD_FILE = BASE_URL_DATING_APP + "sendMessage"
    const val ENDPOINT_UPLOAD_IMAGE = BASE_URL_DATING_APP + "user-media"

    const val ENDPOINT_READ_MESSAGE = BASE_URL_DATING_APP + "read/message"


    const val ENDPOINT_FEEDBACK = BASE_URL_DATING_APP + "feedback"
    const val ENDPOINT_DELETE_IMAGE = BASE_URL_DATING_APP + "user-media-delete"
    const val ENDPOINT_DELETE_ACCOUNT = BASE_URL_DATING_APP + "delete-account"

    const val ENDPOINT_USER_BLOCK = BASE_URL_DATING_APP + "userBlock"
    const val ENDPOINT_USER_UNBLOCK = BASE_URL_DATING_APP + "userUnblock"
    const val ENDPOINT_BLOCKED_USER_LIST = BASE_URL_DATING_APP + "blockedUserList"

    const val ENDPOINT_USER_SETTING = BASE_URL_DATING_APP + "userSetting"
    const val ENDPOINT_USER_SETTING_SAVE = BASE_URL_DATING_APP + "userSettingSave"

    const val ENDPOINT_TRANSACTION_LIST = BASE_URL_DATING_APP + "transction-list"
    const val ENDPOINT_TRANSACTION_CREATE = BASE_URL_DATING_APP + "transction-create"

    const val ENDPOINT_TRANSACTION_VERIFY = BASE_URL_DATING_APP + "verify-transaction"


}

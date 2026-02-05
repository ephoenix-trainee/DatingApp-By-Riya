package com.dating.utils

import androidx.annotation.StringDef
import com.dating.BuildConfig

object AppConstants {

    internal const val DB_NAME = "ksia.db"
    internal const val PREF_NAME = "ksia_pref"
    const val SMS_RECEIVE_ACTION = "com.ksia.smsreceive"
    var headerUID = "0"
    const val webURL = "https://ksia.quasaroot.com/member/card?uid="
    const val DEVICE_TYPE_ANDROID: String = "android"
    const val DEVICE_TYPE_ANDROID_INT: Int = 2
    var LOCAL_APP_VERSION: String =
        BuildConfig.VERSION_CODE.toString().replaceFirst("-.*".toRegex(), "")
    // Package name
    const val PACKAGE_NAME = "livevideocall.girlvideochat.singlevideocallapp"

    annotation class APP_ENVIRONMENT {
        companion object {
            const val TEST = "TEST"
            const val DEV = "DEV"
            const val PRODUCTION = "PRODUCTION"
        }
    }

    annotation class LOCATION_UPDATE {
        companion object {
            const val UPDATE_INTERVAL_IN_MILLISECONDS: Long = 100000000
            const val FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS: Long = 5000
        }
    }

    annotation class EXTRAS {
        companion object {
            const val SCHOOL_DETAILS = "SchoolDetails"
            const val SURVEY_DATA = "SURVEY_DATA"
            const val USER_DATA = "USER_DATA"
            const val QUESTION_OPTION_DATA = "QUESTION_OPTION_DATA"
            const val DEPENDENT_COUNT = "DEPENDENT_COUNT"
            const val PHONE_NUMBER = "PHONE_NUMBER"
            const val ID = "ID"
            const val OTP_TOKEN = "OTP_TOKEN"
            const val IMAGE_URL = "IMAGE_URL"
            const val IMAGE_URL_LIST = "IMAGE_URL_LIST"
            const val POSITION = "POSITION"
            const val TOOL_LIST_SIZE = "TOOL_LIST_SIZE"
            const val TITLE = "TITLE"
            const val IS_PERSONAL_INFO_COMPLETED = "is_personal_info_completed"
            const val LAST_NAME = "LAST_NAME"
            const val MIDDLE_NAME = "MIDDLE_NAME"
            const val TOTAL_GEMS = "TOTAL_GEMS"
            const val IS_SUBSCRIBE = "IS_SUBSCRIBE"

            const val FROM = "from"
            const val ADDRESS = "address"
            const val LATITUDE = "latitude"
            const val LONGITUDE = "longitude"
            const val SCHOOL_ID = "school_id"
            const val EMAIL_ID = "email_id"
            const val IS_GUEST = "is_guest"
            const val USER_ID = "user_id"
            const val VIDEO_URL = "video_url"
            const val TO_ID = "to_id"
            const val TO_USER_NAME = "to_user_name"
            const val TO_PROFILE_PIC = "to_profile_pic"
            const val CAN_SEND_MESSAGE = "can_send_message"
            const val IS_SIGNUP = "is_signup"
            const val ACCESS_TOKEN = "access_token"
            const val PROFILE_RESPONSE = "profile_response"
        }
    }

    annotation class KEYS {
        companion object {
            const val routePath = "routePath"
            const val All = "All"
            const val ALL = "ALL"
            const val POPULAR = "POPULAR"
            const val User = "User"
            const val Closed = "Closed"
            const val UnFollow = "UnFollow"
            const val Requested = "Requested"
            const val Request = "Request"
            const val Follow = "Follow"
            const val Reject = "Reject"
            const val PM = "PM"
            const val AM = "AM"
            const val FORGOT_PASSWORD = "FORGOT_PASSWORD"
            const val SIGN_UP = "SIGN_UP"
        }
    }

    annotation class PARAMS {
        companion object {
            const val postId = "postId"
            const val relatedId = "relatedId"
        }
    }

    enum class GENDER(val type: String) {
        FEMALE("female"), MALE("male"), OTHER("other")
    }
//    annotation class GENDER {
//        companion object {
//            const val OTHER = "other"
//            const val MALE = "male"
//            const val FEMALE = "female"
//        }
//    }


    enum class DURATION(val type: String) {
        WEEKLY("7 days"), MONTHLY("Month"), YEARLY("Year")
    }

    enum class ACTIVE_PAST(val type: String) {
        ACTIVE("Active"),

        //        UPCOMING("Upcoming"),
        PAST("Past")
    }

    annotation class CREATE {
        companion object {
            const val COMMUNITY_CODE = "Community_code"
        }
    }

    annotation class USER_ROLE {
        companion object {
            const val GlobalCommunityAdmin = "GlobalCommunityAdmin"
        }
    }

    annotation class VERSIONS_UPDATE {
        companion object {
            const val NOTREQUIRED = 0
            const val ALREADY_UPDATED = 1
            const val MAJOR = 2
            const val MINOR = 3
        }
    }

    annotation class FROM {
        companion object {
            const val GENDER = "GENDER"
            const val COUNTRY = "COUNTRY"
            const val BLOCK = "BLOCK"
            const val CATEGORY = "CATEGORY"
            const val LANGUAGE = "LANGUAGE"
            const val FAVOURITE = 0
            const val LIKEDME = 1
            const val MESSAGE = 0
            const val CALL_HISTORY = 1
            const val BIRTH_DATE = "BIRTH_DATE"
            const val SURVEY_DATE = "SURVEY_DATE"

        }
    }

    annotation class IS_FROM {
        companion object {
            const val ACTIVITY = 4
        }
    }

    annotation class IS_LOGIN_SIGNUP {
        companion object {
            const val LOGIN = 0
            const val SIGNUP = 1
        }
    }
    annotation class SIGNUP_TYPE {
        companion object {
            const val GOOGLE = "google"
        }
    }

    annotation class DefaultValues {
        companion object {
            const val MIN_AGE = 18
            const val MAX_AGE = 60
        }
    }


    interface apiTimeout {
        companion object {
            const val Timeout = 60L
        }
    }

    annotation class IDNAME_VIEW_TYPE {
        companion object {
            const val DEFAULT = 0
            const val SETTINGS = 1
        }
    }

    annotation class StatusCodes {
        companion object {
            var SUCCESS = 200
            var CREATED = 201
            var ACCEPTED = 202
            var NO_CONTENT = 204
            var BAD_REQUEST = 400
            var AUTHORIZATION_FAILED = 401
            var FORBIDDEN = 403
            var NOT_FOUND = 404
            var METHOD_NOT_ALLOWED = 405
            var NOT_ACCEPTED = 406
            var PROXY_AUTHENTICATION_REQUIRED = 407
            var CONFLICT = 409
            var PREECONDITION_FAILED = 412
            var UNSUPPORDER_EDIA_TYPE = 415
            var INTERNAL_SERVER_ERROR = 500
            var NOT_IMPLEMENTED = 501
            var LOCAL_ERROR = 0
        }
    }

    interface htmlPageSlug {
        companion object {
            const val htmlType = "htmlType"
        }
    }

    interface apiHeader {
        companion object
    }

    interface apiUsers {
        companion object
    }

    interface apiComman {
        companion object
    }

    const val SERVER_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss"
    const val DATE_FORMAT_DD_MM_YY = "dd/MM/yyyy"
    const val DATE_FORMAT_MMM_YY = "MMM-yyyy"
    const val DATE_FORMAT_DD_MM_YY_DASHED = "dd-MM-yyyy"

    @StringDef(
        SERVER_DATE_FORMAT, DATE_FORMAT_DD_MM_YY, DATE_FORMAT_MMM_YY, DATE_FORMAT_DD_MM_YY_DASHED
    )
    @Retention(AnnotationRetention.SOURCE)
    annotation class DateFormat

}
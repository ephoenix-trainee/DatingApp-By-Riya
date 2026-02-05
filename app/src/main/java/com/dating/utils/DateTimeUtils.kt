package com.dating.utils

import android.os.Build
import android.text.TextUtils
import android.text.format.DateUtils
import android.util.Log
import androidx.annotation.RequiresApi
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.Period
import java.time.ZoneId
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit
import kotlin.math.abs

object DateTimeUtils {
    var ddMMMMyyyy: String = "dd MMMM yyyy"
    var EEEddMMMyyyy: String = "EEE dd MMM yyyy"
    var yyyyMMdd: String = "yyyy-MM-dd"
    var yyyyMMddHHmmss: String = "yyyy-MM-dd HH:mm:ss"
    var hhmma: String = "hh:mm a"
    var HHmm: String = "HH:mm"
    var date12Format = SimpleDateFormat("hh:mm a", Locale.US)
    var date24Format = SimpleDateFormat("HH:mm", Locale.US)
    var dateFormatDD = SimpleDateFormat("dd", Locale.US)
    var dateFormatMM = SimpleDateFormat("MM", Locale.US)
    var dateFormatYYYY = SimpleDateFormat("yyyy", Locale.US)
    var dateFormatMMMYY = SimpleDateFormat("MMM-yy", Locale.US)
    var dateFormatMMMMYY = SimpleDateFormat("MMMM-yy", Locale.US)
    var dateFormatE = SimpleDateFormat("E", Locale.US)
    var dateFormatDMMM = SimpleDateFormat("d-MMM", Locale.US)
    var dateFormatD_MMM = SimpleDateFormat("d.MMM", Locale.US)
    var dateFormatD_MMM_YYYY = SimpleDateFormat("d.MMM.yyyy", Locale.US)
    var dateFormatYYYYMMDD: DateFormat = SimpleDateFormat("yyyy MM dd", Locale.US)
    var dateFormatYYYYMMDDHHMMSS: DateFormat = SimpleDateFormat("yyyy MM dd hh:mm:ss", Locale.US)
    var dateFormatYYYY_MM_DD: DateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    var dateFormatYYYYMMDD_HH_MM_A: DateFormat =
        SimpleDateFormat("yyyy MM dd hh:mm a", Locale.US)
    var dateFormatDDMMMYYYY_HHMM: DateFormat =
        SimpleDateFormat("dd MMM, yyyy HH:mm", Locale.US)
    var dateFormatDDMMMYYYY: DateFormat =
        SimpleDateFormat("dd MMM, yyyy", Locale.US)
    var dateFormatDDMMMMYYYY: DateFormat = SimpleDateFormat("dd MMMM, yyyy", Locale.US)
    var dateFormatMMMDD: DateFormat = SimpleDateFormat("MMM dd", Locale.US)
    var dateFormatDDMMMMYYYYhhmma: DateFormat = SimpleDateFormat("dd MMMM, yyyy hh:mm a", Locale.US)
    var dateFormatMMMDDYYYY: DateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.US)
    var dateFormatServer_YYYY_MM_DD_T_HHMMSS: DateFormat =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)
    var dateFormatServer_YYYY_MM_DD_T: DateFormat =
        SimpleDateFormat("yyyy-MM-dd'T'", Locale.US)
    var dateFormatServer_YYYY_MM_DD: DateFormat =
        SimpleDateFormat("yyyy-MM-dd", Locale.US)
    var dateFormatServer_DD_MM_yyyy: DateFormat =
        SimpleDateFormat("dd.MMM yyyy", Locale.US)
    var dateFormatServer_YYYY_MM_DD_T_HHMMSSZ: DateFormat =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US)
    var dateFormatMMM_DD_YYYY_HH_MM: DateFormat =
        SimpleDateFormat("MMM, dd yyyy 'at' HH:mm a", Locale.US)
    var dateFormatYYYY_MM_DD_HH_MM: DateFormat =
        SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.US)
    var dateFormatTODAYYESTERDAY_AT_HH_MM: DateFormat =
        SimpleDateFormat(" 'at' HH:mm", Locale.US)
    var dateFormat_DD_MM_YYYY_HH_MM: DateFormat =
        SimpleDateFormat("dd MM yyyy 'at' HH:mm", Locale.US)
    var dateFormat_DD_MMM_YYYY_HH_MM: DateFormat =
        SimpleDateFormat("dd MMM yyyy 'at' HH:mm", Locale.US)
    var dateFormat_YYYY_MM_DD_T_HH_MM_SS_FFFZZZ: DateFormat =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US)
    var dateFormat_YYYY_MM_DD_T_HH_MM_SS_ss: DateFormat =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SS", Locale.US)

    //        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.'fffzzz'", Locale.US)
    var dateFormat_YYYY_MM_DD_T_HH_MM_SS: DateFormat =
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)
    var dateFormatDefault: DateFormat = DateFormat.getDateTimeInstance()

    fun checkDateISCurrent(date: Date): Boolean {
        var formattedDate = ""
        var currentDate = ""
        try {
            val simpleDateFormat = SimpleDateFormat("yyyy/MM/dd")
            formattedDate = simpleDateFormat.format(date)
            currentDate = simpleDateFormat.format(Date())
        } catch (e: ParseException) {
            e.printStackTrace()
            return false
        }
        return formattedDate == currentDate
    }

    fun checkMonthISCurrent(date: Date): Boolean {
        var formattedDate = ""
        var currentDate = ""
        try {
            val simpleDateFormat = SimpleDateFormat("yyyy/MM")
            formattedDate = simpleDateFormat.format(date)
            currentDate = simpleDateFormat.format(Date())
        } catch (e: ParseException) {
            e.printStackTrace()
            return false
        }
        return formattedDate == currentDate
    }

    fun convertDateFormat(
        date: String,
        sourceStr: String,
        destinationStr: String
    ): String {
        var strNewDate = date
        val newDate: Date
        val source = SimpleDateFormat(sourceStr, Locale.US)
        val destination = SimpleDateFormat(destinationStr, Locale.US)
        try {
            if (!TextUtils.isEmpty(date)) {
                newDate = source.parse(date)
                strNewDate = destination.format(newDate)
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return strNewDate
    }

    fun getCurrentTime(
        days: Int = 0,
        dayMonthYear: AppConstants.DURATION = AppConstants.DURATION.WEEKLY
    ): String {
        val c: Calendar = Calendar.getInstance()
        if (dayMonthYear == AppConstants.DURATION.WEEKLY) {
            c.add(Calendar.DAY_OF_YEAR, days)
        } else if (dayMonthYear == AppConstants.DURATION.MONTHLY) {
            c.add(Calendar.MONTH, days)
        } else if (dayMonthYear == AppConstants.DURATION.YEARLY) {
            c.add(Calendar.YEAR, days)
        }
        val df = SimpleDateFormat(yyyyMMddHHmmss)
        val formattedDate: String = dateFormatServer_YYYY_MM_DD_T_HHMMSS.format(c.time)
        return formattedDate
    }

    fun getTimeFromCalendar(c: Calendar): String {
        val formattedDate: String = dateFormatServer_YYYY_MM_DD_T_HHMMSS.format(c.time)
        return formattedDate
    }

    fun isTimeAfter(startTime: Date?, endTime: Date): Boolean {
        return !endTime.before(startTime)
    }

    fun getDateFromDate(strDate: String, dateFormat: DateFormat): String {
        var convertedDate = Date()
        try {
            convertedDate = dateFormatYYYYMMDD.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        if (convertedDate != null) {
            calendar.time = convertedDate
        }
        return dateFormat.format(calendar.time)
    }

    fun getCalendarFromDate(strDate: String): Calendar {
        var convertedDate = Date()
        try {
            convertedDate = dateFormatServer_YYYY_MM_DD_T_HHMMSS.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        if (convertedDate != null) {
            calendar.time = convertedDate
        }
        return calendar
    }

    fun getDateFromDateFormatToTODateFormat(
        strDate: String,
        dateFormatFrom: DateFormat,
        dateFormatTo: DateFormat,
        isSetHoursMinutesSecond0: Boolean? = false
    ): String {
        CommonUtils.log("getDateFromDateFormatToTODateFormat strDate>>> $strDate")
        var convertedDate = Date()
//        dateFormatFrom.timeZone = TimeZone.getTimeZone("UTC")
//        dateFormatTo.timeZone = TimeZone.getDefault()
        try {
            convertedDate = dateFormatFrom.parse(strDate) as Date
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        if (isSetHoursMinutesSecond0 == true) {
            calendar[Calendar.HOUR] = 0
            calendar[Calendar.MINUTE] = 0
            calendar[Calendar.SECOND] = 0
        }
        return dateFormatTo.format(calendar.time)
    }

    fun getLocalDateFromDateFormatToTODateFormat(
        strDate: String,
        dateFormatFrom: DateFormat,
        dateFormatTo: DateFormat
    ): String {
        var convertedDate = Date()
        dateFormatFrom.timeZone = TimeZone.getDefault()
        dateFormatTo.timeZone = TimeZone.getDefault()
        try {
            convertedDate = dateFormatFrom.parse(strDate) as Date
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return dateFormatTo.format(calendar.time)
    }

    fun getDateLocalTOUTCDateFormat(
        strDate: String,
        dateFormatFrom: DateFormat,
        dateFormatTo: DateFormat
    ): String {
        var convertedDate = Date()
        dateFormatFrom.timeZone = TimeZone.getDefault()
        dateFormatTo.timeZone = TimeZone.getTimeZone("UTC")
        try {
            convertedDate = dateFormatFrom.parse(strDate) as Date
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return dateFormatTo.format(calendar.time)
    }

    fun getDateUTCToLocalFormat(
        strDate: String,
        dateFormatFrom: DateFormat,
        dateFormatTo: DateFormat
    ): String {
        var convertedDate = Date()
        dateFormatFrom.timeZone = TimeZone.getTimeZone("UTC")
        dateFormatTo.timeZone = TimeZone.getDefault()
        try {
            convertedDate = dateFormatFrom.parse(strDate) as Date
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return dateFormatTo.format(calendar.time)
    }

    fun getDateFromDateFormatToTODateFormatWithUTCtoLOCAL(
        strDate: String,
        dateFormatFrom: DateFormat,
        dateFormatTo: DateFormat
    ): String {
        var convertedDate = Date()
        dateFormatFrom.timeZone = TimeZone.getTimeZone("UTC")
        dateFormatTo.timeZone = TimeZone.getDefault()
        try {
            convertedDate = dateFormatFrom.parse(strDate) as Date
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return dateFormatTo.format(calendar.time)
    }

    fun getDateFromServerDateFormatToTODateFormat(
        strDate: String,
        dateFormatTo: DateFormat
    ): String {
        return getDateFromDateFormatToTODateFormat(
            strDate,
            dateFormatServer_YYYY_MM_DD_T_HHMMSS,
            dateFormatTo
        )
    }

    fun getDateFromServerUTCDateFormatToTOLocalDateFormat(
        strDate: String,
        dateFormatTo: DateFormat
    ): String {
        return getDateUTCToLocalFormat(
            strDate,
            dateFormatServer_YYYY_MM_DD_T_HHMMSS,
            dateFormatTo
        )
    }

    fun getDateFromServerDateFormatToTODateFormatUTCtoLOCAL(
        strDate: String,
        dateFormatTo: DateFormat
    ): String {
        return getDateFromDateFormatToTODateFormatWithUTCtoLOCAL(
            strDate,
            dateFormatServer_YYYY_MM_DD_T_HHMMSS,
            dateFormatTo
        )
    }

    fun getServerDateFromDateFormat(
        strDate: String
    ): Date {
        var convertedDate = Date()
        try {
            convertedDate = dateFormatServer_YYYY_MM_DD_T_HHMMSS.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return calendar.time
    }

    fun getServerCalendarDateFromDateFormat(
        strDate: String
    ): Calendar {
        var convertedDate = Date()
        try {
            convertedDate = dateFormatServer_YYYY_MM_DD_T_HHMMSS.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return calendar
    }

    fun getServerCalendarDateFromUTCDateFormat(
        strDate: String
    ): Calendar {
        var convertedDate = Date()
        try {
            dateFormatServer_YYYY_MM_DD_T_HHMMSS.timeZone = TimeZone.getTimeZone("UTC")
            convertedDate = dateFormatServer_YYYY_MM_DD_T_HHMMSS.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        return calendar
    }

    fun getNowDate(): Date {
        val cal = Calendar.getInstance()
        cal[Calendar.HOUR_OF_DAY] = 0
        cal[Calendar.MINUTE] = 0
        return cal.time
    }

    fun getNowUTCDate(): Calendar {
        val calendar = Calendar.getInstance()
        calendar.timeZone = TimeZone.getTimeZone("UTC")
        return calendar
    }

    @RequiresApi(Build.VERSION_CODES.O) // 26 api
    fun convertToLocalDateViaInstant(dateToConvert: Date): LocalDate? {
        return dateToConvert.toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
    }

    fun covertTimeAgo(strDate: String): String? {

        var convertedDate = Date()
        val fromDateFormat = dateFormatServer_YYYY_MM_DD_T_HHMMSS
        fromDateFormat.timeZone = TimeZone.getTimeZone("UTC")
        val toDateFormat = dateFormatTODAYYESTERDAY_AT_HH_MM
        toDateFormat.timeZone = TimeZone.getDefault()
        try {
            convertedDate = fromDateFormat.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        val date = calendar.timeInMillis

        var convTime: String? = null
        var suffix = ""
        suffix = "ago"

        try {
            val dateDiff = System.currentTimeMillis() - date
            var second: Long = TimeUnit.MILLISECONDS.toSeconds(dateDiff)
            var minute: Long = TimeUnit.MILLISECONDS.toMinutes(dateDiff)
            var hour: Long = TimeUnit.MILLISECONDS.toHours(dateDiff)
            var day: Long = TimeUnit.MILLISECONDS.toDays(dateDiff)


            second = abs(second)
            minute = abs(minute)
            hour = abs(hour)
            day = abs(day)

            if (second < 5) {
                convTime = "Just now"
            } else if (second < 60) {
                convTime = "$second seconds $suffix"
            } else if (minute < 60) {
                convTime = "$minute minutes $suffix"
            } else if (hour < 24) {
                convTime = "$hour hours $suffix"
            } else if (day < 7) {
                if (day == 1L) {
                    convTime = "$day day $suffix"
                } else {
                    convTime = "$day days $suffix"
                }

            } else { // if (day >= 7)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    val cal = Calendar.getInstance()
                    cal.timeInMillis = date
                    val startLocalDate = convertToLocalDateViaInstant(cal.time)
                    val endLocalDate = convertToLocalDateViaInstant(Date())
                    val diff = Period.between(startLocalDate, endLocalDate)
                    val year = diff.years
                    val month = diff.months
                    val days = diff.days
                    convTime = if (year == 1) {
                        "A year $suffix"
                    } else if (year > 1) {
                        "$year years $suffix"
                    } else if (month == 1) {
                        "A month $suffix"
                    } else if (month > 1) {
                        "$month months $suffix"
                    } else if ((days / 7).toString() == "1") {
                        "A week $suffix"
                    } else {
                        (days / 7).toString() + " weeks $suffix"
                    }
                } else {
                    convTime = if (day > 360) {
                        if ((day / 360).toString() == "1")
                            "A year $suffix"
                        else
                            (day / 360).toString() + " years $suffix"
                    } else if (day > 30) {
                        if ((day / 30).toString() == "1")
                            "A month $suffix"
                        else
                            (day / 30).toString() + " months $suffix"
                    } else {
                        if ((day / 7).toString() == "1")
                            "A week $suffix"
                        else
                            (day / 7).toString() + " weeks $suffix"
                    }
                }

            }
        } catch (e: ParseException) {
            e.printStackTrace()
            Log.e("ConvTimeE", e.message!!)
        }
        return convTime
    }

    fun getActivityDate(
        strDate: String,
    ): String {
        var convertedDate = Date()
        val fromDateFormat = dateFormatServer_YYYY_MM_DD_T_HHMMSS
        fromDateFormat.timeZone = TimeZone.getTimeZone("UTC")
        val toDateFormat = dateFormatTODAYYESTERDAY_AT_HH_MM
        toDateFormat.timeZone = TimeZone.getDefault()
        try {
            convertedDate = fromDateFormat.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        if (DateUtils.isToday(calendar.timeInMillis)) {
            return "Today" + toDateFormat.format(calendar.time)
        } else if (DateUtils.isToday(calendar.timeInMillis + DateUtils.DAY_IN_MILLIS)) {
            return "Yesterday" + toDateFormat.format(calendar.time)
        }

        val toDateFormatMMM_DD_YYYY_HH_MM = dateFormatMMM_DD_YYYY_HH_MM
        toDateFormatMMM_DD_YYYY_HH_MM.timeZone = TimeZone.getDefault()
        return toDateFormatMMM_DD_YYYY_HH_MM.format(calendar.time)
    }

    fun getPostDate(strDate: String): String {
        var convertedDate = Date()
        val fromDateFormat = dateFormatServer_YYYY_MM_DD_T_HHMMSS
        fromDateFormat.timeZone = TimeZone.getTimeZone("UTC")
        val toDateFormat = dateFormatTODAYYESTERDAY_AT_HH_MM
        toDateFormat.timeZone = TimeZone.getDefault()
        try {
            convertedDate = fromDateFormat.parse(strDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        val calendar = Calendar.getInstance()
        calendar.time = convertedDate
        if (DateUtils.isToday(calendar.timeInMillis)) {
            return "Today" + toDateFormat.format(calendar.time)
        } else if (DateUtils.isToday(calendar.timeInMillis + DateUtils.DAY_IN_MILLIS)) {
            return "Yesterday" + toDateFormat.format(calendar.time)
        }
        return dateFormatMMM_DD_YYYY_HH_MM.format(calendar.time)
    }
}
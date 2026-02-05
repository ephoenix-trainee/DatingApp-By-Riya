package com.dating.ui.videocallchatscreen.fragment

import android.app.Application
import android.content.Context
import android.media.AudioManager
import android.os.Handler
import android.os.Looper
import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.CreateVideoHistoryRequest
import com.dating.data.model.login.ProfileRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.CommonUtils.log
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class VideoCallChatScreenFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<VideoCallChatScreenFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var profilePic = ObservableField<String>()
    var userName = ObservableField<String>()
    var userId = ObservableField<String>()
    var videoUrl = ObservableField<String>()
    var isVideoEmpty = ObservableBoolean(false)
    var isVideoStart = ObservableBoolean(false)
    val callDuration = ObservableField<String>("00:00")

    private var startTime: Long = 0

    private var timerHandler: Handler? = null

    var isMuted = ObservableBoolean(false)

    fun toggleMute(context: Context) {
        isMuted.set(!isMuted.get())

        if (isMuted.get()) {
            muteMicrophone(true,context)
            log("Microphone Muted")
        } else {
            muteMicrophone(false,context)
            log("Microphone Unmuted")
        }
    }

    fun startCallTimer() {
        startTime = System.currentTimeMillis()
        timerHandler = Handler(Looper.getMainLooper())
        timerHandler?.post(object : Runnable {
            override fun run() {
                val elapsedTime = System.currentTimeMillis() - startTime
                val seconds = (elapsedTime / 1000) % 60
                val minutes = (elapsedTime / (1000 * 60)) % 60
                callDuration.set(String.format("%02d:%02d", minutes, seconds))
                timerHandler?.postDelayed(this, 1000)
            }
        })
    }

    private fun muteMicrophone(mute: Boolean, context: Context) {
        val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        audioManager.setMicrophoneMute(mute)
    }


    fun profile(profileRequest: ProfileRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Profile request>>> $profileRequest"
        )
        val disposable: Disposable =
            getDataManager().profile(profileRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "Profile response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                        getNavigator()?.profileSuccess(
                            response.response
                        )
//                            getNavigator()?.showMessage(response.getMessage())
//                        getNavigator()?.navigateToNextScreen()
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }


    fun getSubscriptionPlan() {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Config request>>> "
        )
        val disposable: Disposable = getDataManager()
            .config()
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Config response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
//                        getNavigator()?.subscriptionPlanSuccessfully(response.response.subscriptionPlanList)
                    } else {
                        getNavigator()?.showMessage(response.getMessage())
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun createVideoHistory(createVideoHistoryRequest: CreateVideoHistoryRequest) {
//        getNavigator()?.showLoading()
        getNavigator()?.log(
            "CreateVideoHistory request>>> $createVideoHistoryRequest"
        )
        val disposable: Disposable = getDataManager()
            .createVideoHistory(createVideoHistoryRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "CreateVideoHistory response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.videoCreateHistorySuccessfully(response.response)
                    } else {
                        getNavigator()?.showMessage(response.getMessage())
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun checkCallAvailable(checkCallAvailableRequest: CheckCallAvailableRequest) {
//        getNavigator()?.showLoading()
        getNavigator()?.log(
            "CheckCallAvailable request>>> $checkCallAvailableRequest"
        )
        val disposable: Disposable = getDataManager()
            .checkCallAvailable(checkCallAvailableRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "CheckCallAvailable response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
//                        getNavigator()?.checkCallAvailableSuccessfully(response.response.subscriptionPlanList)
                    } else {
                        getNavigator()?.showMessage(response.getMessage())
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }
    fun stopCallTimer() {
        timerHandler?.removeCallbacksAndMessages(null)
    }
}
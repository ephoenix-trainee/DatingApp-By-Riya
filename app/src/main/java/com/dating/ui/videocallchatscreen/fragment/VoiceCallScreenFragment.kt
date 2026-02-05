package com.dating.ui.videocallchatscreen.fragment

import android.content.Context
import android.media.AudioManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.telephony.PhoneStateListener
import android.telephony.TelephonyManager
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentVoiceCallScreenBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants

class VoiceCallScreenFragment :
    BaseFragment<FragmentVoiceCallScreenBinding, VoiceCallScreenFragmentViewModel>(),
    VoiceCallScreenFragmentNavigator {

    private val viewModelInstance: VoiceCallScreenFragmentViewModel by viewModels {
        viewModeFactory
    }

    private var mViewBinding: FragmentVoiceCallScreenBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_voice_call_screen

    override fun getViewModel(): VoiceCallScreenFragmentViewModel = viewModelInstance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            val userId = arguments?.getString(AppConstants.EXTRAS.USER_ID)
            getViewModel().userId.set(userId)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.transparent)
        requireActivity().window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN)
        handleBackPress()
        toolbar()
        clickListener()
        callAPI()
        monitorCallState()

    }

    private fun monitorCallState() {
        try {
            val telephonyManager =
                requireContext().getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
            telephonyManager.listen(object : PhoneStateListener() {
                override fun onCallStateChanged(state: Int, phoneNumber: String?) {
                    when (state) {
                        TelephonyManager.CALL_STATE_RINGING -> {
                            getViewModel().callStatus.set("Ringing...")
                            getViewModel().isCallStatusVisible.set(true)
                            getViewModel().isCallDurationVisible.set(false)
                        }
                        TelephonyManager.CALL_STATE_OFFHOOK -> {
                            getViewModel().onCallPicked()
                        }
                        TelephonyManager.CALL_STATE_IDLE -> {
                            getViewModel().stopCallTimer()
                        }
                    }
                }
            }, PhoneStateListener.LISTEN_CALL_STATE)
        } catch (e: SecurityException) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Permission required to monitor call state", Toast.LENGTH_SHORT).show()
        }
    }

//    private fun monitorCallState() {
//        // Simulate call picked event (replace with actual call SDK callback or PhoneStateListener)
//        Handler(Looper.getMainLooper()).postDelayed({
//            viewModelInstance.callStatus.set("Call in Progress")
//            viewModelInstance.startCallTimer()
//        }, 3000) // Simulate call picked after 3 seconds
//    }
    private fun callAPI() {
        getViewModel().userId.get()?.let {
            getViewModel().profile(ProfileRequest(user_id = it))
        }
    }

    //
    private fun toolbar() {
    }

    private fun clickListener() {
        mViewBinding!!.btnEndCall.setOnClickListener {
            endCall()
        }
        mViewBinding!!.ivMike.setOnClickListener {
            getViewModel().toggleMute(requireContext())
        }
        mViewBinding!!.ivSpeaker.setOnClickListener {
            toggleSpeaker()
        }
    }

    override fun profileSuccess(userData: UserData) {

        getViewModel().userName.set(userData.name)
        getViewModel().profilePic.set(userData.profilePicUrl)
    }

    override fun onBack() {
        mNavController?.navigateUp()
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    private fun endCall() {
        // Stop the call timer
        getViewModel().stopCallTimer()

        // Update call status
        getViewModel().callStatus.set("Call Ended")
        getViewModel().isCallStatusVisible.set(true)
        getViewModel().isCallDurationVisible.set(false)

        // Perform any additional cleanup if needed
        Toast.makeText(requireContext(), "Call Ended", Toast.LENGTH_SHORT).show()
        onBack()
    }

    private fun toggleSpeaker() {
        val audioManager = requireContext().getSystemService(Context.AUDIO_SERVICE) as AudioManager
        audioManager.mode = AudioManager.MODE_IN_COMMUNICATION
        val isSpeakerOn = audioManager.isSpeakerphoneOn

        if (isSpeakerOn) {
            // Turn OFF speaker
            audioManager.setSpeakerphoneOn(false)
            mViewBinding?.ivSpeaker?.setImageResource(R.drawable.ic_speaker_off)
            Toast.makeText(requireContext(), "Speaker Off", Toast.LENGTH_SHORT).show()
        } else {
            // Turn ON speaker
            audioManager.setSpeakerphoneOn(true)
            mViewBinding?.ivSpeaker?.setImageResource(R.drawable.ic_speaker_on)
            Toast.makeText(requireContext(), "Speaker On", Toast.LENGTH_SHORT).show()
        }
    }
}
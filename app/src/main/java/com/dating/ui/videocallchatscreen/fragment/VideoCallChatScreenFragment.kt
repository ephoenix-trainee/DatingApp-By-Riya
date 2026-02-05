package com.dating.ui.videocallchatscreen.fragment

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.CreateVideoHistoryRequest
import com.dating.data.model.intro.response.CreateVideoHistoryResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentVideoCallChatScreenBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class VideoCallChatScreenFragment :
    BaseFragment<FragmentVideoCallChatScreenBinding, VideoCallChatScreenFragmentViewModel>(),
    VideoCallChatScreenFragmentNavigator {

    private val viewModelInstance: VideoCallChatScreenFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var videoId: Int? = null
    private var videoOwnerId: Int? = null

    private var isFullScreen = false

    private lateinit var exoPlayer: ExoPlayer

    private var handler: Handler = Handler(Looper.getMainLooper())

    private var apiCalled = false

    private var isCameraOn = true

    private var mViewBinding: FragmentVideoCallChatScreenBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_video_call_chat_screen

    override fun getViewModel(): VideoCallChatScreenFragmentViewModel = viewModelInstance
    private lateinit var cameraExecutor: ExecutorService
    private var isFrontCamera = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            val userId = arguments?.getString(AppConstants.EXTRAS.USER_ID)
            getViewModel().userId.set(userId)
            val videoUrl = arguments?.getString(AppConstants.EXTRAS.VIDEO_URL)
            getViewModel().videoUrl.set(videoUrl)
            log("VideoCallChatScreen OnCreate","VideoUrl :${getViewModel().videoUrl.get()}")
            log("VideoCallChatScreen OnCreate","UserID :${getViewModel().userId.get()}")
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.transparent)
        requireActivity().window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN)
        toolbar()
        clickListener()
        handleBackPress()
        callAPI()
        startCameraPreview()

    }

    override fun onResume() {
        super.onResume()
        if (allPermissionsGranted()) {
            startCamera()
        }
    }

    private fun initExoPlayer(videoUrl: String) {
        log("Video Url: $videoUrl")
//        val videoUrl = arguments?.getString(AppConstants.EXTRAS.VIDEO_URL)
//        val videoUrl =
//            "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4"
//        log("Video Url: $videoUrl")
        getViewModel().isVideoStart.set(true)
        getViewModel().startCallTimer()
        exoPlayer = ExoPlayer.Builder(requireContext()).build()
        mViewBinding?.pvVideoView?.player = exoPlayer // Binding to your PlayerView

        val mediaItem = MediaItem.fromUri(videoUrl)
        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true // Start playing the video immediately

        exoPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_READY || state == Player.STATE_BUFFERING) {
                    startProgressChecker()
                }
                if (state == Player.STATE_ENDED){
                    log("VideoCallChatScreenFragment", "Video playback ended, navigating back.")
                    onBack() // Navigate back when video ends
                }
            }
        })
    }

    private fun startProgressChecker() {
        handler.postDelayed(object : Runnable {
            override fun run() {
                val videoDuration = exoPlayer.duration // Total video duration in milliseconds
                val currentPosition = exoPlayer.currentPosition // Current position in milliseconds

                if (!apiCalled && currentPosition >= (videoDuration * 0.01).toLong()) {
                    // Call the API at  10% progress
                    getViewModel().createVideoHistory(CreateVideoHistoryRequest(userVideoId = videoId.toString(), videoOwnerId = videoOwnerId.toString()))// getViewModel().userId.toString()
                    apiCalled = true // Set the flag so that API is called only once
                }
                // Continue checking progress if the video is still playing
                if (exoPlayer.isPlaying) {
                    handler.postDelayed(this, 1000) // Check every second
                }
            }
        }, 1000)
    }


    private fun startCameraPreview() {
        // Check permissions and start the camera
        if (allPermissionsGranted()) {
            startCamera()
        } else {
            ActivityCompat.requestPermissions(
                requireActivity(), REQUIRED_PERMISSIONS, REQUEST_CODE_PERMISSIONS
            )
        }
        cameraExecutor = Executors.newSingleThreadExecutor()
    }

    private fun callAPI() {
        getViewModel().userId.get()?.let {
            getViewModel().profile(ProfileRequest(user_id = it))
        }
    }

    //
    private fun toolbar() {
    }

    private fun clickListener() {
        mViewBinding!!.ivBack.setOnClickListener {
            onBack()
        }
        mViewBinding!!.btnEndCall.setOnClickListener {
            log("VideoCallChatScreenFragment","Button EndCall Clicked")
            endCall()
            exoPlayer.stop()
        }
        mViewBinding!!.ivCameraChange.setOnClickListener {
            toggleCamera()
        }
        mViewBinding!!.ivMike.setOnClickListener {
            getViewModel().toggleMute(requireContext())
        }
        mViewBinding!!.ivSpeaker.setOnClickListener {
            toggleSpeaker()
        }
        mViewBinding!!.ivVideoCall.setOnClickListener {
           toggleCameraState()
        }
        mViewBinding!!.ivFrame.setOnClickListener {
            toggleFullScreen()
        }
    }

    override fun profileSuccess(userData: UserData) {
        log("VideoCallChatScreenFragment","${userData}")
        videoId = userData.videoItem?.id
        log("videoId : $videoId")
        videoOwnerId = userData.videoItem?.userId
        log("videoOwnerId : $videoOwnerId")
        val videoUrl = getViewModel().videoUrl.get()
//        val videoUrl = "https://muzyvideo.com/muzyvideo/public/uploads/users_media/LH9gzZoQj5Gqy9lULcKrfo4mN4bXfB.mp4"
        log("VideoCallChatScreenFragment","VideoUrl : $videoUrl")
        if (videoUrl != null) {
            initExoPlayer(videoUrl)
        } else {
            log("No video URL found in profile data")
            getViewModel().isVideoEmpty.set(true)
        }
        getViewModel().userName.set(userData.name)
        getViewModel().profilePic.set(userData.profilePicUrl)
    }

    override fun videoCreateHistorySuccessfully(response: CreateVideoHistoryResponseData) {
        log("VideoCallChatScreenFragment", "Video history created successfully: $response")
    }

    override fun onBack() {
        mNavController?.navigate(R.id.dashboardFragment)
    }

    private fun toggleCamera() {
        isFrontCamera = !isFrontCamera // Toggle between front and rear camera
        startCamera() // Restart the camera with the new selector
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireActivity())

        cameraProviderFuture.addListener({
            val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()
            val preview = Preview.Builder().build()
            val cameraSelector = if (isFrontCamera) CameraSelector.DEFAULT_FRONT_CAMERA else CameraSelector.DEFAULT_BACK_CAMERA

            // Ensure PreviewView is ready before setting the camera preview
            mViewBinding?.previewView?.post {
                preview.setSurfaceProvider(mViewBinding!!.previewView.surfaceProvider)

                try {
                    cameraProvider.unbindAll()
                    val camera = cameraProvider.bindToLifecycle(viewLifecycleOwner, cameraSelector, preview)

                    log("Camera Started Successfully: ${camera.cameraInfo}")

                } catch (exc: Exception) {
                    exc.printStackTrace()
                    log("CameraX Error: ${exc.localizedMessage}")
                }
            }
        }, ContextCompat.getMainExecutor(requireActivity()))
    }

    private fun allPermissionsGranted() = REQUIRED_PERMISSIONS.all {
        ContextCompat.checkSelfPermission(
            requireActivity(), it
        ) == PackageManager.PERMISSION_GRANTED
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }

    companion object {
        private const val REQUEST_CODE_PERMISSIONS = 10
        private val REQUIRED_PERMISSIONS =
            arrayOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO)
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == REQUEST_CODE_PERMISSIONS) {
            if (allPermissionsGranted()) {
                Handler(Looper.getMainLooper()).postDelayed({
                    startCamera()
                }, 800)
            }else {
                // Permission not granted, show a message to the user
                onBack()
            }
        }
    }
    private fun toggleCameraState() {
        isCameraOn = !isCameraOn // Toggle the state
        if (isCameraOn) {
            mViewBinding!!.previewView.visibility = View.VISIBLE
            startCamera() // Start the camera preview
//            mViewBinding!!.ivPlaceHolder.visibility = View.GONE // Hide placeholder
            mViewBinding!!.ivVideoCall.setImageResource(R.drawable.ic_video_call)
        } else {
            stopCamera() // Stop the camera preview
            mViewBinding!!.previewView.visibility = View.GONE
//            mViewBinding!!.ivPlaceHolder.visibility = View.VISIBLE // Show placeholder
            mViewBinding!!.ivVideoCall.setImageResource(R.drawable.ic_video_call_disable)
        }
    }
    private fun stopCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireActivity())
        cameraProviderFuture.addListener({
            val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()
            cameraProvider.unbindAll() // Unbind all use cases
        }, ContextCompat.getMainExecutor(requireActivity()))
    }
    private fun endCall() {
        // Stop the call timer
        getViewModel().stopCallTimer()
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
    private var originalPlayerViewParams: ConstraintLayout.LayoutParams? = null
    private fun toggleFullScreen() {
        isFullScreen = !isFullScreen

        val activity = requireActivity()

        if (isFullScreen) {
            originalPlayerViewParams = mViewBinding!!.pvVideoView.layoutParams as ConstraintLayout.LayoutParams
            // Hide Status Bar, Navigation Bar, and Action Bar
            activity.window.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
            activity.window.decorView.systemUiVisibility =
                (View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        or View.SYSTEM_UI_FLAG_FULLSCREEN
                        or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION)

            // Set PlayerView to full screen
            mViewBinding!!.pvVideoView.layoutParams = ConstraintLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )

            // Change resize mode to fill the screen
            mViewBinding!!.pvVideoView.resizeMode = AspectRatioFrameLayout.RESIZE_MODE_ZOOM
        } else {
            // Restore normal mode
            activity.window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
            activity.window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE

            // Restore PlayerView size
            if (originalPlayerViewParams != null) {
                mViewBinding!!.pvVideoView.layoutParams = originalPlayerViewParams
            }
//            mViewBinding!!.pvVideoView.layoutParams = ConstraintLayout.LayoutParams(
//                ViewGroup.LayoutParams.MATCH_PARENT,
//                ViewGroup.LayoutParams.MATCH_PARENT
//            )

            // Change resize mode back to fit
            mViewBinding!!.pvVideoView.resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
        }
    }

}
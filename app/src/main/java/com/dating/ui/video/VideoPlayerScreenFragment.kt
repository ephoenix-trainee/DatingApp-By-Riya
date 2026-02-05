package com.dating.ui.video

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.databinding.FragmentVideoPlayerScreenBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.PlaybackException
import com.google.android.exoplayer2.Player
import com.google.android.exoplayer2.util.MimeTypes

class VideoPlayerScreenFragment :
    BaseFragment<FragmentVideoPlayerScreenBinding, VideoPlayerScreenFragmentViewModel>(),
    VideoPlayerScreenFragmentNavigator {
    private val viewModelInstance: VideoPlayerScreenFragmentViewModel by viewModels {
        viewModeFactory
    }

    private var mViewBinding: FragmentVideoPlayerScreenBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_video_player_screen

    override fun getViewModel(): VideoPlayerScreenFragmentViewModel = viewModelInstance

    private var exoPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        handleBackPress()
        if (arguments != null) {
            val videoUrl = arguments?.getString(AppConstants.EXTRAS.VIDEO_URL)
            Log.d("VideoPlayerScreenFragment", "Received Video URL: $videoUrl")

//            val video = "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
            videoUrl?.let {
                initializeExoPlayer(it)
            }
        }
    }

    private fun toolbar() {
    }

    private fun initializeExoPlayer(videoUrl: String) {
        Log.d("VideoPlayer", "Initializing ExoPlayer with URL: $videoUrl")
        exoPlayer?.release()
        exoPlayer = ExoPlayer.Builder(requireContext()).build()
        mViewBinding?.playerView?.player = exoPlayer
        mViewBinding?.playerView?.visibility = View.VISIBLE

        val mediaItem = MediaItem.Builder()
            .setUri(videoUrl)
            .setMimeType(MimeTypes.VIDEO_MP4)  // Ensure the correct MIME type is set
            .build()
        exoPlayer?.setMediaItem(mediaItem)

        exoPlayer?.addListener(object : Player.Listener {
            override fun onPlayerError(error: PlaybackException) {
                super.onPlayerError(error)
                Log.e("VideoPlayer", "Error playing video: ${error.message}")
            }

            override fun onPlaybackStateChanged(state: Int) {
                when (state) {
                    ExoPlayer.STATE_READY -> Log.d("VideoPlayer", "Player is ready")
                    ExoPlayer.STATE_BUFFERING -> Log.d("VideoPlayer", "Player is buffering")
                    ExoPlayer.STATE_IDLE -> Log.d("VideoPlayer", "Player is idle")
                    ExoPlayer.STATE_ENDED -> {
                        Log.d("VideoPlayer", "Playback ended")
                        onBack()
                    }
                }
            }
        })

//        exoPlayer?.prepare()
//        exoPlayer?.playWhenReady = true
        exoPlayer?.play()
        Handler(Looper.getMainLooper()).postDelayed({
            exoPlayer?.prepare()
            exoPlayer?.playWhenReady = true
        }, 1000)
        Log.d("VideoPlayer", "ExoPlayer initialized and playback started.")
    }


    override fun onResume() {
        super.onResume()
        exoPlayer?.play()
    }

    override fun onDestroy() {
        super.onDestroy()
        exoPlayer?.release()
    }

    override fun onPause() {
        super.onPause()
        mViewBinding?.playerView?.let{
            it.onPause()
        }
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }
}
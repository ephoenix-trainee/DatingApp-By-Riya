package com.dating.di.builder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dating.di.ViewModelFactory
import com.dating.di.ViewModelKey
import com.dating.ui.beamcenter.fragment.BeamCenterFragmentViewModel
import com.dating.ui.comingsoon.ComingSoonFragmentViewModel
import com.dating.ui.common.fullscreen.FullScreenImageViewModel
import com.dating.ui.common.fullscreen.fragment.FullScreenImageFragmentViewModel
import com.dating.ui.common.fullscreen.fragment.slider.FullScreenImageSliderFragmentViewModel
import com.dating.ui.dashboard.DashboardViewModel
import com.dating.ui.dashboard.fragment.DashboardFragmentViewModel
import com.dating.ui.dashboard.fragment.slider.DashboardSliderFragmentViewModel
import com.dating.ui.explore.fragment.ExploreFragmentViewModel
import com.dating.ui.feedback.fragment.FeedbackFragmentViewModel
import com.dating.ui.like.fragment.LikeFragmentViewModel
import com.dating.ui.login.LoginViewModel
import com.dating.ui.login.fragment.LoginFragmentViewModel
import com.dating.ui.login.otp.fragment.OTPFragmentViewModel
import com.dating.ui.login.setpassword.fragment.SetNewPasswordFragmentViewModel
import com.dating.ui.loginnew.fragment.LoginNewFragmentViewModel
import com.dating.ui.message.chatdetails.fragment.ChatDetailsFragmentViewModel
import com.dating.ui.message.fragment.MessageFragmentViewModel
import com.dating.ui.profile.fragment.EditProfileFragmentViewModel
import com.dating.ui.profile.fragment.ProfileDetailsFragmentViewModel
import com.dating.ui.profile.fragment.ProfileFragmentViewModel
import com.dating.ui.setting.blocklist.fragment.BlockListFragmentViewModel
import com.dating.ui.setting.fragment.SettingFragmentViewModel
import com.dating.ui.start.SplashModel
import com.dating.ui.start.fragment.SplashFragmentViewModel
import com.dating.ui.video.VideoPlayerScreenFragmentViewModel
import com.dating.ui.videocallchatscreen.fragment.CallingScreenFragmentViewModel
import com.dating.ui.videocallchatscreen.fragment.VideoCallChatScreenFragmentViewModel
import com.dating.ui.videocallchatscreen.fragment.VoiceCallScreenFragmentViewModel
import com.dating.ui.vip.fragment.VipFragmentViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
abstract class ViewModelModule {
    @Binds
    abstract fun bindViewModelFactory(viewModelFactory: ViewModelFactory): ViewModelProvider.Factory

    @Binds
    @IntoMap
    @ViewModelKey(SplashModel::class)
    abstract fun bindSplashModel(myViewModel: SplashModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(SplashFragmentViewModel::class)
    abstract fun bindSplashFragmentViewModel(myViewModel: SplashFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(LoginViewModel::class)
    abstract fun bindLoginViewModel(myViewModel: LoginViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(DashboardFragmentViewModel::class)
    abstract fun bindDashboardFragmentViewModel(myViewModel: DashboardFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(MessageFragmentViewModel::class)
    abstract fun bindMessageFragmentViewModel(myViewModel: MessageFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ChatDetailsFragmentViewModel::class)
    abstract fun bindChatDetailsFragmentViewModel(myViewModel: ChatDetailsFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ExploreFragmentViewModel::class)
    abstract fun bindExploreFragmentViewModel(myViewModel: ExploreFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(VipFragmentViewModel::class)
    abstract fun bindVipFragmentViewModel(myViewModel: VipFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(LoginFragmentViewModel::class)
    abstract fun bindLoginFragmentViewModel(myViewModel: LoginFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(OTPFragmentViewModel::class)
    abstract fun bindOTPFragmentViewModel(myViewModel: OTPFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(SetNewPasswordFragmentViewModel::class)
    abstract fun bindSetNewPasswordFragmentViewModel(myViewModel: SetNewPasswordFragmentViewModel): ViewModel


    @Binds
    @IntoMap
    @ViewModelKey(ProfileFragmentViewModel::class)
    abstract fun bindProfileFragmentViewModel(myViewModel: ProfileFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ProfileDetailsFragmentViewModel::class)
    abstract fun bindProfileDetailsFragmentViewModel(myViewModel: ProfileDetailsFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(SettingFragmentViewModel::class)
    abstract fun bindSettingFragmentViewModel(myViewModel: SettingFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(BlockListFragmentViewModel::class)
    abstract fun bindBlockListFragmentViewModel(myViewModel: BlockListFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(LikeFragmentViewModel::class)
    abstract fun bindLikeFragmentViewModel(myViewModel: LikeFragmentViewModel): ViewModel
    @Binds
    @IntoMap
    @ViewModelKey(LoginNewFragmentViewModel::class)
    abstract fun bindLoginNewFragmentViewModel(viewModel: LoginNewFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(EditProfileFragmentViewModel::class)
    abstract fun bindEditProfileFragmentViewModel(myViewModel: EditProfileFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(FeedbackFragmentViewModel::class)
    abstract fun bindFeedbackFragmentViewModelViewModel(myViewModel: FeedbackFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(BeamCenterFragmentViewModel::class)
    abstract fun bindBeamCenterFragmentViewModelViewModel(myViewModel: BeamCenterFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(DashboardSliderFragmentViewModel::class)
    abstract fun bindDashboardSliderFragmentViewModel(myViewModel: DashboardSliderFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(VideoCallChatScreenFragmentViewModel::class)
    abstract fun bindVideoCallChatScreenFragmentViewModel(myViewModel: VideoCallChatScreenFragmentViewModel): ViewModel

     @Binds
    @IntoMap
    @ViewModelKey(VoiceCallScreenFragmentViewModel::class)
    abstract fun bindVoiceCallScreenFragmentViewModel(myViewModel: VoiceCallScreenFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(VideoPlayerScreenFragmentViewModel::class)
    abstract fun bindVideoPlayerScreenScreenFragmentViewModel(myViewModel: VideoPlayerScreenFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(CallingScreenFragmentViewModel::class)
    abstract fun bindCallingScreenFragmentViewModel(myViewModel: CallingScreenFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(DashboardViewModel::class)
    abstract fun bindDashboardViewModel(myViewModel: DashboardViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ComingSoonFragmentViewModel::class)
    abstract fun bindComingSoonFragmentViewModel(myViewModelCategory: ComingSoonFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(FullScreenImageViewModel::class)
    abstract fun bindFullScreenImageViewModel(myViewModel: FullScreenImageViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(FullScreenImageSliderFragmentViewModel::class)
    abstract fun bindFullScreenImageSliderFragmentViewModel(myViewModel: FullScreenImageSliderFragmentViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(FullScreenImageFragmentViewModel::class)
    abstract fun bindFullScreenImageFragmentViewModel(myViewModel: FullScreenImageFragmentViewModel): ViewModel
}
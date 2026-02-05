/*
 * Copyright (C) 2017 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.dating.di.builder


import com.dating.ui.beamcenter.fragment.BeamCenterFragment
import com.dating.ui.comingsoon.ComingSoonFragment
import com.dating.ui.common.fullscreen.fragment.FullScreenImageFragment
import com.dating.ui.common.fullscreen.fragment.slider.FullScreenImageSliderFragment
import com.dating.ui.dashboard.fragment.DashboardFragment
import com.dating.ui.dashboard.fragment.slider.DashboardSliderFragment
import com.dating.ui.explore.fragment.ExploreFragment
import com.dating.ui.feedback.fragment.FeedbackFragment
import com.dating.ui.like.fragment.LikeFragment
import com.dating.ui.login.fragment.LoginFragment
import com.dating.ui.login.otp.fragment.OTPFragment
import com.dating.ui.login.setpassword.fragment.SetNewPasswordFragment
import com.dating.ui.loginnew.fragment.LoginNewFragment
import com.dating.ui.message.chatdetails.fragment.ChatDetailsFragment
import com.dating.ui.message.fragment.MessageFragment
import com.dating.ui.profile.fragment.EditProfileFragment
import com.dating.ui.profile.fragment.ProfileDetailsFragment
import com.dating.ui.profile.fragment.ProfileFragment
import com.dating.ui.setting.blocklist.fragment.BlockListFragment
import com.dating.ui.setting.fragment.SettingFragment
import com.dating.ui.start.fragment.SplashFragment
import com.dating.ui.video.VideoPlayerScreenFragment
import com.dating.ui.videocallchatscreen.fragment.CallingScreenFragment
import com.dating.ui.videocallchatscreen.fragment.VideoCallChatScreenFragment
import com.dating.ui.videocallchatscreen.fragment.VoiceCallScreenFragment
import com.dating.ui.vip.fragment.VipFragment
import dagger.Module
import dagger.android.ContributesAndroidInjector

@Module
abstract class FragmentBuildersModule {

    @ContributesAndroidInjector
    abstract fun contributeSplashFragment(): SplashFragment


    @ContributesAndroidInjector
    abstract fun contributeDashboardFragment(): DashboardFragment

    @ContributesAndroidInjector
    abstract fun contributeMessageFragment(): MessageFragment

    @ContributesAndroidInjector
    abstract fun contributeChatDetailsFragment(): ChatDetailsFragment

    @ContributesAndroidInjector
    abstract fun contributeExploreFragment(): ExploreFragment

    @ContributesAndroidInjector
    abstract fun contributeLoginFragment(): LoginFragment

    @ContributesAndroidInjector
    abstract fun contributeLoginNewFragment(): LoginNewFragment

    @ContributesAndroidInjector
    abstract fun contributeOTPFragment(): OTPFragment

    @ContributesAndroidInjector
    abstract fun contributeSetNewPasswordFragment(): SetNewPasswordFragment

    @ContributesAndroidInjector
    abstract fun contributeProfileFragment(): ProfileFragment

    @ContributesAndroidInjector
    abstract fun contributeProfileDetailsFragment(): ProfileDetailsFragment

    @ContributesAndroidInjector
    abstract fun contributeSettingFragment(): SettingFragment

    @ContributesAndroidInjector
    abstract fun contributeBlockListFragment(): BlockListFragment

    @ContributesAndroidInjector
    abstract fun contributeLikeFragment(): LikeFragment

    @ContributesAndroidInjector
    abstract fun contributeVipFragment(): VipFragment

    @ContributesAndroidInjector
    abstract fun contributeEditProfileFragment(): EditProfileFragment

    @ContributesAndroidInjector
    abstract fun contributeFeedbackFragmentFragment(): FeedbackFragment

    @ContributesAndroidInjector
    abstract fun contributeBeamCenterFragment(): BeamCenterFragment

    @ContributesAndroidInjector
    abstract fun contributeDashboardSliderFragment(): DashboardSliderFragment

    @ContributesAndroidInjector
    abstract fun contributeVideoCallChatScreenFragment(): VideoCallChatScreenFragment

    @ContributesAndroidInjector
    abstract fun contributeVoiceCallScreenFragment(): VoiceCallScreenFragment

    @ContributesAndroidInjector
    abstract fun contributeCallingScreenFragment(): CallingScreenFragment

    @ContributesAndroidInjector
    abstract fun contributeVideoPlayerScreenFragment(): VideoPlayerScreenFragment

    @ContributesAndroidInjector
    abstract fun contributeComingSoonFragment(): ComingSoonFragment

    @ContributesAndroidInjector
    abstract fun contributeFullScreenImageFragment(): FullScreenImageFragment

    @ContributesAndroidInjector
    abstract fun contributeFullScreenImageSliderFragment(): FullScreenImageSliderFragment

}

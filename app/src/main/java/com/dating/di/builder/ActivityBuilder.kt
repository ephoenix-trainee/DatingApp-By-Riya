package com.dating.di.builder

import com.dating.ui.common.ImagePickerActivity
import com.dating.ui.common.fullscreen.FullScreenImageActivity
import com.dating.ui.dashboard.DashboardActivity
import com.dating.ui.login.LoginActivity
import com.dating.ui.start.SplashActivity
import dagger.Module
import dagger.android.ContributesAndroidInjector

@Module
abstract class ActivityBuilder {

    @ContributesAndroidInjector(modules = [(FragmentBuildersModule::class)])
    abstract fun bindSplashActivity(): SplashActivity

    @ContributesAndroidInjector(modules = [(FragmentBuildersModule::class)])
    abstract fun bindImagePickerActivity(): ImagePickerActivity

    @ContributesAndroidInjector(modules = [(FragmentBuildersModule::class)])
    abstract fun bindLoginActivity(): LoginActivity

    @ContributesAndroidInjector(modules = [(FragmentBuildersModule::class)])
    abstract fun bindDashboardActivity(): DashboardActivity


    @ContributesAndroidInjector(modules = [(FragmentBuildersModule::class)])
    abstract fun bindFullScreenImageActivity(): FullScreenImageActivity
}
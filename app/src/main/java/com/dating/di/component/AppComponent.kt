package com.dating.di.component

import android.app.Application
import com.dating.DatingApp
import com.dating.di.builder.ActivityBuilder
import com.dating.di.module.AppModule
import com.dating.di.module.ServiceModule
import dagger.BindsInstance
import dagger.Component
import dagger.android.AndroidInjectionModule
import dagger.android.AndroidInjector
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AndroidInjectionModule::class,
        AppModule::class,
        ActivityBuilder::class,
        ServiceModule::class
    ]
)
interface AppComponent : AndroidInjector<DatingApp> {
    @Component.Builder
    interface Builder {

        @BindsInstance
        fun application(application: Application): Builder

        fun build(): AppComponent
    }
}

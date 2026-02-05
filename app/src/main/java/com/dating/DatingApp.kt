package com.dating

import android.content.Context
import androidx.multidex.MultiDexApplication
import com.androidnetworking.AndroidNetworking
import com.dating.di.component.DaggerAppComponent
import com.google.android.exoplayer2.database.StandaloneDatabaseProvider
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor
import com.google.android.exoplayer2.upstream.cache.SimpleCache
import com.google.firebase.FirebaseApp
import dagger.android.AndroidInjector
import dagger.android.DispatchingAndroidInjector
import dagger.android.HasAndroidInjector
import okhttp3.OkHttpClient
import java.io.File
import java.lang.ref.WeakReference
import javax.inject.Inject

class DatingApp : MultiDexApplication(), HasAndroidInjector {

    @Inject
    internal lateinit var androidInjector: DispatchingAndroidInjector<Any>

    @Inject
    internal lateinit var okHttpClient: OkHttpClient

    private var mInstance: DatingApp? = null

    @Synchronized
    fun getInstance(): DatingApp? {
        return mInstance
    }

    override fun onCreate() {
        super.onCreate()
        weakAppContext = WeakReference(applicationContext)
        mInstance = this
        exoPlayer()
        FirebaseApp.initializeApp(this)

        DaggerAppComponent.builder()
            .application(this)
            .build()
            .inject(this)

        AndroidNetworking.initialize(applicationContext, okHttpClient)


//        PRDownloader.initialize(this)

    }

    private fun exoPlayer() {
        // Initialize the cache of exo player
        leastRecentlyUsedCacheEvictor = LeastRecentlyUsedCacheEvictor(exoCacheSize)
        standaloneDatabaseProvider = StandaloneDatabaseProvider(this)
        simpleCache = SimpleCache(File(this.cacheDir, "livevideo"),leastRecentlyUsedCacheEvictor,standaloneDatabaseProvider)
    }

    override fun androidInjector(): AndroidInjector<Any> = androidInjector

    companion object {
        private lateinit var weakAppContext: WeakReference<Context>
        val appContext get() = weakAppContext.get()!!

        // exo player
        lateinit var simpleCache: SimpleCache
        lateinit var leastRecentlyUsedCacheEvictor: LeastRecentlyUsedCacheEvictor
        lateinit var standaloneDatabaseProvider: StandaloneDatabaseProvider
        private const val exoCacheSize: Long = 256 * 1024 * 1024 // Setting cache size to be ~ 256 MB
    }
}

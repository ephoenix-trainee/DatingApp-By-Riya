package com.dating.di.module

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.room.Room
import com.androidnetworking.interceptors.HttpLoggingInterceptor
import com.dating.BuildConfig
import com.dating.data.AppDataManager
import com.dating.data.DataManager
import com.dating.data.local.db.AppDatabase
import com.dating.data.local.db.AppDbHelper
import com.dating.data.local.db.DbHelper
import com.dating.data.local.pref.AppPreferencesHelper
import com.dating.data.local.pref.PreferencesHelper
import com.dating.data.remote.ApiHeader
import com.dating.data.remote.ApiHelper
import com.dating.data.remote.AppApiHelper
import com.dating.di.DatabaseInfo
import com.dating.di.PreferenceInfo
import com.dating.di.builder.ViewModelModule
import com.dating.utils.AppConstants
import com.dating.utils.rx.AppSchedulerProvider
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import io.reactivex.disposables.CompositeDisposable
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okio.Buffer
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module(includes = [ViewModelModule::class])
class AppModule {

    @Provides
    @Singleton
    internal fun provideContext(application: Application): Context = application

    @Provides
    @Singleton
    fun provideAppDataManager(
        appDataManager: AppDataManager
    ): DataManager = appDataManager
    @Provides
    @Singleton
    internal fun provideApiHelper(appApiHelper: AppApiHelper): ApiHelper = appApiHelper

    @Provides
    @Singleton
    fun provideApiHeader(preferencesHelper: PreferencesHelper): ApiHeader {
        return ApiHeader(preferencesHelper)
    }

    @Provides
    @Singleton
    fun provideSchedulerProvider(): SchedulerProvider =
        AppSchedulerProvider()

    @Provides
    internal fun provideCompositeDisposable(): CompositeDisposable = CompositeDisposable()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient().newBuilder()
            .connectTimeout(120, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
//            .addNetworkInterceptor(StethoInterceptor())
//            .addInterceptor { chain -> forwardNext(chain)!! }
            .addInterceptor(HttpLoggingInterceptor().setLevel(if (BuildConfig.DEBUG) (HttpLoggingInterceptor.Level.BASIC) else (HttpLoggingInterceptor.Level.NONE)))
            .build()
    }
    @Throws(IOException::class)
    fun forwardNext(chain: Interceptor.Chain): Response? {
        val request: Request = chain.request()
        Log.e("post_request", request.url().toString() + "")
//        get Response Body sent by Repositary APT calls
        if (request.body() != null){
            val oldBody = request.body()
            val buffer = Buffer()
            oldBody!!.writeTo(buffer)
            val strNewBody = buffer.readUtf8()
            Log.e("post_request_new_body", "Without encryption enabled body $strNewBody")
        }

        return chain.proceed(request)
    }

    @Provides
    @Singleton
    internal fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create(provideGson()))
        .baseUrl(BuildConfig.DOMAIN)
        .client(okHttpClient)
        .build()

    // Preferences
    @Provides
    @PreferenceInfo
    internal fun providePreferenceName(): String = AppConstants.PREF_NAME

    @Provides
    @Singleton
    internal fun providePreferencesHelper(appPreferencesHelper: AppPreferencesHelper): PreferencesHelper =
        appPreferencesHelper

    // Local Database
    @Provides
    @DatabaseInfo
    internal fun provideDbName(): String = AppConstants.DB_NAME

    @Provides
    @Singleton
    internal fun provideDbHelper(appDbHelper: AppDbHelper): DbHelper = appDbHelper

    @Provides
    @Singleton
    internal fun provideAppDatabase(@DatabaseInfo dbName: String, context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            dbName
        ).fallbackToDestructiveMigration()
//            .addMigrations(MIGRATION_1_2)
//            .allowMainThreadQueries() //TODO Remove When Going to LIVE
            .build()

//    @Provides
//    @Singleton
//    fun provideAnalyticsLogger(context: Context?): AnalyticsLogger {
//        return AnalyticsLogger(context)
//    }

    // Networking
    @Provides
    @Singleton
    internal fun provideGson(): Gson {
        return GsonBuilder().excludeFieldsWithoutExposeAnnotation().create()
    }
}
package com.dating.ui.video

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class VideoPlayerScreenFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<VideoPlayerScreenFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {

}
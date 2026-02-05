package com.dating.ui.common.fullscreen.fragment

import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.disposables.CompositeDisposable
import javax.inject.Inject

class FullScreenImageFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<FullScreenImageFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var imageList = ObservableField<List<String>>()
}
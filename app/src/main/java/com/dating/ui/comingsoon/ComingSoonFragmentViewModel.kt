package com.dating.ui.comingsoon

import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.disposables.CompositeDisposable
import javax.inject.Inject

class ComingSoonFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<ComingSoonFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var title = ObservableField<String>("")
}
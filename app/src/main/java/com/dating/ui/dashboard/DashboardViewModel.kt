package com.dating.ui.dashboard

import androidx.databinding.ObservableBoolean
import com.dating.data.DataManager
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.disposables.CompositeDisposable
import javax.inject.Inject

class DashboardViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<DashboardNavigator>(dataManager, schedulerProvider, mCompositeDisposable) {
    var isProfileSelected = ObservableBoolean(false)
    var isBottomMenuVisible = ObservableBoolean(true)
}
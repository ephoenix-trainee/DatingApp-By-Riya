    package com.dating.ui.setting.fragment

    import androidx.lifecycle.MutableLiveData
    import com.dating.data.DataManager
    import com.dating.data.model.intro.UserSettingSaveRequest
    import com.dating.ui.base.BaseViewModel
    import com.dating.utils.rx.SchedulerProvider
    import com.google.gson.Gson
    import io.reactivex.disposables.CompositeDisposable
    import io.reactivex.disposables.Disposable
    import javax.inject.Inject

    class SettingFragmentViewModel @Inject constructor(
        dataManager: DataManager,
        schedulerProvider: SchedulerProvider,
        mCompositeDisposable: CompositeDisposable
    ) : BaseViewModel<SettingFragmentNavigator>(
        dataManager,
        schedulerProvider,
        mCompositeDisposable
    ) {
        val cacheSize = MutableLiveData<String>()
        fun deleteAccount() {
            getNavigator()?.showLoading()
            val disposable: Disposable = getDataManager()
                .deleteAccount()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.log("deleteImage response>>> ${Gson().toJson(response)}")
                    getNavigator()?.hideLoading()
                    if (response.isSuccess()) {
                        getNavigator()?.accountDeleteSuccess()
                    } else {
                        getNavigator()?.showMessage(response.getMessage())
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
            mCompositeDisposable.add(disposable)
        }

        fun getStaticPages() {
//            getNavigator()?.showLoading()
            getNavigator()?.log(
                "Config request>>> "
            )
            val disposable: Disposable = getDataManager()
                .config()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "Config response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            response.response.staticPages.let {
                                it?.privacyPolicy?.let {
                                    getDataManager().savePrivacyPolicyURL(it)
                                }
                                it?.aboutUs?.let {
                                    getDataManager().saveAboutURL(it)
                                }
                                it?.termsAndCondtion?.let {
                                    getDataManager().saveTermsOfServicesURL(it)
                                }
                            }
    //                        getNavigator()?.staticPagesSuccessfully(response.response.staticPages)
                        } else {
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
            mCompositeDisposable.add(disposable)
        }

        fun userSetting() {
            getNavigator()?.showLoading()
            getNavigator()?.log(
                "UserSetting request>>> "
            )
            val disposable: Disposable = getDataManager()
                .userSetting()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "User Setting response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            response.response?.let { getNavigator()?.userSettingSuccessfully(it) }
                        } else {
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
            mCompositeDisposable.add(disposable)
        }

        fun userSettingSave(userSettingSaveRequest: UserSettingSaveRequest) {
            getNavigator()?.showLoading()
            getNavigator()?.log(
                "UserSettingSave request>>> $userSettingSaveRequest"
            )
            val disposable: Disposable = getDataManager()
                .userSettingSave(userSettingSaveRequest)
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "User SettingSave response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            //getNavigator()?.subscriptionPlanSuccessfully(response.response.subscriptionPlanList)
                        } else {
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
            mCompositeDisposable.add(disposable)
        }

    }
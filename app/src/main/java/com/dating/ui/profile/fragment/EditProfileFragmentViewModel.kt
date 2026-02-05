package com.dating.ui.profile.fragment

import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.ImageDeleteRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileUpdateRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import java.io.File
import javax.inject.Inject

class EditProfileFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<EditProfileFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var userData = ObservableField<UserData>()

    var birthYear = ObservableField<Int>()
    var birthMonth = ObservableField<Int>()
    var birthDay = ObservableField<Int>()

    var birthDate = ObservableField<String>()

    var selectedGender = ObservableField<CommonKeyValue>()
    var selectedCountry = ObservableField<CommonKeyValue>()
    var selectedLanguage = ObservableField<List<CommonKeyValue>>()
    var selectedLanguageString = ObservableField<String>()

    fun profileUpdate(profileUpdateRequest: ProfileUpdateRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Profile UPDATE request>>> $profileUpdateRequest"
        )
        val disposable: Disposable = getDataManager()
            .profileUpdate(profileUpdateRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Profile UPDATE response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.profileUpdateSuccess(
                            response.response
                        )
                        getNavigator()?.showMessage(response.getMessage())
//                        getNavigator()?.navigateToNextScreen()
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun uploadImage(
        file: List<File>,
    ) {
        getNavigator()?.log("uploadImage>> ${Gson().toJson(file)}")
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .uploadImages(file = file)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.log("uploadFile response>>> ${Gson().toJson(response)}")
                getNavigator()?.hideLoading()
                if (response.isSuccess()) {
                    getNavigator()?.onImageUploadSuccess(null)
                } else {
                    getNavigator()?.showMessage(response.getMessage())
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun deleteImage(
        image: String,
    ) {
        getNavigator()?.log("deleteImage>> $image")
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .deleteImage(ImageDeleteRequest(imageName = image))
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.log("uploadFile response>>> ${Gson().toJson(response)}")
                getNavigator()?.hideLoading()
                if (response.isSuccess()) {
                    getNavigator()?.imageDeleteSuccess()
                } else {
                    getNavigator()?.showMessage(response.getMessage())
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun profile() {
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .profile()
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Profile response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.profileSuccess(
                            response.response
                        )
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
package com.dating.ui.profile.fragment

import android.net.Uri
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.ActivityPhotos
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileUpdateRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.FragmentEditProfileBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.CommonSingleSelectNewDialog
import com.dating.ui.common.DatePickerFragment
import com.dating.ui.common.EditBioDialog
import com.dating.ui.common.EditNameDialog
import com.dating.ui.common.ImagePickerActivity
import com.dating.ui.profile.fragment.adapter.EditAddPhotoAdapter
import com.dating.ui.profile.fragment.adapter.EditAddPhotoAdapter.OnItemClickListener
import com.dating.utils.AppConstants
import com.dating.utils.CommonUtils
import com.dating.utils.DateTimeUtils
import com.dating.utils.extensions.hide
import com.dating.utils.extensions.visible
import java.io.File
import java.util.Calendar

class EditProfileFragment :
    BaseFragment<FragmentEditProfileBinding, EditProfileFragmentViewModel>(),
    EditProfileFragmentNavigator, OnItemClickListener,
    CommonSingleSelectNewDialog.OnDialogCommonSingleItemSelectedListener,
    ImagePickerActivity.PickerResultListener, EditNameDialog.OnDialogActionListener,
    DatePickerFragment.DateSelectListener, EditBioDialog.OnDialogActionListener {

    private val viewModelInstance: EditProfileFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentEditProfileBinding? = null

    private lateinit var editAddPhotoAdapter: EditAddPhotoAdapter
    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_edit_profile

    override fun getViewModel(): EditProfileFragmentViewModel = viewModelInstance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments?.containsKey(AppConstants.EXTRAS.USER_DATA) == true) {
            val userData = arguments?.getSerializable(AppConstants.EXTRAS.USER_DATA) as UserData?
            userData?.let {
                getViewModel().userData.set(it)
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.transparent)
        init()
        toolbar()
        clickListener()
        handleBackPress()
    }


    private fun init() {
        editAddPhotoAdapter = EditAddPhotoAdapter(ArrayList(), null)
        mViewBinding?.rvPhotos?.adapter = editAddPhotoAdapter

        setUserData()
    }

    private fun setUserData() {
        getViewModel().userData.get()?.let { user ->
            if (!TextUtils.isEmpty(user.name)) {
                mViewBinding?.tvNickName?.setText(user.name)
            } else {
                log("Name is empty or null")
            }

            if (!TextUtils.isEmpty(user.gender)) {
                getViewModel().getGenderList()
                    .find { commonKeyValue -> commonKeyValue.value == user.gender.toString() }
                    .let { value ->
                        getViewModel().selectedGender.set(value)
                    }
//                mViewBinding?.tvGender?.setText(it.gender)
            } else {
                log("Gender is empty or null")
            }
            if (!TextUtils.isEmpty(user.country)) {
                getViewModel().getCountryList()
                    .find { commonKeyValue -> commonKeyValue.value == user.country.toString() }
                    .let { value ->
                        getViewModel().selectedCountry.set(value)
                    }
//                mViewBinding?.tvGender?.setText(it.gender)
            } else {
                log("Gender is empty or null")
            }

            if (!TextUtils.isEmpty(user.birthDate)) {
                getViewModel().birthDate.set(user.birthDate)
//                getViewModel().birthDate.set(it.birthDate?.let { it1 ->
//                    DateTimeUtils.getDateFromDateFormatToTODateFormat(
//                        it1,
//                        dateFormatFrom = DateTimeUtils.dateFormatServer_YYYY_MM_DD,
//                        dateFormatTo = DateTimeUtils.dateFormatYYYY_MM_DD
//                    )
//                })
//                mViewBinding?.tvBirthdayDate?.setText(it.birthDate)
            } else {
                log("birthDate is empty or null")
            }

            if (!TextUtils.isEmpty(user.language.toString())) {
                val languages = getViewModel().getLanguageList()
                languages.forEach { value ->
                    if (user.language.toString().contains(value.text)) {
                        value.isSelected = true
                    }
                }.apply {
                    getViewModel().selectedLanguage.set(languages)
                }
                getViewModel().selectedLanguageString.set(user.language)
//                mViewBinding?.tvLanguage?.setText(it.language.toString())
            } else {
                log("Language is empty or null")
            }
            if (!TextUtils.isEmpty(user.about)) {
                mViewBinding?.tvBio?.setText(user.about)
            } else {
                log("Bio is empty or null")
            }
            if (user.getOtherPhotos?.isNotEmpty() == true) {
                user.getOtherPhotos?.let { photos ->
                    var photoList = ArrayList<ActivityPhotos>()
                    photos.forEach { photo ->
                        photoList.add(
                            ActivityPhotos(
                                id = photo.id ?: 0,
                                url = photo.imageUrl,
                                name = photo.name,
                                uri = null
                            )
                        )
                    }.apply {
                        editAddPhotoAdapter.data = photoList
                    }
                }
            } else {
                log("Bio is empty or null")
            }
        }
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.edit_profile)
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding?.ivDelete?.setOnClickListener {
            val selectedPhotos = editAddPhotoAdapter.data.filter { it.isSelected }
            if (selectedPhotos.isNotEmpty()) {
//                val deletePhoto = selectedPhotos.joinToString(",") { it.name.toString() }
                val deletePhoto = selectedPhotos[0].name
                deletePhotoAlert(deletePhoto)
//                onDeletePhotoPress(photo, position)
//                selectedPhotos.forEach { photo ->
//                    val position = editAddPhotoAdapter.data.indexOf(photo)
//                    onDeletePhotoPress(photo, position)
//
//                }

            } else {
                showMessage("No photos selected for deletion")
            }
        }
        mViewBinding?.ivAddPhoto?.setOnClickListener {
            if (editAddPhotoAdapter.itemCount < 8) {
                onAddPhotoPress()
            } else {
                showMessage("You can upload a maximum of 8 Images")
            }
        }

        mViewBinding?.tvNickName?.setOnClickListener {
            showEditNamePopup()
        }
        mViewBinding?.ivProfile?.setOnClickListener {
            CommonUtils.showZoomImage(
                requireActivity(),
                getViewModel().userData.get()?.profilePicUrl
            )
        }
        mViewBinding?.tvGender?.setOnClickListener {
            showGenderDialog()
        }
        mViewBinding?.tvLanguage?.setOnClickListener {
            showLanguageDialog()
        }
        mViewBinding?.tvCountry?.setOnClickListener {
            showCountryDialog()
        }

        mViewBinding?.tvBirthdayDate?.setOnClickListener {
            selectDOB()
        }

        mViewBinding?.tvBio?.setOnClickListener {
            showEditBioPopUp()
        }
    }

    private fun onAddPhotoPress() {
        ImagePickerActivity.showImageChooser(requireActivity(), this)
    }

    private fun showEditNamePopup() {
        val dialog = EditNameDialog(
            requireActivity(),
            mViewBinding?.tvNickName?.text.toString(),
        )
        dialog.setListener(this)
        dialog.show()
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    private fun showEditBioPopUp() {
        val dialog = EditBioDialog(
            requireActivity(),
            mViewBinding?.tvBio?.text.toString(),
        )
        dialog.setListener(this)
        dialog.show()
    }

    private fun showGenderDialog() {
        val list = getViewModel().getGenderList()
        val dialog = CommonSingleSelectNewDialog(
            requireActivity(),
            isMultiSelection = false,
            list,
            getViewModel().selectedGender.get(),
            this,
            forWhom = AppConstants.FROM.GENDER
        )
        dialog.show()
    }

    private fun showCountryDialog() {
        val list = getViewModel().getCountryList()
        val dialog = CommonSingleSelectNewDialog(
            requireActivity(),
            isMultiSelection = false,
            list,
            getViewModel().selectedCountry.get(),
            this,
            forWhom = AppConstants.FROM.COUNTRY
        )
        dialog.show()
    }

    private fun showLanguageDialog() {
        val list = getViewModel().getLanguageList()
        list.forEach { commonKeyValue ->
            if (getViewModel().userData.get()?.language.toString().contains(commonKeyValue.text)) {
                commonKeyValue.isSelected = true
            }
        }
        val dialog = CommonSingleSelectNewDialog(
            requireActivity(),
            isMultiSelection = true,
            list,
            selectedModel = null,
            this,
            forWhom = AppConstants.FROM.LANGUAGE
        )
        dialog.show()
    }


    override fun fetchNickName(nickName: String) {
        getViewModel().userData.get()?.let {
            it.name = nickName
            updateProfileApi(it)
        }
    }

    override fun fetchBio(bio: String) {
        getViewModel().userData.get()?.let {
            it.about = bio
            updateProfileApi(it)
        }
    }

    private fun onDeletePhotoPress(data: ActivityPhotos, position: Int) {
        if (data.url != null) {
            deletePhotoAlert(data.url)
        } else {
            editAddPhotoAdapter.data.remove(data)
            editAddPhotoAdapter.notifyItemRemoved(position)
            if (editAddPhotoAdapter.data.isEmpty()) {
                mViewBinding?.rvPhotos?.hide()
            } else {
                mViewBinding?.rvPhotos?.visible()
            }
        }
    }

    private fun deletePhotoAlert(deletePhoto: String?) {
        val alertDialog = AlertDialog.Builder(requireActivity(), R.style.AlertDialogTheme).create()
        alertDialog.setMessage(resources.getString(R.string.delete_image_message))
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE, resources.getString(R.string.cancel)
        ) { dialog, which -> }
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE, resources.getString(R.string.delete)
        ) { dialog, which ->
            run {
                deletePhoto?.let { getViewModel().deleteImage(it) }
            }
        }
        alertDialog.show()
    }

    override fun onCommonDialogSingleItemSelected(
        forWhom: String?, position: Int, selectedData: CommonKeyValue
    ) {
        when (forWhom) {
            AppConstants.FROM.GENDER -> {
                getViewModel().selectedGender.set(selectedData)
                val userData = getViewModel().userData.get()
                userData?.gender = selectedData.value
                updateProfileApi(userData)
            }

            AppConstants.FROM.COUNTRY -> {
                getViewModel().selectedCountry.set(selectedData)
                val userData = getViewModel().userData.get()
                userData?.country = selectedData.value
                updateProfileApi(userData)
            }
        }
    }

    override fun onCommonDialogItemSelected(
        forWhom: String?, selectedDataList: List<CommonKeyValue>
    ) {
        when (forWhom) {
            AppConstants.FROM.LANGUAGE -> {
                getViewModel().selectedLanguage.set(selectedDataList)
                getViewModel().selectedLanguageString.set(selectedDataList.joinToString(", ") { it.value })
                val userData = getViewModel().userData.get()
                updateProfileApi(userData)
            }
        }
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }

    private fun updateProfileApi(userData: UserData?) {
        userData?.let {
            val profileUpdateRequest = ProfileUpdateRequest().apply {
                name = it.name
                email = getViewModel().getDataManager().getEmailId()
                about = it.about
                gender = it.gender
                birth_date = it.birthDate
                language = getViewModel().selectedLanguageString.get()
                country = it.country
                profile_pic = it.profilePic
            }
            getViewModel().profileUpdate(profileUpdateRequest)
        }
    }

    override fun navigateToNextScreen() {

    }

    override fun profileUpdateSuccess(userData: UserData) {
        userData?.let {
            mViewBinding?.tvNickName?.setText(userData.name)
            mViewBinding?.tvGender?.setText(userData.gender)
            mViewBinding?.tvLanguage?.setText(userData.language.toString())
            mViewBinding?.tvBio?.setText(userData.about)
            mViewBinding?.tvBirthdayDate?.setText(userData.birthDate)
        }
    }


    override fun onImageAvailable(imagePath: Uri?) {
        log("Url: $imagePath")
        editAddPhotoAdapter.data.add(
            ActivityPhotos(
                id = 0, url = null, name = null, uri = imagePath
            )
        ).apply { editAddPhotoAdapter.notifyItemInserted(editAddPhotoAdapter.data.size - 1) }
        val photoList = editAddPhotoAdapter.data
        val uriList = java.util.ArrayList<File>()
        photoList.forEach { activityPhotos ->
            activityPhotos.let {
                if (activityPhotos.uri != null) {
                    activityPhotos.uri?.path?.let { File(it) }?.let { uriList.add(it) }
                }
            }
        }.also {
            getViewModel().uploadImage(uriList)
        }

        if (editAddPhotoAdapter.data.isEmpty()) {
            mViewBinding?.rvPhotos?.hide()
        } else {
            mViewBinding?.rvPhotos?.visible()
        }
    }

    override fun onError() {
        showMessage("Image upload failed")
    }


    private fun selectDOB() {
        val preSelectedCal = Calendar.getInstance()
        if (getViewModel().birthYear.get() != null) {
            preSelectedCal[Calendar.YEAR] = getViewModel().birthYear.get()!!
            preSelectedCal[Calendar.MONTH] = getViewModel().birthMonth.get()!! - 1
            preSelectedCal[Calendar.DAY_OF_MONTH] = getViewModel().birthDay.get()!!
        } else {
            preSelectedCal[Calendar.YEAR] = preSelectedCal[Calendar.YEAR] - 20
        }
        val newFragment: DialogFragment = DatePickerFragment(
            isSetCurrentDateMaxDate = true,
            dateSelectListener = this,
            forWhom = AppConstants.FROM.BIRTH_DATE,
            preSelectedCal = preSelectedCal
        )
        newFragment.show(requireActivity().supportFragmentManager, "datePicker")
    }


    override fun onDateSet(year: Int, month: Int, day: Int, forWhom: String) {
        when (forWhom) {
            AppConstants.FROM.BIRTH_DATE -> {
                getViewModel().birthYear.set(year)
                getViewModel().birthMonth.set(month)
                getViewModel().birthDay.set(day).also {
                    getViewModel().birthDate.set(
                        DateTimeUtils.getDateFromDateFormatToTODateFormat(
                            strDate = "${getViewModel().birthYear.get()} ${getViewModel().birthMonth.get()} ${getViewModel().birthDay.get()}",
                            dateFormatFrom = DateTimeUtils.dateFormatYYYYMMDD,
                            dateFormatTo = DateTimeUtils.dateFormatYYYY_MM_DD
                        )
                    )
                    mViewBinding?.tvBirthdayDate?.text = getViewModel().birthDate.get()

                    // Get the current user data from arguments
                    val userData =
                        arguments?.getSerializable(AppConstants.EXTRAS.USER_DATA) as? UserData
                    userData?.let {
                        // Update the user's birth date in the user data object
                        it.birthDate = getViewModel().birthDate.get()

                        // Call the updateProfileApi() method to send the updated data to the API
                        updateProfileApi(userData)
                    }

                }
            }
        }
    }

    override fun onImageUploadSuccess(imageUrl: String?) {
    }

    override fun imageDeleteSuccess() {
        getViewModel().profile()
    }

    override fun profileSuccess(data: UserData) {
        getViewModel().userData.set(data).also {
            setUserData()
        }
    }
}
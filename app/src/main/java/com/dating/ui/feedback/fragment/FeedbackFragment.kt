package com.dating.ui.feedback.fragment


import android.net.Uri
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.ActivityPhotos
import com.dating.data.model.intro.FeedbackRequest
import com.dating.data.model.login.SetPasswordRequest
import com.dating.databinding.FragmentEditProfileBinding
import com.dating.databinding.FragmentFeedbackBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.ImagePickerActivity
import com.dating.ui.feedback.fragment.adapter.AddPhotoListAdapter
import com.dating.utils.extensions.hide
import com.dating.utils.extensions.visible
import java.io.File

class FeedbackFragment : BaseFragment<FragmentFeedbackBinding, FeedbackFragmentViewModel>(),
    FeedbackFragmentNavigator, ImagePickerActivity.PickerResultListener{

    private val viewModelInstance: FeedbackFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentFeedbackBinding? = null


    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_feedback

    override fun getViewModel(): FeedbackFragmentViewModel = viewModelInstance

    private lateinit var addPhotoAdapter: AddPhotoListAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white ,true)
        toolbar()
        clickListener()
        setupRecyclerView()
        handleBackPress()
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.feedback)
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }
    private fun clickListener() {
        mViewBinding?.ivAddPhotos?.setOnClickListener {
                ImagePickerActivity.showImageChooser(requireActivity(), this)
        }
        mViewBinding?.btnSubmit?.setOnClickListener {
            validateDataAndCallAPI()
        }

    }

    private fun validateDataAndCallAPI() {
        val message = mViewBinding?.etIssueDetails?.text.toString().trim()
        val contactDetails = mViewBinding?.etContactInformation?.text.toString().trim()
        val imagePath = if (addPhotoAdapter.data.isNotEmpty()) {
            addPhotoAdapter.data[0].uri.toString()
        } else {
            null
        }
        if (TextUtils.isEmpty(message)) {
            showMessage("Please Enter Issue Details.")
        }else if (TextUtils.isEmpty(contactDetails)){
            showMessage("Please Enter Contact number or Email.")
        } else {
            getViewModel().feedback(FeedbackRequest(message = message, image = imagePath.toString() ,contactDetails = contactDetails))
        }
    }
    override fun clearFields() {
        mViewBinding?.etIssueDetails?.setText("")

        addPhotoAdapter.data.clear()
        addPhotoAdapter.notifyDataSetChanged()

        mViewBinding?.etContactInformation?.setText("")
    }


    private fun setupRecyclerView() {
        val photoList = ArrayList<ActivityPhotos>()
        addPhotoAdapter = AddPhotoListAdapter(photoList, null)
        mViewBinding?.rvPhotos?.adapter = addPhotoAdapter
        log("photoList: $photoList")

    }


    override fun onBack() {
        mNavController!!.navigateUp()
    }

    override fun onImageAvailable(imagePath: Uri?) {
        log("Url: $imagePath")
        addPhotoAdapter.data.add(ActivityPhotos(id = 0, url = null,name = null, uri = imagePath))
            .apply { addPhotoAdapter.notifyItemInserted(addPhotoAdapter.data.size - 1) }

        val photoList = addPhotoAdapter.data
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

        if (addPhotoAdapter.data.isEmpty()) {
            mViewBinding?.rvPhotos?.hide()
        } else {
            mViewBinding?.rvPhotos?.visible()
        }
    }

    override fun onImageUploadSuccess(imageUrl: String?) {

    }

    override fun onError() {
        showMessage("Image upload failed")
    }
    override fun navigateToNextScreen() {

    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

}
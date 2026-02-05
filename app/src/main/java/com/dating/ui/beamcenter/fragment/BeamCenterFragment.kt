package com.dating.ui.beamcenter.fragment


import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.product.Products
import com.dating.databinding.FragmentBeamCenterBinding
import com.dating.databinding.FragmentEditProfileBinding
import com.dating.databinding.FragmentFeedbackBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.beamcenter.fragment.adapter.ConvertsToGemsListAdapter
import com.dating.ui.explore.fragment.adapter.ExploreListAdapter
import com.dating.utils.extensions.visible

class BeamCenterFragment : BaseFragment<FragmentBeamCenterBinding, BeamCenterFragmentViewModel>(),
    BeamCenterFragmentNavigator,ConvertsToGemsListAdapter.OnItemClickListener{

    private val viewModelInstance: BeamCenterFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentBeamCenterBinding? = null

    private lateinit var convertToGemsListAdapter: ConvertsToGemsListAdapter

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_beam_center

    override fun getViewModel(): BeamCenterFragmentViewModel = viewModelInstance


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white ,true)
        getViewModel().productList()
        toolbar()
        clickListener()
        handleBackPress()
        setupRecycleView()
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.ivQuestionMark.visible()
        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.beam_center)
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }
    private fun setupRecycleView(){
        convertToGemsListAdapter = ConvertsToGemsListAdapter(ArrayList(), this)
        mViewBinding?.rvconvertToGems?.adapter = convertToGemsListAdapter
    }
    private fun clickListener() {

    }


    override fun onBack() {
        mNavController!!.navigateUp()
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


    override fun productListFetchSuccessfully(productList: List<Products>?) {
        if (productList != null) {
            convertToGemsListAdapter.data = productList
        }
    }


}
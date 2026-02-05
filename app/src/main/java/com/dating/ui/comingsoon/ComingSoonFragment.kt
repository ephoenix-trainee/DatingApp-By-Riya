package com.dating.ui.comingsoon

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.databinding.FragmentComingSoonBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.dating.utils.extensions.visible


class ComingSoonFragment :
    BaseFragment<FragmentComingSoonBinding, ComingSoonFragmentViewModel>(),
    ComingSoonFragmentNavigator {

    private val viewModelInstanceCategory: ComingSoonFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentComingSoonBinding? = null
    override fun getBindingVariable(): Int = BR.viewModel

    override fun getLayoutId(): Int = R.layout.fragment_coming_soon

    override fun getViewModel(): ComingSoonFragmentViewModel = viewModelInstanceCategory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            if (arguments?.containsKey(AppConstants.EXTRAS.TITLE) == true) {
                getViewModel().title.set(arguments?.getString(AppConstants.EXTRAS.TITLE))
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setStatusBarColor(R.color.lightBg)
        mViewBinding = getViewDataBinding()
        viewModelInstanceCategory.setNavigator(this)

        toolbar()
        handleBackPress()
        clickListener()
        init()
    }

    private fun init() {
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBack.visible()
        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }

    private fun clickListener() {
    }
}
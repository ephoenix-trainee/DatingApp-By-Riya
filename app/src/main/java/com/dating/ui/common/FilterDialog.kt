package com.dating.ui.common

import android.content.Context
import android.widget.FrameLayout
import com.dating.R
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.LayoutFilterBinding
import com.dating.utils.AppConstants
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog

class FilterDialog(
    private val mActivity: Context,
    private val minAge: Int? = AppConstants.DefaultValues.MIN_AGE,
    private val maxAge: Int? = AppConstants.DefaultValues.MAX_AGE,
    private val countryList: List<CommonKeyValue>? = ArrayList(),
    private var selectedCountry: CommonKeyValue? = null,
    val listener: OnDialogSelectActivityFeelListener? = null
) : BottomSheetDialog(mActivity, R.style.BottomSheetDialogStyle),
    CommonSingleSelectNewDialog.OnDialogCommonSingleItemSelectedListener {
    private var bindingSheet: LayoutFilterBinding? = null

    override fun show() {
        super.show()
        val bottomSheet =
            findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
        if (bottomSheet != null) {
            BottomSheetBehavior.from(bottomSheet).state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    init {
        this.bindingSheet =
            LayoutFilterBinding.inflate(this.layoutInflater, null, false)
        bindingSheet?.root?.let { this.setContentView(it) }
        setData()
    }

    private fun setData() {
        bindingSheet?.sbAge?.currentMinValue = minAge ?: 0
        bindingSheet?.sbAge?.currentMaxValue = maxAge ?: 0
        setCountry()
        bindingSheet?.imgClose?.setOnClickListener { dismiss() }
        bindingSheet?.tvCountry?.setOnClickListener { showCountryDialog() }
        bindingSheet?.btnApply?.setOnClickListener {
            bindingSheet?.sbAge?.let {
                listener?.onFilterApply(
                    it.currentMinValue, it.currentMaxValue, selectedCountry
                )
            }
            dismiss()
        }
    }

     private fun showCountryDialog() {
        val dialog = CommonSingleSelectNewDialog(
            mActivity,
            isMultiSelection = false,
            countryList!!,
            selectedCountry,
            this,
            forWhom = AppConstants.FROM.COUNTRY
        )
        dialog.show()
    }


    interface OnDialogSelectActivityFeelListener {
        fun onFilterApply(minAge: Int, maxAge: Int, selectedCountry: CommonKeyValue?)
    }

    override fun onCommonDialogSingleItemSelected(
        forWhom: String?,
        position: Int,
        selectedData: CommonKeyValue
    ) {
        this.selectedCountry = selectedData
        setCountry()
    }

    private fun setCountry() {
        bindingSheet!!.tvCountry.text = selectedCountry?.text ?: ""
    }

    override fun onCommonDialogItemSelected(
        forWhom: String?,
        selectedDataList: List<CommonKeyValue>
    ) {
        TODO("Not yet implemented")
    }
}
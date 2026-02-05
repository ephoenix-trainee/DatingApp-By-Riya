package com.dating.ui.common

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.widget.FrameLayout
import com.dating.R
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.CommanDialogListBinding
import com.dating.ui.common.adapter.SingleSelectionCommonAdapter
import com.dating.utils.AppConstants
import com.dating.utils.extensions.hide
import com.dating.utils.extensions.invisible
import com.dating.utils.extensions.onClick
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.dating.utils.extensions.visible

class CommonSingleSelectNewDialog(
    context: Context,
    private val isMultiSelection: Boolean = false,
    private val list: List<CommonKeyValue>,
    private val selectedModel: CommonKeyValue? = null,
    val listener: OnDialogCommonSingleItemSelectedListener? = null,
    private var forWhom: String? = null
) : BottomSheetDialog(context, R.style.BottomSheetDialogStyle),
    SingleSelectionCommonAdapter.OnItemClickListener {
    private var bindingSheet: CommanDialogListBinding? = null
    private var listAdapter: SingleSelectionCommonAdapter? = null
    override fun show() {
        super.show()
        val bottomSheet =
            findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
        if (bottomSheet != null) {
            BottomSheetBehavior.from(bottomSheet).state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    init {
        this.bindingSheet = CommanDialogListBinding.inflate(this.layoutInflater, null, false)
        bindingSheet?.root?.let { this.setContentView(it) }
        setData()
    }

    private fun setData() {
        when (forWhom) {
            AppConstants.FROM.COUNTRY -> {
                bindingSheet?.tvTitle?.text = context.getString(R.string.country)
            }

            AppConstants.FROM.BLOCK -> {
                bindingSheet?.tvTitle?.text = context.getString(R.string.block)
            }


            AppConstants.FROM.CATEGORY -> {
                bindingSheet?.tvTitle?.text = context.getString(R.string.school_category)
            }

            AppConstants.FROM.GENDER -> {
                bindingSheet?.tvTitle?.text = context.getString(R.string.gender)
            }

            AppConstants.FROM.LANGUAGE -> {
                bindingSheet?.tvTitle?.text = context.getString(R.string.language)
            }

            else -> {
                bindingSheet?.tvTitle?.invisible()
            }
        }
        bindingSheet?.ivClose?.onClick { dismiss() }
        if (isMultiSelection) {
            bindingSheet?.btnDone?.visible()
            bindingSheet?.btnDone?.setOnClickListener {
                val filtered = list.filter { it.isSelected }
                listener?.onCommonDialogItemSelected(forWhom, filtered)
                dismiss()
            }
        }
        if (!isMultiSelection) {
            list.map { it.isSelected = false }
            if (selectedModel != null) {
                val index = list.indexOfFirst { it.value === selectedModel.value }
                if (index > -1) {
                    list[index].isSelected = true
                }
            }
        }
        listAdapter = SingleSelectionCommonAdapter(list, isMultiSelection = isMultiSelection, this)
        bindingSheet?.rvList?.adapter = listAdapter
        bindingSheet!!.cvSearch.hide()
        bindingSheet!!.etSearchView.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun afterTextChanged(editable: Editable) {
                filter(editable.toString())
            }
        })
    }

    private fun filter(searchString: String) {
        listAdapter!!.filter.filter(searchString)
    }

    interface OnDialogCommonSingleItemSelectedListener {
        fun onCommonDialogSingleItemSelected(
            forWhom: String?, position: Int, selectedData: CommonKeyValue
        )

        fun onCommonDialogItemSelected(
            forWhom: String?, selectedDataList: List<CommonKeyValue>
        )
    }

    override fun onItemCLick(position: Int, data: CommonKeyValue) {
        listener?.onCommonDialogSingleItemSelected(forWhom, position, data)
        dismiss()
    }

    override fun onSelectedItemCLick(dataList: List<CommonKeyValue>) {
        dismiss()
    }
}
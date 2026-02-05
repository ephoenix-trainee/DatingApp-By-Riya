package com.dating.ui.common

import android.content.Context
import android.text.TextUtils
import android.widget.FrameLayout
import androidx.databinding.DataBindingUtil
import com.dating.R
import com.dating.databinding.DialogAskEmailIdBinding
import com.dating.utils.extensions.onClick
import com.dating.utils.extensions.visible
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog

class AskEmailIdDialog(
    private val mActivity: Context,
    private var lastEmailId: String? = null,

) : BottomSheetDialog(
    mActivity, R.style.BottomSheetDialogStyle
){
    private var bindingSheet: DialogAskEmailIdBinding? = null
    var onDialogActionListener: OnDialogActionListener? = null
    fun setListener(listener: OnDialogActionListener) {
        this.onDialogActionListener = listener
    }

    override fun show() {
        
        super.show()
        val bottomSheet =
            findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
        if (bottomSheet != null) {
            BottomSheetBehavior.from(bottomSheet).state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    init {
        this.bindingSheet = DataBindingUtil.inflate(this.layoutInflater,R.layout.dialog_ask_email_id,null,false)
        this.setContentView(bindingSheet!!.root)
        setData()
    }

    private fun setData() {
        if (!TextUtils.isEmpty(lastEmailId)){
            bindingSheet?.etEmail?.setText(lastEmailId)
        }
        bindingSheet?.ivClose?.visible()
        bindingSheet?.ivClose?.onClick {
            dismiss()
        }

        bindingSheet?.btnFetchDetail?.setOnClickListener {
            val emailId = bindingSheet?.etEmail?.text.toString().trim()
            if (TextUtils.isEmpty(emailId)){
                bindingSheet?.etEmail?.error = "Please enter Email id"
                return@setOnClickListener
            }else if (onDialogActionListener != null) {
                onDialogActionListener?.fetchEmailIdCall(emailId)
                dismiss()
            }
        }

    }

    interface OnDialogActionListener {
        fun fetchEmailIdCall(emailId: String)
    }
}
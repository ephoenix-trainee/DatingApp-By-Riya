package com.dating.ui.common

import android.content.Context
import android.text.TextUtils
import android.widget.FrameLayout
import androidx.databinding.DataBindingUtil
import com.dating.R
import com.dating.databinding.DialogAskEmailIdBinding
import com.dating.databinding.DialogAskLoginSignupBinding
import com.dating.utils.extensions.onClick
import com.dating.utils.extensions.visible
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog

class AskLoginSignUpDialog(
    private val mActivity: Context,

) : BottomSheetDialog(
    mActivity, R.style.BottomSheetDialogStyle
){
    private var bindingSheet: DialogAskLoginSignupBinding? = null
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
        this.bindingSheet = DataBindingUtil.inflate(this.layoutInflater,R.layout.dialog_ask_login_signup,null,false)
        this.setContentView(bindingSheet!!.root)
        setData()
    }

    private fun setData() {

        bindingSheet?.ivClose?.visible()
        bindingSheet?.ivClose?.onClick {
            dismiss()
        }
        bindingSheet?.btnBack?.onClick {
            dismiss()
        }
        bindingSheet?.btnLogin?.onClick {
            onDialogActionListener?.onLoginClicked()
            dismiss()
        }

    }

    interface OnDialogActionListener {
        fun onLoginClicked()
    }
}
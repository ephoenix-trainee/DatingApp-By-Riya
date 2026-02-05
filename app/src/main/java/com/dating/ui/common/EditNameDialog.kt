package com.dating.ui.common

import android.content.Context
import android.text.TextUtils
import android.util.Log
import android.widget.FrameLayout
import androidx.databinding.DataBindingUtil
import com.dating.R
import com.dating.utils.extensions.onClick
import com.dating.utils.extensions.visible
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.dating.BuildConfig
import com.dating.databinding.DialogEditNameBinding

class EditNameDialog(
    private val mActivity: Context,
    private var lastNicKNameId: String? = null,

) : BottomSheetDialog(
    mActivity, R.style.BottomSheetDialogStyle
){
    private var bindingSheet: DialogEditNameBinding? = null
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
        this.bindingSheet = DataBindingUtil.inflate(this.layoutInflater,R.layout.dialog_edit_name,null,false)
        this.setContentView(bindingSheet!!.root)
        setData()
    }

    private fun setData() {
        if (!TextUtils.isEmpty(lastNicKNameId)){
            bindingSheet?.etName?.setText(lastNicKNameId)
            Log.d("EditNameDialog", "Last Nickname: $lastNicKNameId")
        }
        bindingSheet?.ivClose?.visible()
        bindingSheet?.ivClose?.onClick {
            dismiss()
        }

        bindingSheet?.btnUpdateName?.setOnClickListener {
            val nickName = bindingSheet?.etName?.text.toString().trim()
            if (TextUtils.isEmpty(nickName)){
                bindingSheet?.etName?.error = "Please Enter Name"
                return@setOnClickListener
            }else if (onDialogActionListener != null) {
                onDialogActionListener?.fetchNickName(nickName)
                dismiss()
            }
        }

    }

    interface OnDialogActionListener {
        fun fetchNickName(nickName: String)
    }
}
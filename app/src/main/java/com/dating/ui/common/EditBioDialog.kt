package com.dating.ui.common

import android.content.Context
import android.text.TextUtils
import android.widget.FrameLayout
import androidx.databinding.DataBindingUtil
import com.dating.R
import com.dating.utils.extensions.onClick
import com.dating.utils.extensions.visible
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.dating.BuildConfig
import com.dating.databinding.DialogEditBioBinding
import com.dating.databinding.DialogEditNameBinding

class EditBioDialog(
    private val mActivity: Context,
    private var lastBio: String? = null,

) : BottomSheetDialog(
    mActivity, R.style.BottomSheetDialogStyle
){
    private var bindingSheet: DialogEditBioBinding? = null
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
        this.bindingSheet = DataBindingUtil.inflate(this.layoutInflater,R.layout.dialog_edit_bio,null,false)
        this.setContentView(bindingSheet!!.root)
        setData()
    }

    private fun setData() {
        if (!TextUtils.isEmpty(lastBio)){
            bindingSheet?.etBio?.setText(lastBio)
        }
        bindingSheet?.ivClose?.visible()
        bindingSheet?.ivClose?.onClick {
            dismiss()
        }

        bindingSheet?.btnUpdateBio?.setOnClickListener {
            val bio = bindingSheet?.etBio?.text.toString().trim()
            if (TextUtils.isEmpty(bio)){
                bindingSheet?.etBio?.error = "Please Enter Bio"
                return@setOnClickListener
            }else if (onDialogActionListener != null) {
                onDialogActionListener?.fetchBio(bio)
                dismiss()
            }
        }

    }

    interface OnDialogActionListener {
        fun fetchBio(bio: String)
    }
}
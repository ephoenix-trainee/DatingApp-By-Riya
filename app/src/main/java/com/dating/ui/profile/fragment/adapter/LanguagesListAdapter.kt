package com.dating.ui.profile.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.ProfileInfo
import com.dating.data.model.intro.response.Languages
import com.dating.databinding.ListItemLanguagesBinding
import com.dating.databinding.ListItemMsgBinding
import com.dating.databinding.ListItemProfileImagesBinding

class LanguagesListAdapter(
    private var listMsg: List<Languages>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<LanguagesListAdapter.ViewHolder>() {
    interface OnItemClickListener {
//        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<Languages>
        get() = listMsg
        set(data) {
            listMsg = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemLanguagesBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_languages, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listMsg[position]
        holder.itemBinding.profileInfo = data
        Log.d("MessageListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listMsg.size
    }

    override fun getItemId(position: Int): Long {
        return listMsg[position].language?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemLanguagesBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
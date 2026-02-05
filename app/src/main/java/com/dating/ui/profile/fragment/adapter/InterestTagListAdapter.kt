package com.dating.ui.profile.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.ProfileInfo
import com.dating.data.model.intro.response.Languages
import com.dating.data.model.intro.response.Tags
import com.dating.databinding.ListItemInterestTagsBinding
import com.dating.databinding.ListItemLanguagesBinding
import com.dating.databinding.ListItemMsgBinding
import com.dating.databinding.ListItemProfileImagesBinding

class InterestTagListAdapter(
    private var listTag: List<Tags>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<InterestTagListAdapter.ViewHolder>() {
    interface OnItemClickListener {
//        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<Tags>
        get() = listTag
        set(data) {
            listTag = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemInterestTagsBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_interest_tags, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listTag[position]
        holder.itemBinding.profileInfo = data
        Log.d("InterestTagsListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listTag.size
    }

    override fun getItemId(position: Int): Long {
        return listTag[position].tags?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemInterestTagsBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
package com.dating.ui.like.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.LikeInfo
import com.dating.databinding.ListItemILikeBinding
import com.dating.databinding.ListItemLikeMeBinding

class LikeMeListAdapter(
    private var listMsg: List<LikeInfo>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<LikeMeListAdapter.ViewHolder>() {
    interface OnItemClickListener {
//        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<LikeInfo>
        get() = listMsg
        set(data) {
            listMsg = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemLikeMeBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_like_me, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listMsg[position]
        holder.itemBinding.likeMeInfo = data
        Log.d("LikeMeListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listMsg.size
    }

    override fun getItemId(position: Int): Long {
        return listMsg[position].name?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemLikeMeBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
package com.dating.ui.like.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.databinding.ListItemILikeBinding

class ILikeListAdapter(
    private var listData: List<UserData>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<ILikeListAdapter.ViewHolder>() {
    interface OnItemClickListener {
        fun onChatPress(
            userData: UserData
        )
        fun onVideoPress(
            data: UserData
        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<UserData>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemILikeBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_i_like, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.userData = data
        Log.d("ILikeListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemILikeBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.ivMessage.setOnClickListener {
                mListener?.onChatPress(listData[absoluteAdapterPosition])
            }
            itemBinding.ivVideoCall.setOnClickListener {
                mListener?.onVideoPress(listData[absoluteAdapterPosition])
            }

        }
    }
}
package com.dating.ui.setting.blocklist.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.databinding.ListItemBlocklistBinding
import com.dating.databinding.ListItemILikeBinding

class BlockListAdapter(
    private var listData: List<UserData>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<BlockListAdapter.ViewHolder>() {
    interface OnItemClickListener {
        fun onBlockPress(userData: UserData)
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
        val binding: ListItemBlocklistBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_blocklist, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.userData = data
        Log.d("BlockListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemBlocklistBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.ivBlock.setOnClickListener {
                mListener?.onBlockPress(listData[absoluteAdapterPosition])
            }

        }
    }
}
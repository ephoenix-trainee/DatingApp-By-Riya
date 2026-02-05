package com.dating.ui.message.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.chat.call.CallHistoryItem
import com.dating.data.model.intro.CallInfo
import com.dating.databinding.ListItemCallHistoryBinding

class CallHistoryListAdapter(
    private var listData: List<CallHistoryItem>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<CallHistoryListAdapter.ViewHolder>() {
    interface OnItemClickListener {
        fun onVideoCallIconClick(data: CallHistoryItem)
//        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<CallHistoryItem>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemCallHistoryBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_call_history, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.callInfo = data
        Log.d("CallHistoryListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
        holder.itemBinding.ivCallIcon.setOnClickListener {
            mListener?.onVideoCallIconClick(data)
        }
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemCallHistoryBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
package com.dating.ui.message.chatdetails.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.chat.response.ChatListItem
import com.dating.databinding.ListItemChatBinding
import com.dating.utils.extensions.loadCircleImage

class ChatListAdapter(
    private var listData: List<ChatListItem>,
    val mediaBaseUrl: String? = "",
    val userId: Int? = 0,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<ChatListAdapter.ViewHolder>() {
    interface OnItemClickListener {
//        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<ChatListItem>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    fun appendData(data: List<ChatListItem>) {
        val existingList: MutableList<ChatListItem> = ArrayList()
        existingList.addAll(listData)
        existingList.addAll(data)
        listData = existingList
        notifyItemRangeInserted(listData.size, listData.size + data.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemChatBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_chat, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.chat = data
        Log.d("MessageListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemChatBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
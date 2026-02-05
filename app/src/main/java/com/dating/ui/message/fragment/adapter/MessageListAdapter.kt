package com.dating.ui.message.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.chat.response.ChatListItem
import com.dating.data.model.chat.response.ChatListResponse
import com.dating.data.model.chat.response.ChatListUser
import com.dating.databinding.ListItemMsgBinding
import java.util.Locale

class MessageListAdapter(
    private var listData: List<ChatListItem>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<MessageListAdapter.ViewHolder>(), Filterable {
    interface OnItemClickListener {
        fun onChatItemPress(
            data: ChatListItem
        )
    }

    private var listDataUpdate: List<ChatListItem>
    private var layoutInflater: LayoutInflater? = null
    var data: List<ChatListItem>
        get() = listData
        set(data) {
            listData = data
            listDataUpdate = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemMsgBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_msg, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listDataUpdate[position]
        holder.itemBinding.msgInfo = data
    }

    override fun getItemCount(): Int {
        return listDataUpdate.size
    }

    override fun getItemId(position: Int): Long {
        return listDataUpdate[position].id?.toLong() ?: position.toLong()
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(charSequence: CharSequence): FilterResults {
                val charString = charSequence.toString()
                if (charString.isEmpty()) {
                    listDataUpdate = listData
                } else {
                    val filteredList: MutableList<ChatListItem> = ArrayList()
                    for (row: ChatListItem in listData) {
                        if (row.getToUser?.name?.lowercase(Locale.getDefault())
                                ?.contains(charString.lowercase(Locale.getDefault())) == true //                                || row.getCode().contains(charSequence)
                        ) {
                            filteredList.add(row)
                        }
                    }
                    listDataUpdate = filteredList
                }
                val filterResults = FilterResults()
                filterResults.values = listDataUpdate
                return filterResults
            }

            override fun publishResults(charSequence: CharSequence, filterResults: FilterResults) {
                listDataUpdate = filterResults.values as ArrayList<ChatListItem>
                notifyDataSetChanged()
            }
        }
    }

    inner class ViewHolder(var itemBinding: ListItemMsgBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.root.setOnClickListener {
                mListener?.onChatItemPress(listData[absoluteAdapterPosition])
            }
        }
    }

    init {
        listDataUpdate = listData
    }
}
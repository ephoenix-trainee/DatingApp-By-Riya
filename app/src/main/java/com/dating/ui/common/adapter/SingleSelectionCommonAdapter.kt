package com.dating.ui.common.adapter

import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.recyclerview.widget.RecyclerView
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.ListItemCommonSingleSelectionBinding
import com.dating.utils.extensions.layoutInflater
import com.dating.utils.extensions.onClick
import java.util.Locale

class SingleSelectionCommonAdapter(
    private var listData: List<CommonKeyValue>,
    private val isMultiSelection: Boolean? = false,
    private val mListener: OnItemClickListener? = null
) : RecyclerView.Adapter<SingleSelectionCommonAdapter.ViewHolder>(), Filterable {
    interface OnItemClickListener {
        fun onItemCLick(position: Int, data: CommonKeyValue)
        fun onSelectedItemCLick(dataList: List<CommonKeyValue>)
    }

    private var listDataUpdate: List<CommonKeyValue> = ArrayList()

    var data: List<CommonKeyValue>
        get() = listData
        set(data) {
            listData = data
            listDataUpdate = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ListItemCommonSingleSelectionBinding.inflate(
            parent.context.layoutInflater, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listDataUpdate[position]
        holder.itemBinding.data = data

    }

    override fun getItemCount(): Int {
        return listDataUpdate.size
    }

    override fun getItemId(position: Int): Long {
        return listDataUpdate[position].value.toLong()
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(charSequence: CharSequence): FilterResults {
                val charString = charSequence.toString()
                if (charString.isEmpty()) {
                    listDataUpdate = listData
                } else {
                    val filteredList: MutableList<CommonKeyValue> = ArrayList()
                    for (row: CommonKeyValue in listData) {
                        if (row.text.lowercase(Locale.getDefault())
                                .contains(charString.lowercase(Locale.getDefault())) //                                || row.getCode().contains(charSequence)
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
                listDataUpdate = filterResults.values as ArrayList<CommonKeyValue>
                notifyDataSetChanged()
            }
        }
    }

    inner class ViewHolder(var itemBinding: ListItemCommonSingleSelectionBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        init {
            itemBinding.root.onClick {
                if (isMultiSelection == true) {
                    val data = listDataUpdate[adapterPosition]
                    data.isSelected = !data.isSelected
                    notifyItemChanged(adapterPosition)
                } else {
                    mListener?.onItemCLick(adapterPosition, listDataUpdate[adapterPosition])
                }
            }
        }
    }

    init {
        listDataUpdate = listData
    }
}
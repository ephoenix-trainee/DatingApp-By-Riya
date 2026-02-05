package com.dating.ui.common.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.lookup.DistrictData
import com.dating.databinding.ListItemCountryBinding
import java.util.Locale

class CountryListAdapter(
    private var listData: List<DistrictData>,
    private val mListener: OnItemClickListener? = null,
    private val isShowCountryCode: Boolean = false
) : RecyclerView.Adapter<CountryListAdapter.ViewHolder>(), Filterable {
    interface OnItemClickListener {
        fun onCountryItemPress(data: DistrictData)
    }

    private var listDataUpdate: List<DistrictData>
    private var layoutInflater: LayoutInflater? = null
    var data: List<DistrictData>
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
        val binding: ListItemCountryBinding =
            DataBindingUtil.inflate((layoutInflater)!!, R.layout.list_item_country, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listDataUpdate[position]
        holder.itemBinding.countryData = data
        holder.itemBinding.isShowCountryCode = isShowCountryCode
    }

    override fun getItemCount(): Int {
        return listDataUpdate.size
    }

    override fun getItemId(position: Int): Long {
        return listDataUpdate[position].districtID.toLong()
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(charSequence: CharSequence): FilterResults {
                val charString = charSequence.toString()
                if (charString.isEmpty()) {
                    listDataUpdate = listData
                } else {
                    val filteredList: MutableList<DistrictData> = ArrayList()
                    for (row: DistrictData in listData) {
                        if (row.districtName.lowercase(Locale.getDefault())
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
                listDataUpdate = filterResults.values as ArrayList<DistrictData>
                notifyDataSetChanged()
            }
        }
    }

    inner class ViewHolder(var itemBinding: ListItemCountryBinding) : RecyclerView.ViewHolder(
        itemBinding.root
    ) {
        init {
            itemView.setOnClickListener {
                mListener?.onCountryItemPress(listDataUpdate[adapterPosition])
            }
        }
    }

    init {
        listDataUpdate = listData
    }
}
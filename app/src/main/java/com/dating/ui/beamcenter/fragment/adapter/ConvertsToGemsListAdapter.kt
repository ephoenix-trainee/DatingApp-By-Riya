package com.dating.ui.beamcenter.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.product.Products
import com.dating.databinding.ListItemBuyGemsBinding
import com.dating.databinding.ListItemConvertsToGemsBinding

class ConvertsToGemsListAdapter(
    private var listData: List<Products>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<ConvertsToGemsListAdapter.ViewHolder>() {
    interface OnItemClickListener {

    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<Products>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemConvertsToGemsBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_converts_to_gems, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.gems = data
        Log.d("GemsData", "Data: ${data}")

    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemConvertsToGemsBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {


    }
}
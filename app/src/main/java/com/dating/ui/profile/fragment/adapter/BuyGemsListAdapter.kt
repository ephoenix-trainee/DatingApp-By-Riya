package com.dating.ui.profile.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.GemsData
import com.dating.data.model.product.Products
import com.dating.databinding.ListItemBuyGemsBinding

class BuyGemsListAdapter(
    private var listData: List<Products>,
    private val mListener: OnItemClickListener? = null,
) : RecyclerView.Adapter<BuyGemsListAdapter.ViewHolder>() {
    interface OnItemClickListener {
        fun onPriceSpecialClick(product: Products)
//        fun onAttributeChange(
//            data: List<Products>, categoryPosition: Int
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<Products>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }
    fun updateData(newData: List<Products>) {
        listData = newData
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemBuyGemsBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_buy_gems, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.gems = data
        Log.d("GemsData", "Data: ${data}")

        holder.itemBinding.btnPriceSpecial.setOnClickListener {
            Log.d("BuyGemsListAdapter", "Button clicked for product: ${data.productId}")
            mListener?.onPriceSpecialClick(data)
        }
        holder.itemBinding.btnPrice.setOnClickListener {
            Log.d("BuyGemsListAdapter", "Regular Button clicked for product: ${data.productId}")
            mListener?.onPriceSpecialClick(data) // If you need a separate callback, create one.
        }
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemBuyGemsBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

    }
}
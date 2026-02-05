package com.dating.ui.vip.fragment.adapter


import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.login.response.SubscriptionPlan
import com.dating.databinding.ListItemSubscriptionPlanBinding

class SubscriptionPlanAdapter(
    private var listData: List<SubscriptionPlan>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<SubscriptionPlanAdapter.ViewHolder>() {
    interface OnItemClickListener {
        fun onPriceClick(subscriptionPlan: SubscriptionPlan)

    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<SubscriptionPlan>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemSubscriptionPlanBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_subscription_plan, parent, false
        )
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.subscriptionPlan = data

        when {
            data.frequency == "1 Week" -> {
                holder.itemBinding.clMain.setBackgroundResource(R.drawable.bg_linear_grey_color)
                holder.itemBinding.btnDuration.setBackgroundResource(R.drawable.btn_bg_grey)
                holder.itemBinding.tvVIP.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.grey_vip_text
                    )
                )
                holder.itemBinding.tvPlus.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.grey_vip_text
                    )
                )
                holder.itemBinding.tvGemsAmount.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.grey_vip_text
                    )
                )
            }

            data.frequency == "1 Month" && data.title == "VIP" -> {
                holder.itemBinding.clMain.setBackgroundResource(R.drawable.bg_linear_yellow_color)
                holder.itemBinding.btnDuration.setBackgroundResource(R.drawable.btn_bg_yellow)
                holder.itemBinding.tvVIP.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.yellow_dark_for_text
                    )
                )
                holder.itemBinding.tvPlus.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.yellow_dark_for_text
                    )
                )
                holder.itemBinding.tvGemsAmount.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.yellow_dark_for_text
                    )
                )
            }

            data.title == "VIP" && data.frequency == "1 Year" -> {
                holder.itemBinding.clMain.setBackgroundResource(R.drawable.bg_linear_blue_color)
                holder.itemBinding.btnDuration.setBackgroundResource(R.drawable.btn_bg_blue)
                holder.itemBinding.tvVIP.setTextColor(R.drawable.gradient_text_blue_vip)
                holder.itemBinding.tvPlus.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.blue
                    )
                )
                holder.itemBinding.tvGemsAmount.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.blue
                    )
                )
            }

            else -> {
                holder.itemBinding.clMain.setBackgroundResource(R.drawable.bg_linear_yellow_color)
                holder.itemBinding.btnDuration.setBackgroundResource(R.drawable.btn_bg_yellow) // Use setBackgroundResource for drawable resources
                holder.itemBinding.tvVIP.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.yellow_dark_for_text
                    )
                )
                holder.itemBinding.tvPlus.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.yellow_dark_for_text
                    )
                )
                holder.itemBinding.tvGemsAmount.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.yellow_dark_for_text
                    )
                )
            }
        }
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].level?.toLong()!!
    }

    inner class ViewHolder(var itemBinding: ListItemSubscriptionPlanBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {
        init {
            itemBinding.btnPrice.setOnClickListener {
                Log.d("SubscriptionPlanAdapter", "Button clicked for: ${listData[absoluteAdapterPosition]}")
                mListener?.onPriceClick(listData[absoluteAdapterPosition])
            }
        }

    }
}
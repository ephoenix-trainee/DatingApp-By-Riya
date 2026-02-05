package com.dating.ui.feedback.fragment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.ActivityPhotos
import com.dating.databinding.ListItemAddPhotosBinding
import com.dating.databinding.ListItemEditAddPhotosBinding

class AddPhotoListAdapter(
    private var listData: MutableList<ActivityPhotos>,
    private val mListener: OnItemClickListener? = null,
) : RecyclerView.Adapter<AddPhotoListAdapter.ViewHolder>() {
    interface OnItemClickListener {
    }

    private var layoutInflater: LayoutInflater? = null
    var data: MutableList<ActivityPhotos>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemAddPhotosBinding =
            DataBindingUtil.inflate(
                (layoutInflater)!!,
                R.layout.list_item_add_photos,
                parent,
                false
            )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.activityPhotos = data
        holder.itemBinding.size = listData.size
        holder.itemBinding.position = position
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].id.toLong()
    }


    inner class ViewHolder(var itemBinding: ListItemAddPhotosBinding) :
        RecyclerView.ViewHolder(
            itemBinding.root
        ) {
        init {
        }
    }
}
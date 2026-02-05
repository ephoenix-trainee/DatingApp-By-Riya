package com.dating.ui.explore.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.Photo
import com.dating.databinding.ListItemPhotosBinding

class ImageListAdapter(
    private var listMsg: List<Photo>,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<ImageListAdapter.ViewHolder>() {
    interface OnItemClickListener {
//        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<Photo>
        get() = listMsg
        set(data) {
            listMsg = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemPhotosBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_photos, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listMsg[position]
        holder.itemBinding.photo = data
        Log.d("ImagesListAdapter", "${data}")
//        holder.itemBinding.photoResId = selectedOption
    }

    override fun getItemCount(): Int {
        return listMsg.size
    }

    override fun getItemId(position: Int): Long {
        return listMsg[position].images?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemPhotosBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
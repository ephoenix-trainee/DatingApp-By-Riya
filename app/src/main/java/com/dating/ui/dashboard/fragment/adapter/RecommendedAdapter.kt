package com.dating.ui.dashboard.fragment.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.databinding.ListItemRecommendedBinding
import com.dating.utils.extensions.loadImage

class RecommendedAdapter(
    private var listPhoto: List<UserData>,
    val mediaUrl: String? = "",
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<RecommendedAdapter.ViewHolder>() {
    interface OnItemClickListener {
        //        fun onQuestionOptionPress(
//            data: QuestionOption
//        )
        fun onProfileItemClick(userData: UserData)
        fun onVideoCallIconClick(userData: UserData)
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<UserData>
        get() = listPhoto
        set(data) {
            listPhoto = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemRecommendedBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_recommended, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listPhoto[position]
        holder.itemBinding.activityPhotos = data
        Log.d("PhotosListAdapter", "Data: ${data}")
        data.profilePicUrl?.let {
            holder.itemBinding.ivPhoto.loadImage(mediaUrl.plus(it))
        }
//        holder.itemBinding.photoResId = selectedOption
        holder.itemBinding.ivPhoto.setOnClickListener {
            mListener?.onProfileItemClick(data)
        }

        holder.itemBinding.ivVideoCallIcon.setOnClickListener {
            mListener?.onVideoCallIconClick(data)
        }
    }

    override fun getItemCount(): Int {
        return listPhoto.size
    }

    override fun getItemId(position: Int): Long {
        return listPhoto[position].id?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemRecommendedBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
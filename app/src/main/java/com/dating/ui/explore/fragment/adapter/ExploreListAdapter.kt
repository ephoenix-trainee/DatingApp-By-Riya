package com.dating.ui.explore.fragment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.databinding.ListItemExploreBinding
import com.dating.ui.profile.fragment.adapter.ProfileImageListAdapter

class ExploreListAdapter(
    private var listData: List<UserData>,
    private val mediaBaseUrl: String? = "",
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<ExploreListAdapter.ViewHolder>(),
    ProfileImageListAdapter.OnItemClickListener {
    interface OnItemClickListener {
        fun onImageClick(imgUrl: String)
        fun onSendHiMessage(userData: UserData)
        fun onProfileClick(userData: UserData)
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<UserData>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        val binding: ListItemExploreBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_explore, parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = listData[position]
        holder.itemBinding.expInfo = data

        val imgListAdapter =
            data.getOtherPhotos?.let {
                ProfileImageListAdapter(
                    it,
                    mediaBaseUrl,
                    fromExplore = true,
                    mListener = this
                )
            }
        holder.itemBinding.rvPhotos.adapter = imgListAdapter
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].name?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemExploreBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {
            itemBinding.ivSendHiMessage.setOnClickListener {
                mListener?.onSendHiMessage(listData[adapterPosition])
            }
            itemBinding.ivProfile.setOnClickListener {
                mListener?.onProfileClick(listData[adapterPosition])
            }
        }
    }

    override fun onImageClick(imgUrl: String) {
        mListener?.onImageClick(imgUrl)
    }
    override fun onVideoClick(videoUrl: String) {

    }
}
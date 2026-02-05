package com.dating.ui.profile.fragment.adapter

import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.dating.R
import com.dating.data.model.intro.response.OtherPhoto
import com.dating.databinding.ListItemExploreImagesBinding
import com.dating.databinding.ListItemProfileImagesBinding
import com.dating.utils.extensions.loadImage
import com.dating.utils.extensions.loadImageWithBlur
import com.dating.utils.extensions.loadVideoThumbnail
import com.dating.utils.extensions.loadVideoThumbnailWithBlur
import kotlin.math.log

class ProfileImageListAdapter(
    private var listData: List<OtherPhoto>,
//    private var video: String?,
    private val mediaBaseUrl: String? = "",
    private val fromExplore: Boolean? = false,
    private val mListener: OnItemClickListener? = null,

    ) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    interface OnItemClickListener {
        fun onImageClick(imgUrl: String)
        fun onVideoClick(videoUrl: String)
    }

    private var layoutInflater: LayoutInflater? = null
    var data: List<OtherPhoto>
        get() = listData
        set(data) {
            listData = data
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        if (layoutInflater == null) {
            layoutInflater = LayoutInflater.from(parent.context)
        }
        if (fromExplore == true) {
            val binding: ListItemExploreImagesBinding = DataBindingUtil.inflate(
                (layoutInflater)!!, R.layout.list_item_explore_images, parent, false
            )
            return ViewHolderExploreImage(binding)
        }
        val bindingProfile: ListItemProfileImagesBinding = DataBindingUtil.inflate(
            (layoutInflater)!!, R.layout.list_item_profile_images, parent, false
        )
        return ViewHolder(bindingProfile)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val data = listData[position]
//        val videoUrl = video
//        val videoUrl = "https://www.youtube.com/watch?v=D0UnqGm_miA"
        if (holder is ProfileImageListAdapter.ViewHolder) {

            holder.itemBinding.otherPhoto = data
//            holder.itemBinding.video = videoUrl
            if (data.accessType == "public") {
                if (data.fileType == "image") {
                    // Handle public image
                    holder.itemBinding.ivPhoto.visibility = View.VISIBLE
                    holder.itemBinding.ivPlayIcon.visibility = View.GONE
                    holder.itemBinding.ivPhoto.loadImage(data.imageUrl)
                    Log.d("Adapter", "Position: $position - Showing Public Image: ${data.imageUrl}")
                } else if (data.fileType == "video") {
                    // Handle public video
                    holder.itemBinding.ivPhoto.visibility = View.VISIBLE
                    holder.itemBinding.ivPlayIcon.visibility = View.VISIBLE
                    data.imageUrl?.let { holder.itemBinding.ivPhoto.loadVideoThumbnail(it) }
                    Log.d("Adapter", "Position: $position - Showing Public Video: ${data.imageUrl}")
                }
            } else if (data.accessType == "private") {
                if (data.fileType == "image") {
                    // Handle private image (blurred)
                    holder.itemBinding.ivPhoto.visibility = View.VISIBLE
                    holder.itemBinding.ivPlayIcon.visibility = View.GONE
                    holder.itemBinding.ivPhoto.loadImageWithBlur(data.imageUrl)
                    Log.d("Adapter", "Position: $position - Showing Blurred Image for Private Access: ${data.imageUrl}")
                } else if (data.fileType == "video") {
                    // Handle private video (blurred with play icon)
                    holder.itemBinding.ivPhoto.visibility = View.VISIBLE
                    holder.itemBinding.ivPlayIcon.visibility = View.VISIBLE
                    data.imageUrl?.let { holder.itemBinding.ivPhoto.loadVideoThumbnailWithBlur(it) }
                    Log.d("Adapter", "Position: $position - Showing Blurred Video for Private Access: ${data.imageUrl}")
                }
            } else {
                // Fallback case: Hide both image and play icon if not public or private
                holder.itemBinding.ivPhoto.visibility = View.GONE
                holder.itemBinding.ivPlayIcon.visibility = View.GONE
                Log.d("Adapter", "Position: $position - No Image or Video")
            }
            holder.itemView.setOnClickListener {
                if (data.fileType == "image") {
                    mListener?.onImageClick(data.imageUrl ?: "")
                } else if (data.fileType == "video") {
                    mListener?.onVideoClick(data.imageUrl ?: "")
                }
            }
        } else if (holder is ProfileImageListAdapter.ViewHolderExploreImage) {
            holder.itemBinding.otherPhoto = data
            holder.itemBinding.ivPhoto.loadImage(data.imageUrl)
            holder.itemView.setOnClickListener {
                mListener?.onImageClick(data.imageUrl ?: "")
            }
        }
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    override fun getItemId(position: Int): Long {
        return listData[position].imageUrl?.toLong() ?: position.toLong()
    }

    inner class ViewHolder(var itemBinding: ListItemProfileImagesBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }

    inner class ViewHolderExploreImage(var itemBinding: ListItemExploreImagesBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

        init {

        }
    }
}
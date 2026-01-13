package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.VideoHighlight

class VideoHighlightAdapter(private val videoList: List<VideoHighlight>) :
    RecyclerView.Adapter<VideoHighlightAdapter.VideoHighlightViewHolder>() {

    class VideoHighlightViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnail: ImageView = itemView.findViewById(R.id.iv_video_thumbnail_highlight)
        val title: TextView = itemView.findViewById(R.id.tv_video_title_highlight)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoHighlightViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video_highlight, parent, false)
        return VideoHighlightViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoHighlightViewHolder, position: Int) {
        val video = videoList[position]
        holder.title.text = video.title
        // Image loading library like Glide or Picasso would be used here.
        holder.thumbnail.setImageResource(R.drawable.ic_launcher_background) // Placeholder
    }

    override fun getItemCount() = videoList.size
}
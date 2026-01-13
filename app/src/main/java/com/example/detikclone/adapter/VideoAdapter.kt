package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.Video

class VideoAdapter(private val videoList: List<Video>) :
    RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnail: ImageView = itemView.findViewById(R.id.iv_video_thumbnail)
        val duration: TextView = itemView.findViewById(R.id.tv_video_duration)
        val title: TextView = itemView.findViewById(R.id.tv_video_title)
        val timestamp: TextView = itemView.findViewById(R.id.tv_video_timestamp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video_card, parent, false)
        return VideoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val video = videoList[position]
        holder.title.text = video.title
        holder.duration.text = video.duration
        holder.timestamp.text = video.timestamp
        // Image loading library like Glide or Picasso would be used here.
        holder.thumbnail.setImageResource(R.drawable.ic_launcher_background) // Placeholder
    }

    override fun getItemCount() = videoList.size
}
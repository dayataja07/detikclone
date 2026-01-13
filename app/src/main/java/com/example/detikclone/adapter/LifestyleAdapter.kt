package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.News

class LifestyleAdapter(private val newsList: List<News>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_FEATURED = 0
        private const val VIEW_TYPE_STANDARD = 1
    }

    // ViewHolder for Featured News
    inner class FeaturedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.iv_lifestyle_featured_image)
        val title: TextView = itemView.findViewById(R.id.tv_lifestyle_featured_title)
        val source: TextView = itemView.findViewById(R.id.tv_lifestyle_featured_source)
    }

    // ViewHolder for Standard News
    inner class StandardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.iv_lifestyle_standard_image)
        val title: TextView = itemView.findViewById(R.id.tv_lifestyle_standard_title)
        val source: TextView = itemView.findViewById(R.id.tv_lifestyle_standard_source)
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) VIEW_TYPE_FEATURED else VIEW_TYPE_STANDARD
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_FEATURED) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lifestyle_featured, parent, false)
            FeaturedViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_lifestyle_standard, parent, false)
            StandardViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val news = newsList[position]
        if (holder is FeaturedViewHolder) {
            holder.title.text = news.title
            holder.source.text = "detikTravel • 54 menit lalu" // Placeholder
            holder.image.setImageResource(R.drawable.ic_launcher_background) // Placeholder
        } else if (holder is StandardViewHolder) {
            holder.title.text = news.title
            holder.source.text = "detikTravel • 3 jam lalu" // Placeholder
            holder.image.setImageResource(R.drawable.ic_launcher_background) // Placeholder
        }
    }

    override fun getItemCount() = newsList.size
}
package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.News

class RekomendasiAdapter(private val newsList: List<News>) :
    RecyclerView.Adapter<RekomendasiAdapter.RekomendasiViewHolder>() {

    class RekomendasiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.iv_news_rekomendasi_image)
        val title: TextView = itemView.findViewById(R.id.tv_news_rekomendasi_title)
        val source: TextView = itemView.findViewById(R.id.tv_news_rekomendasi_source)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RekomendasiViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news_recommendation, parent, false)
        return RekomendasiViewHolder(view)
    }

    override fun onBindViewHolder(holder: RekomendasiViewHolder, position: Int) {
        val news = newsList[position]
        holder.title.text = news.title
        holder.source.text = "Bali • 5 jam lalu" // Placeholder
        // Image loading library like Glide or Picasso would be used here.
        holder.image.setImageResource(R.drawable.ic_launcher_background) // Placeholder
    }

    override fun getItemCount() = newsList.size
}
package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.PopularNews

class PopularNewsAdapter(private val newsList: List<PopularNews>) :
    RecyclerView.Adapter<PopularNewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val number: TextView = itemView.findViewById(R.id.tv_news_number)
        val title: TextView = itemView.findViewById(R.id.tv_news_title)
        val source: TextView = itemView.findViewById(R.id.tv_news_source)
        val image: ImageView = itemView.findViewById(R.id.iv_news_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_popular_news, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val news = newsList[position]
        holder.number.text = news.number.toString()
        holder.title.text = news.title
        holder.source.text = news.source
        // Image loading library like Glide or Picasso would be used here. For now, a placeholder.
        holder.image.setImageResource(R.drawable.ic_launcher_background) // Placeholder
    }

    override fun getItemCount() = newsList.size
}
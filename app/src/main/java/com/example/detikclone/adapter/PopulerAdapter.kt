package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.News

class PopulerAdapter(private val newsList: List<News>) :
    RecyclerView.Adapter<PopulerAdapter.PopulerViewHolder>() {

    class PopulerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val number: TextView = itemView.findViewById(R.id.tv_news_number)
        val title: TextView = itemView.findViewById(R.id.tv_news_title)
        val source: TextView = itemView.findViewById(R.id.tv_news_source)
        val image: ImageView = itemView.findViewById(R.id.iv_news_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopulerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news_popular, parent, false)
        return PopulerViewHolder(view)
    }

    override fun onBindViewHolder(holder: PopulerViewHolder, position: Int) {
        val news = newsList[position]
        holder.number.text = (position + 1).toString()
        holder.title.text = news.title
        holder.source.text = "detikNews • 1 jam lalu" // Placeholder
        // Image loading library like Glide or Picasso would be used here.
        holder.image.setImageResource(R.drawable.ic_launcher_background) // Placeholder
    }

    override fun getItemCount() = newsList.size
}
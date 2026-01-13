package com.example.detikclone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.model.News

class MainNewsAdapter(
    private val newsMap: Map<String, News>,
    private val onDeleteClick: (String) -> Unit
) :
    RecyclerView.Adapter<MainNewsAdapter.MainNewsViewHolder>() {

    private val newsKeys = newsMap.keys.toList()

    class MainNewsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.iv_news_main_image)
        val title: TextView = itemView.findViewById(R.id.tv_news_main_title)
        val source: TextView = itemView.findViewById(R.id.tv_news_main_source)
        val deleteButton: ImageView = itemView.findViewById(R.id.iv_delete_news)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainNewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news_main, parent, false)
        return MainNewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: MainNewsViewHolder, position: Int) {
        val newsKey = newsKeys[position]
        val news = newsMap[newsKey]
        
        holder.title.text = news?.title ?: ""
        holder.source.text = "detikNews" // Placeholder
        
        // Reverting to placeholder, removing Glide
        holder.image.setImageResource(R.drawable.ic_launcher_background) 

        holder.deleteButton.setOnClickListener {
            onDeleteClick(newsKey)
        }
    }

    override fun getItemCount() = newsMap.size
}
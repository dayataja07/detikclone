package com.example.detikclone.home

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.adapter.NewsAdapter
import com.example.detikclone.detail.DetailActivity
import com.example.detikclone.model.News

class NewsCategoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_news_category, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvNews = view.findViewById<RecyclerView>(R.id.rv_news_category)
        rvNews.layoutManager = LinearLayoutManager(requireContext())

        val list = listOf(
            News("Berita Kategori 1", "Isi lengkap berita 1", ""),
            News("Berita Kategori 2", "Isi lengkap berita 2", "")
        )

        rvNews.adapter = NewsAdapter(list) { news ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("title", news.title)
            intent.putExtra("content", news.content)
            startActivity(intent)
        }
    }
}
package com.example.detikclone

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.adapter.PopularNewsAdapter
import com.example.detikclone.model.PopularNews

class ExploreFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_explore, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvPopularNews: RecyclerView = view.findViewById(R.id.rv_popular_news)
        rvPopularNews.layoutManager = LinearLayoutManager(requireContext())

        val popularNewsList = listOf(
            PopularNews(1, "Lima Medali Emas SEA Games Martina Ayu yang Kejutkan Presiden Prabowo", "detikSport • 4 jam lalu", ""),
            PopularNews(2, "Serangan Saudi di Balik Terjebaknya 3 WNI di 'Tempat Sembunyi Dajjal'", "detikNews • 1 jam lalu", ""),
            PopularNews(3, "Pertama Kalinya, Indonesia Resmi Jadi Presidensi Dewan HAM PBB 2026", "detikNews • 2 jam lalu", ""),
            PopularNews(4, "Purbaya: Ada Perusahaan Baja China Operasi di RI Nggak Bayar Pajak", "detikFinance • 3 jam lalu", "")
        )

        rvPopularNews.adapter = PopularNewsAdapter(popularNewsList)
    }
}
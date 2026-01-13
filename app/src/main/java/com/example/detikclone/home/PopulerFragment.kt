package com.example.detikclone.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.adapter.PopulerAdapter
import com.example.detikclone.model.News

class PopulerFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_populer, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvPopuler: RecyclerView = view.findViewById(R.id.rv_populer)
        rvPopuler.layoutManager = LinearLayoutManager(requireContext())

        val newsList = listOf(
            News("Panglima TNI Beri Kenaikan Pangkat Prajurit Peraih Medali di SEA Games 2025", "Isi lengkap...", ""),
            News("Serangan Saudi di Balik Terjebaknya 3 WNI di 'Tempat Sembunyi Dajjal'", "Isi lengkap...", ""),
            News("Purbaya Bongkar 10 Perusahaan Sawit Tipu-tipu Harga Impor hingga 50%", "Isi lengkap...", "")
        )

        rvPopuler.adapter = PopulerAdapter(newsList)
    }
}
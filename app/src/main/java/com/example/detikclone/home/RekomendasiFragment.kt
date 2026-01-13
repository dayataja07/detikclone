package com.example.detikclone.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.adapter.RekomendasiAdapter
import com.example.detikclone.model.News

class RekomendasiFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_rekomendasi, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvRekomendasi: RecyclerView = view.findViewById(R.id.rv_rekomendasi)
        rvRekomendasi.layoutManager = LinearLayoutManager(requireContext())

        val newsList = listOf(
            News("Penjelasan Pihak Ridwan Kamil soal Liburan Bareng Aura Kasih-Hadiahi Vespa", "Isi lengkap...", ""),
            News("Foto: Before Vs After Wanita Sukses Pangkas BB hingga 225 Kg, Auto Pangling!", "Isi lengkap...", ""),
            News("Ayah Praka Lucky Sempat Diancam Ditembak di Pelabuhan Tenau", "Isi lengkap...", "")
        )

        rvRekomendasi.adapter = RekomendasiAdapter(newsList)
    }
}
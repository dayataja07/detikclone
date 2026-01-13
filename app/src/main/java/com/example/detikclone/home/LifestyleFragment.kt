package com.example.detikclone.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.adapter.LifestyleAdapter
import com.example.detikclone.model.News

class LifestyleFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_lifestyle, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvLifestyle: RecyclerView = view.findViewById(R.id.rv_lifestyle)
        rvLifestyle.layoutManager = LinearLayoutManager(requireContext())

        val newsList = listOf(
            News("Wanita Palembang Nekat Nyamar Jadi Pramugari, Batik Air Buka Suara", "Isi lengkap...", ""),
            News("Terungkap! Motif Nisa Nyamar Jadi Pramugari Batik Air: Ingin Senangkan Ortu", "Isi lengkap...", ""),
            News("Kasur Darurat untuk Penumpang Terlantar di Bandara Belanda", "Isi lengkap...", "")
        )

        rvLifestyle.adapter = LifestyleAdapter(newsList)
    }
}
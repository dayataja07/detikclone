package com.example.detikclone

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.adapter.VideoAdapter
import com.example.detikclone.model.Video

class VideoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_video, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvVideos: RecyclerView = view.findViewById(R.id.rv_videos)
        rvVideos.layoutManager = LinearLayoutManager(requireContext())

        val videoList = listOf(
            Video("Video: Aksi Nekat 3 Pria Tanam Ganja di Belakang Rumah Berujung Ditangkap", "", "00:39", "4 menit lalu"),
            Video("Curhat Ammar Zoni soal Kasusnya", "", "01:12", "1 jam lalu"),
            Video("Pemeran Rapunzel dan Flynn Versi Live-Action", "", "02:45", "3 jam lalu")
        )

        rvVideos.adapter = VideoAdapter(videoList)
    }
}
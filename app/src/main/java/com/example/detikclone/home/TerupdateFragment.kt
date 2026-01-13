package com.example.detikclone.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.detikclone.R
import com.example.detikclone.adapter.MainNewsAdapter
import com.example.detikclone.adapter.VideoHighlightAdapter
import com.example.detikclone.model.News
import com.example.detikclone.model.VideoHighlight
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class TerupdateFragment : Fragment() {

    private lateinit var rvMainNews: RecyclerView
    private lateinit var database: FirebaseDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_terupdate, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        database = FirebaseDatabase.getInstance()

        // Video Highlights RecyclerView (still using dummy data for now)
        val rvVideoHighlights: RecyclerView = view.findViewById(R.id.rv_video_highlights)
        rvVideoHighlights.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        val videoList = listOf(
            VideoHighlight("Lewandowski Bakal Angkat Kaki dari Barcelona?", ""),
            VideoHighlight("Menanti Album Baru Bruno Mars", ""),
            VideoHighlight("Curhat Ammar Zoni soal Kasusnya", "")
        )
        rvVideoHighlights.adapter = VideoHighlightAdapter(videoList)

        // Main News RecyclerView (connected to Firebase)
        rvMainNews = view.findViewById(R.id.rv_main_news)
        rvMainNews.layoutManager = LinearLayoutManager(requireContext())

        fetchNewsFromFirebase()
    }

    private fun fetchNewsFromFirebase() {
        val newsRef = database.getReference("news")
        newsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val newsMap = mutableMapOf<String, News>()
                for (newsSnapshot in snapshot.children) {
                    val key = newsSnapshot.key
                    val news = newsSnapshot.getValue(News::class.java)
                    if (key != null && news != null) {
                        newsMap[key] = news
                    }
                }
                rvMainNews.adapter = MainNewsAdapter(newsMap) { newsKey ->
                    deleteNews(newsKey)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Handle error
            }
        })
    }

    private fun deleteNews(newsKey: String) {
        val newsRef = database.getReference("news").child(newsKey)
        newsRef.removeValue().addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(requireContext(), "Berita berhasil dihapus", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Gagal menghapus berita", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
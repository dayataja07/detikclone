package com.example.detikclone

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.detikclone.model.News
import com.google.firebase.database.FirebaseDatabase

class CreateArticleActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_article)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.toolbar_create_article)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        val etTitle: EditText = findViewById(R.id.et_article_title)
        val etContent: EditText = findViewById(R.id.et_article_content)
        val btnPublish: Button = findViewById(R.id.btn_publish)

        btnPublish.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                publishArticle(title, content)
            } else {
                Toast.makeText(this, "Judul dan konten tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun publishArticle(title: String, content: String) {
        val newsRef = database.getReference("news")
        val newNewsKey = newsRef.push().key ?: ""
        val timestamp = System.currentTimeMillis()
        // Reverting to saving with an empty imageUrl
        val news = News(title, content, "", timestamp)

        newsRef.child(newNewsKey).setValue(news).addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(this, "Berita berhasil dipublikasikan", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Gagal mempublikasikan berita", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
package com.example.myfirstappbp2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class DetailActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvPriority: TextView
    private lateinit var tvContent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_note)

        tvTitle = findViewById(R.id.tv_detail_title)
        tvPriority = findViewById(R.id.tv_detail_priority)
        tvContent = findViewById(R.id.tv_detail_content)

        val title = intent.getStringExtra("EXTRA_TITLE")
        val content = intent.getStringExtra("EXTRA_CONTENT")
        val priority = intent.getStringExtra("EXTRA_PRIORITY")

        tvTitle.text = title
        tvPriority.text = priority
        tvContent.text = content
    }
}

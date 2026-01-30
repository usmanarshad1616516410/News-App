package com.example.mynewsapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mynewsapplication.databinding.ActivityNewsDetailedBinding

class News_Detailed : AppCompatActivity() {
    private val binding : ActivityNewsDetailedBinding by lazy {
        ActivityNewsDetailedBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val heading = intent.getStringExtra("heading")
        val imageId = intent.getIntExtra("imageId", R.drawable.fahad)
        val newsContent = intent.getStringExtra("newsContent")
        binding.heading.text = heading
        binding.imageView.setImageResource(imageId)
        binding.newscontent.text = newsContent


    }
}
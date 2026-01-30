package com.example.mynewsapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mynewsapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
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
        val newsList = listOf(
            News(R.drawable.fahad, "Fahad Mustfha", newscontent = R.string.fahad.toString()),
            News(R.drawable.ahmad, "Ahmad Ali Khan", newscontent = R.string.ahmad.toString()),
            News(R.drawable.alizeha, "Alizeh Shah", newscontent = R.string.aliza.toString()),
            News(R.drawable.hania, "Hania Amair", newscontent = R.string.hania.toString()),
            News(R.drawable.iqra, "Iqra Aziz", newscontent = R.string.iqra.toString()),
            News(R.drawable.ushna, "Ushna Shah", newscontent = R.string.ushna.toString()),
            News(R.drawable.fahad, "Fahad Mustfha", newscontent = R.string.fahad.toString()),
            News(R.drawable.ahmad, "Ahmad Ali Khan", newscontent = R.string.ahmad.toString()),
            News(R.drawable.alizeha, "Alizeh Shah", newscontent = R.string.aliza.toString()),
            News(R.drawable.hania, "Hania Amair", newscontent = R.string.hania.toString()),
            News(R.drawable.iqra, "Iqra Aziz", newscontent = R.string.iqra.toString()),
            News(R.drawable.ushna, "Ushna Shah", newscontent = R.string.ushna.toString()),
        )
        binding.recyclerView.adapter = NewsAdapter(newsList) { newsItem ->

            val intent = Intent(this, News_Detailed::class.java)
            intent.putExtra("heading", newsItem.heading)
            intent.putExtra("imageId", newsItem.image)
            intent.putExtra("newsContent", newsItem.newscontent)
            startActivity(intent)
        }


    }
}
package com.example.mynewsapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.mynewsapplication.databinding.EachRowBinding

class NewsAdapter(var newsarraylist: List<News>, val onItemClick: (News) -> Unit) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NewsAdapter.NewsViewHolder {
        val binding = EachRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsAdapter.NewsViewHolder, position: Int) {
        val currentItem = newsarraylist[position]
        holder.bind(currentItem, onItemClick)

    }

    override fun getItemCount(): Int {
        return newsarraylist.size
    }

    class NewsViewHolder(var binding: EachRowBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind(currentItem : News , onItemClick: (News) -> Unit) {
                binding.imageView.setImageResource(currentItem.image)
                binding.textheading.text = currentItem.heading
               binding.root.setOnClickListener {
                    onItemClick(currentItem)

                }
            }

        }

    }



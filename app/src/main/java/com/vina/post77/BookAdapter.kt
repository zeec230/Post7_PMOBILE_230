package com.vina.post77

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.vina.post77.databinding.ItemBookBinding

class BookAdapter(
    private val list: List<Book>,
    private val onClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = list[position]

        holder.binding.tvTitle.text = book.title
        holder.binding.tvRelease.text = book.releaseDate

        Glide.with(holder.itemView.context)
            .load(book.cover)
            .into(holder.binding.imgCover)

        holder.itemView.setOnClickListener {
            onClick(book)
        }
    }

    override fun getItemCount(): Int = list.size
}

package com.student.moviecatalog

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CatalogAdapter(
    private val items: MutableList<Item>,
    private val onItemClick: (Item) -> Unit   // ← добавили этот параметр
) : RecyclerView.Adapter<CatalogAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle:  TextView  = itemView.findViewById(R.id.tvItemTitle)
        val tvGenre:  TextView  = itemView.findViewById(R.id.tvItemGenre)
        val tvRating: TextView  = itemView.findViewById(R.id.tvItemRating)
        val tvType:   TextView  = itemView.findViewById(R.id.tvItemType)
        val ivIcon:   ImageView = itemView.findViewById(R.id.ivItemIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_catalog, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = items[position]

        holder.tvTitle.text  = item.title
        holder.tvGenre.text  = "Жанр: ${item.genre}"
        holder.tvRating.text = "⭐ ${item.rating}/10"
        holder.tvType.text   = item.type

        val iconRes = when (item.type) {
            "Фильм"  -> R.drawable.ic_movie
            "Сериал" -> R.drawable.ic_serial
            "Книга"  -> R.drawable.ic_book
            else     -> R.drawable.ic_movie
        }
        holder.ivIcon.setImageResource(iconRes)

        val bgRes = when (item.type) {
            "Фильм"  -> R.drawable.bg_badge_movie
            "Сериал" -> R.drawable.bg_badge_serial
            "Книга"  -> R.drawable.bg_badge_book
            else     -> R.drawable.bg_badge_movie
        }
        holder.tvType.setBackgroundResource(bgRes)

        // Клик по карточке
        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun addItem(item: Item) {
        items.add(item)
        notifyItemInserted(items.size - 1)
    }
}
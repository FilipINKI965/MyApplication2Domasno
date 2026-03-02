package com.example.myapplication2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class TagAdapter(private val items: List<String>) :
    RecyclerView.Adapter<TagAdapter.ViewHolder>() {

    // ViewHolder го држи секој ред
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tagText: TextView = itemView.findViewById(R.id.tagText)
        val editButton: Button = itemView.findViewById(R.id.editButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Inflater за да го преведеме XML во View
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.tag_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tag = items[position]
        holder.tagText.text = tag

        // Кога се кликне Edit копчето
        holder.editButton.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Edit clicked for $tag",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = items.size
}
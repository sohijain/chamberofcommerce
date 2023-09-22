package com.bitcot.chamberofcommerce.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Category
import com.bitcot.chamberofcommerce.models.gson.Listing

class TagsListAdapter(private val tags: ArrayList<Category>) : RecyclerView.Adapter<TagsListAdapter.ViewHolder>() {
    var businessList: ArrayList<Listing> = arrayListOf()
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tag, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = businessList[position]
        holder.bind(currentItem.category)
    }

    override fun getItemCount(): Int = tags.size

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(tag: ArrayList<Category>) {
            val textView: TextView = itemView.findViewById(R.id.bmiTV)
            textView.text = tag.toString()
        }
    }
}


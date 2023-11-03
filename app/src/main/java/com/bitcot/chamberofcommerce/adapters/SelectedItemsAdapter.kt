package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.CategoryListData

class SelectedItemsAdapter(private val items: ArrayList<CategoryListData>, private val listener: onItemRemoveClickListener) :
    RecyclerView.Adapter<SelectedItemsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_selected_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (items[position].isSelected == true) {
            items[position].name?.let { holder.bind(it) }
            holder.selectedItemTextView.text = items[position].name
            holder.selectedItemTextView.visibility = View.VISIBLE
            holder.ivClose.visibility = View.VISIBLE

    } else {
            holder.selectedItemTextView.visibility = View.GONE
            holder.ivClose.visibility = View.GONE
        }
        holder.ivClose.setOnClickListener {
//            if (position != RecyclerView.NO_POSITION) {
            if (position in 0 until items.size) {
                listener.onRemove(items[position])
                items.removeAt(position)
                notifyItemRemoved(position)
            }
        }

    }

    override fun getItemCount(): Int {
        return items.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val selectedItemTextView: TextView = itemView.findViewById(R.id.selectedItemTextView)
        val ivClose: ImageView = itemView.findViewById(R.id.ivClose)

        fun bind(item: String) {
            selectedItemTextView.text = item

            // Handle close icon click to remove the item
/*
            ivClose.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    items.removeAt(position)
                    listener.onRemove(items[position])
                    notifyItemRemoved(position)
                }
            }
*/
        }
    }

    public interface onItemRemoveClickListener {
        fun onRemove(categoryListData: CategoryListData)
    }

}
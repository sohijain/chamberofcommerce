package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bumptech.glide.Glide

class UploadImageAdapter(private val imageUrls: List<String>, private val listener: OnItemClickListener) : RecyclerView.Adapter<UploadImageAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.profile_img)
        val delete : TextView = itemView.findViewById(R.id.delete)
        }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_upload_image, parent, false)
        return ViewHolder(view)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val imageUrl = imageUrls[position]
        // Load and display the image using your preferred image loading library (e.g., Glide, Picasso).
        // Here, you set the image to an ImageView in your item layout.
        // You should replace R.id.imageImageView with the actual ID in your item layout.
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .into(holder.imageView)

        holder.delete.setOnClickListener {
            val position = holder.absoluteAdapterPosition
            if (position!= RecyclerView.NO_POSITION){
                listener.onRemoveItem(position)
            }
            }
        }


    override fun getItemCount(): Int {
        return imageUrls.size
    }

    interface OnItemClickListener{
        fun onRemoveItem(position: Int)
    }

}
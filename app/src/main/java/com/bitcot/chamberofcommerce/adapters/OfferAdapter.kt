package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class OfferAdapter: RecyclerView.Adapter<OfferAdapter.ViewHolder>() {

    private var image = arrayOf(R.drawable.offer, R.drawable.img, R.drawable.offer3,
        R.drawable.offer2
    )



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_offers,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemImage.setImageResource(image[position])
    }

    override fun getItemCount(): Int {
        return image.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView


        init {
            itemImage = itemView.findViewById(R.id.imageIV)

        }
    }

}

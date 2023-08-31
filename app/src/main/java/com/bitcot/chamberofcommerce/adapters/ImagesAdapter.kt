package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class ImagesAdapter: RecyclerView.Adapter<ImagesAdapter.ViewHolder>() {



    private var image = arrayOf(R.drawable.comp, R.drawable.comp2, R.drawable.comp3,
        R.drawable.comp
    )


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_businessdetail,parent,false)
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
            itemImage = itemView.findViewById(R.id.companyIV)


        }
    }

}

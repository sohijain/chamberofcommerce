package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class AllReviewsAdapter: RecyclerView.Adapter<AllReviewsAdapter.ViewHolder>() {


    private var details = arrayOf("Jonathan Nolan","Jonathan Nolan","Jonathan Nolan","Jonathan Nolan")

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_all_reviews,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemDetail.text = details[position]

    }

    override fun getItemCount(): Int {
        return details.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemDetail: TextView


        init {
            itemDetail = itemView.findViewById(R.id.profileNameTV)

        }
    }

}

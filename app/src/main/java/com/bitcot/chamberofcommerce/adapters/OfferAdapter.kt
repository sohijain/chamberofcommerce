package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class OfferAdapter(private val offerList : List<Offersdata>): RecyclerView.Adapter<OfferAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_offers, parent, false)

        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val offersdata = offerList[position]
        
        holder.offerimg.setImageResource(offersdata.image)

    }

    override fun getItemCount(): Int {
        return offerList.size
    }
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val offerimg: ImageView = itemView.findViewById(R.id.offerimg)

    }
}

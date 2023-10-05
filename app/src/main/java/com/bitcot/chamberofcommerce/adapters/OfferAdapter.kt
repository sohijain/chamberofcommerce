package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData

class OfferAdapter(private val listener: OnItemClickListener): RecyclerView.Adapter<OfferAdapter.ViewHolder>() {

    private var image = arrayOf(R.drawable.offer, R.drawable.img, R.drawable.offer3,
        R.drawable.offer2
    )

    private var offerList = (arrayListOf<BusinessMarketingListData>())


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_offers,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemImage.setImageResource(image[position])
        holder.cardView.setOnClickListener { listener.itemClick(position) }
    }

    override fun getItemCount(): Int {
        return image.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView
        var cardView = itemView.findViewById<CardView>(R.id.card_view)


        init {
            itemImage = itemView.findViewById(R.id.offerimageIV)

        }


    }
    interface OnItemClickListener{
        fun itemClick(position: Int)
    }

}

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
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData

class OfferAdapter(private val listener: OnItemClickListener):
    RecyclerView.Adapter<OfferAdapter.ViewHolder>() {

    private var offerList = (arrayListOf<BusinessMarketingListData>())


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_offers,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemName.text = offerList[position].business_name
        if (offerList[position].image!!.isEmpty() == true) {
            holder.itemImage.load(R.drawable.comp)
        }else {
            holder.itemImage.load(offerList[position].image)
        }

        holder.cardView.setOnClickListener { listener.itemClick(position,offerList[position]) }
    }

    override fun getItemCount(): Int {
        return offerList.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView
        var itemName : TextView
        var cardView = itemView.findViewById<CardView>(R.id.featuredBusinessCV)


        init {
            itemImage = itemView.findViewById(R.id.imageIV)
            itemName = itemView.findViewById(R.id.bussinessNameTV)

        }


    }
    interface OnItemClickListener{
        fun itemClick(position: Int, data: BusinessMarketingListData)
    }

    fun updatePublic(list: List<BusinessMarketingListData>) {
        offerList.clear()
        offerList.addAll(list)
        notifyDataSetChanged()
    }

}

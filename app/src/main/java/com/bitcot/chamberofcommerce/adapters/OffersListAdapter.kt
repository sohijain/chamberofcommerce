package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.views.fragments.OffersFragment

class OffersListAdapter(private val listener: onItemClickListener):
    RecyclerView.Adapter<OffersListAdapter.ViewHolder>() {

    private var name =  arrayOf("Panda Express","Starbucks","KFC","Burger King")
    private var image = arrayOf(R.drawable.offerslist, R.drawable.image_a, R.drawable.image_c,
        R.drawable.image_b
    )
    private var offerList = (arrayListOf<BusinessMarketingListData>())


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_offers_listing,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemName.text = offerList[position].business_name
        holder.offerAddressTv.text = offerList[position].description
        if (offerList[position].image!!.isEmpty() == true) {
            holder.profileIV.load(R.drawable.comp)
        }else {
            holder.profileIV.load(offerList[position].image)
        }

      //  holder.profileIV.setImageResource(image[position])
        holder.cardView.setOnClickListener { listener.itemClick(position,offerList[position]) }

    }

    override fun getItemCount(): Int {
        return offerList.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemName: TextView
        var offerAddressTv: TextView
        var profileIV: ImageView
        var cardView = itemView.findViewById<CardView>(R.id.card_view)


        init {
            itemName = itemView.findViewById(R.id.nameTV)
            offerAddressTv = itemView.findViewById(R.id.offerAddressTv)
            profileIV = itemView.findViewById(R.id.profileIV)

        }
    }
    interface onItemClickListener {
        fun itemClick(position: Int, data: BusinessMarketingListData)
    }

    fun updatePublic(list: List<BusinessMarketingListData>) {
        offerList.clear()
        offerList.addAll(list)
        notifyDataSetChanged()
    }

}

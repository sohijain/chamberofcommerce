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
import com.bitcot.chamberofcommerce.views.fragments.MyOffersFragment

class MyBusinessOffersAdapter(myOffersFragment: MyOffersFragment) : RecyclerView.Adapter<MyBusinessOffersAdapter.ViewHolder>() {

//    private var name =  arrayOf("Panda Express","Starbucks","KFC","Burger King")
//    private var image = arrayOf(
//        R.drawable.offerslist, R.drawable.image_a, R.drawable.image_c,
//        R.drawable.image_b
//    )
       private var title = (arrayListOf<BusinessMarketingListData>())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_mybusinessoffers,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemName.text = title[position].title
        holder.offersName.text = title[position].business_name
        holder.profileIV.load(title[position].image)
//        holder.offerCV.setOnClickListener { listener.itemClick(position) }
        holder.address.text = title[position].description


    }

    override fun getItemCount(): Int {
        return title.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemName: TextView
        var profileIV: ImageView
        var offersName : TextView
        var address : TextView
        var offerCV = itemView.findViewById<CardView>(R.id.offersCV)
        var status : ImageView


        init {
            itemName = itemView.findViewById(R.id.eventsAndOffersTV)
            offersName =  itemView.findViewById(R.id.offersNameTV)
            address = itemView.findViewById(R.id.addressTV)
            profileIV = itemView.findViewById(R.id.profileIV)
            offerCV = itemView.findViewById(R.id.offersCV)
            status = itemView.findViewById(R.id.statusIV)
        }
    }
//    interface onItemClickListener {
//        fun itemClick(position: Int)
//    }

    fun updatePublic(list: List<BusinessMarketingListData>) {
        title.clear()
        title.addAll(list)
        notifyDataSetChanged()
    }


}

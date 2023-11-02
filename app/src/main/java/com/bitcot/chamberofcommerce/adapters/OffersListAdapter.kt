package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Filter
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.views.fragments.OffersFragment

class OffersListAdapter(private val listener: onItemClickListener):
    RecyclerView.Adapter<OffersListAdapter.ViewHolder>() {

    private var offerList = (arrayListOf<BusinessMarketingListData>())

    val Listing: List<BusinessMarketingListData> = arrayListOf()


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_offers_listing,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemName.text = offerList[position].business_name
        holder.offersTv.text = offerList[position].title
        holder.offerAddressTv.text = offerList[position].description
        if (offerList[position].image!!.isEmpty() == true) {
            holder.profileIV.load(R.drawable.comp)
        }else {
            holder.profileIV.load(offerList[position].image)
        }
        holder.cardView.setOnClickListener { listener.itemClick(position,offerList[position]) }

    }

    override fun getItemCount(): Int {
        return offerList.size
    }

    var searchFilterList: List<BusinessMarketingListData> = Listing

    fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val charSearch = constraint.toString()
                if (charSearch.isEmpty()) {
                    searchFilterList = Listing as ArrayList<BusinessMarketingListData>
                } else {
                    val resultList = ArrayList<BusinessMarketingListData>()
                    for (row in Listing) {
                        val condition1 = row.business_name?.toLowerCase()
                            ?.contains(
                                constraint.toString()
                                    .toLowerCase()
                            )
                        val condition2 = row.business_name?.toLowerCase()
                            ?.contains(constraint.toString().toLowerCase())


                        if (condition1!! || condition2!!) {
                            resultList.add(row)
                        }
                    }
                    searchFilterList = resultList
                }
                val filterResults = FilterResults()
                filterResults.values = searchFilterList
                return filterResults

            }

            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                searchFilterList = results?.values as ArrayList<BusinessMarketingListData>
                notifyDataSetChanged()

            }
        }
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemName: TextView
        var offerAddressTv: TextView
        var offersTv : TextView
        var profileIV: ImageView
        var cardView = itemView.findViewById<CardView>(R.id.card_view)


        init {
            itemName = itemView.findViewById(R.id.nameTV)
            offerAddressTv = itemView.findViewById(R.id.offerAddressTv)
            profileIV = itemView.findViewById(R.id.profileIV)
            offersTv = itemView.findViewById(R.id.offersTv)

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

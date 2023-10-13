package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import de.hdodenhof.circleimageview.CircleImageView

class MyBusinessOffersAdapter(private val mCtx: Context, private val listener: OnItemClickListener) :
    RecyclerView.Adapter<MyBusinessOffersAdapter.ViewHolder>() {

    private var title = (arrayListOf<MyActivityListData>())


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mybusinessoffers, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (title != null && title.size > 0) {
            holder.businessname.text = title[position].title
            holder.itemOffers.setOnClickListener { listener.itemClick(position, title[position]) }
            holder.title.text = title[position].company_name
            holder.addressTV.text = title[position].description?.trim()
            try {
                if (title[position].image?.isEmpty() == true) {
                    holder.itemImage.load(R.drawable.comp)
                } else {
                    holder.itemImage.load(title[position].image)
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

            when (title[position]._status) {
                "approved" -> {
                    holder.status.setImageResource(R.drawable.approved)
                    holder.view.setBackgroundColor(mCtx.resources.getColor(R.color.green_status))
                }
                "decline" -> {
                    holder.status.setImageResource(R.drawable.decline)
                    holder.view.setBackgroundColor(mCtx.resources.getColor(R.color.red_status))
                }
                "panding" -> {
                    holder.status.setImageResource(R.drawable.pending)
                    holder.view.setBackgroundColor(mCtx.resources.getColor(R.color.yellow_status))
                }
            }
        }

    }

    override fun getItemCount(): Int {
        Log.d(ContentValues.TAG, "MyOffersListingSize: ${title.size}")
        return title.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var itemImage: CircleImageView
        var businessname: TextView
        var title: TextView
        var itemOffers: CardView
        var addressTV: TextView
        var status: ImageView
        var view: View


        init {
            itemImage = itemView.findViewById(R.id.profileIV)
            businessname = itemView.findViewById(R.id.eventsAndOffersTV)
            title = itemView.findViewById(R.id.offersNameTV)
            itemOffers = itemView.findViewById(R.id.offersCV)
            addressTV = itemView.findViewById(R.id.addressTV)
            status = itemView.findViewById(R.id.statusIV)
            view = itemView.findViewById(R.id.view_offers)


        }
    }

    interface OnItemClickListener {
        fun itemClick(position: Int, data: MyActivityListData)

    }

    fun updatePublic(list: List<MyActivityListData>) {
        title.clear()
        title.addAll(list)
        notifyDataSetChanged()
    }

}
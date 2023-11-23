package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy

class RecentSearchTagAdapter(var context: Context, var businessList: ArrayList<Listing>) :
    RecyclerView.Adapter<RecentSearchTagAdapter.ViewHolder>() {
    private val categoryAdapter = TagsListAdapter(context)
    var onConnected: ((Int, String, String, String, String) -> Unit)? = null
    var onImage: ((Int, String, String) -> Unit)? = null

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): RecentSearchTagAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_recent_searches, parent, false)
        )
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.name.text = "${businessList[position].name}"

//        if (businessList[position].portfolio.isEmpty() == true) {
//            holder.profileimage.load(R.drawable.comp)
//        } else {
//            holder.profileimage.load(businessList[position].portfolio.get(0).url)
//        }
        if (businessList[position].portfolio.isEmpty()) {
//            holder.profileimage.load(R.drawable.comp)
            Glide.with(context)
                .load(R.drawable.placeholder)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .skipMemoryCache(true)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(holder.profileimage)

        } else {
//            holder.profileimage.load(businessList[position].portfolio.get(0).url)
            Glide.with(context)
                .load(businessList[position].portfolio.get(0).url)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .skipMemoryCache(true)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(holder.profileimage)

        }
        if (businessList[position].averageRating == null) {
            holder.rating.rating = 0.0f
        } else {
            holder.rating.rating = businessList[position].averageRating ?: 0f
        }

        if (businessList[position].isOpen == 1) {
            holder.open.text = "Open"
            holder.open.setTextColor(ContextCompat.getColor(context, R.color.green))
            holder.open.setBackgroundResource(R.drawable.boxborder) // Replace with your drawable resource
        } else {
            holder.open.text = "Closed"
            holder.open.setTextColor(ContextCompat.getColor(context, R.color.red))
            holder.open.setBackgroundResource(R.drawable.boxredbored) // Replace with your drawable resource
        }

        val currentBusiness = businessList[position]

        // Set the data for the inner CategoryAdapter
        holder.recyclerView.adapter = categoryAdapter
        categoryAdapter.businessList =
            currentBusiness.category // Pass the entire ArrayList<Category>
        categoryAdapter.notifyDataSetChanged()

        if (businessList[position].category.isEmpty()) {
            holder.bmiTV.visibility = View.VISIBLE // Show "No Tags Found" text
            holder.recyclerView.visibility = View.GONE // Hide the RecyclerView
        } else {
            holder.bmiTV.visibility = View.GONE // Hide "No Tags Found" text
            holder.recyclerView.visibility = View.VISIBLE // Show the RecyclerView
        }
    }

    override fun getItemCount(): Int {
        return businessList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileimage: ImageView = itemView.findViewById(R.id.imageIV)
        val name: TextView = itemView.findViewById(R.id.bussinessNameTV)
        val bmiTV: TextView = itemView.findViewById(R.id.bmiTV)
        val scan: ImageView = itemView.findViewById(R.id.scanIV)
        val open: TextView = itemView.findViewById(R.id.openTV)
        val rating: RatingBar = itemView.findViewById(R.id.ratingBar)
        val mainLay: ConstraintLayout = itemView.findViewById(R.id.sub1Lay)
        val recyclerView: RecyclerView = itemView.findViewById(R.id.recentSearchRV)

        init {
            mainLay.setOnClickListener {
                onConnected?.invoke(
                    absoluteAdapterPosition,
                    businessList[absoluteAdapterPosition]._id!!,
                    businessList[absoluteAdapterPosition].userId!!,
                    businessList[absoluteAdapterPosition].qr_url!!,
                    businessList[absoluteAdapterPosition].name!!
                )
            }
            scan.setOnClickListener {
                onImage?.invoke(
                    absoluteAdapterPosition,
                    businessList[absoluteAdapterPosition].name!!,
                    businessList[absoluteAdapterPosition].qr_url!!
                )
            }
        }

    }

    fun updateBusinessList(list: List<Listing>) {
        businessList.clear()
        businessList.addAll(list)
//        businessList.sortWith(compareBy { it.name?.toLowerCase() })
        notifyDataSetChanged()

    }

}

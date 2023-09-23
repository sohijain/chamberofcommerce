package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.content.res.ColorStateList
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessListingData
import com.bitcot.chamberofcommerce.models.gson.Listing

class RecentSearchTagAdapter(private val context: Context,private val listener : RecentSearchTagAdapter.OnItemClickListener): RecyclerView.Adapter<RecentSearchTagAdapter.ViewHolder>() {
    var businessList: ArrayList<BusinessListingData> = arrayListOf()

    var onConnected: ((Int) -> Unit)? = null
    var onImage: ((Int) -> Unit)? = null

//    private var title = arrayOf("One", "Two", "Three", "Four")

//    private var ratings = arrayOf(4.5f, 3.0f, 5.0f, 2.5f)

//    private var details = arrayOf("open","open","open","open")

//    private var image = arrayOf(
//        R.drawable.comp3, R.drawable.comp, R.drawable.comp2,
//        R.drawable.businessdetail
//    )


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recent_searches, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = businessList[position]

        holder.itemTitle.text = "${currentItem.listing.companyName}"

//        holder.itemDetail.text = details[position]
//        holder.itemprofile.setImageResource(image[position])
        if (currentItem.portfolio!=null){
            holder.itemprofile.load(currentItem.listing.portfolio.get(0).url)
        }
        else{
            holder.itemprofile.load(R.drawable.splash)
        }

        holder.open.text = "${currentItem.listing.isOpen}"
        holder.cardview.setOnClickListener { listener.itemClick(position) }
        holder.ratingBar.rating = currentItem.listing.averageRating?.toFloat()?:1f // Set the rating value

        // Set rating color based on the rating value
        val ratingColor = getRatingColor(currentItem.listing.averageRating?.toFloat()?:1f)
        holder.ratingBar.progressTintList = ColorStateList.valueOf(ratingColor)


//        val tags = listOf("Tag 1", "Tag 2", "Tag 3") // Replace with your actual data

        // Set up the inner RecyclerView adapter
        val tagAdapter = TagsListAdapter(currentItem.listing.category)
        val layoutManager =
            LinearLayoutManager(holder.itemView.context, LinearLayoutManager.HORIZONTAL, false)

        // Access innerRecyclerView property from ViewHolder
        holder.innerRecyclerView.layoutManager = layoutManager
        holder.innerRecyclerView.adapter = tagAdapter
    }

    override fun getItemCount(): Int {
        return businessList.size
    }

    private fun getRatingColor(rating: Float): Int {
        // Customize this function to set color based on your rating thresholds
        return when {
            rating >= 4.0f -> ContextCompat.getColor(context, R.color.yellow)
            rating >= 3.0f -> ContextCompat.getColor(context, R.color.yellow)
            else -> ContextCompat.getColor(context, R.color.yellow)
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var itemImage: ImageView
        var itemprofile: ImageView
        var itemTitle: TextView
        var innerRecyclerView: RecyclerView = itemView.findViewById(R.id.recentSearchRV)
        var ratingBar: RatingBar = itemView.findViewById(R.id.ratingBar)
        var cardview : CardView = itemView.findViewById(R.id.recentSearchCV)
        var open : TextView = itemView.findViewById(R.id.openTV)
        init {
            itemprofile = itemView.findViewById(R.id.imageIV)
            itemImage = itemView.findViewById(R.id.scanIV)
            itemTitle = itemView.findViewById(R.id.bussinessNameTV)
            cardview = itemView.findViewById(R.id.recentSearchCV)

            itemImage.setOnClickListener {
                onConnected?.invoke(absoluteAdapterPosition)
            }
//            itemprofile.setOnClickListener {
//                onImage?.invoke(absoluteAdapterPosition)
//            }

            Log.d("Adapter", "Initial businessList size: ${businessList.size}")
        }

    }

    fun updateBusinessList(list: ArrayList<BusinessListingData>) {
        this.businessList = list
        notifyDataSetChanged()

        Log.d("Adapter", "Updated businessList size: ${businessList.size}")
    }


    interface OnItemClickListener{
        fun itemClick(position: Int)
    }
}

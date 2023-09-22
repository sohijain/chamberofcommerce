package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.content.res.ColorStateList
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
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Listing

class RecentSearchAdapter(private val context: Context, private val listener : OnItemClickListener): RecyclerView.Adapter<RecentSearchAdapter.ViewHolder>() {
//    var tagList: ArrayList<tags> = arrayListOf()
    var onConnected: ((Int) -> Unit)? = null
    var onImage: ((Int) -> Unit)? = null

    private var title =  arrayOf("Business","Business","Business","Business")

    private var ratings = arrayOf(4.5f, 3.0f, 5.0f, 2.5f)
//
//    private var details = arrayOf("open","open","open","open")
//
    private var image = arrayOf(R.drawable.business, R.drawable.businessdetail, R.drawable.comp3,
    R.drawable.comp
)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_featuredbusiness,parent,false)
        return ViewHolder(v)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//        val currentItem = tagList[position]
        holder.itemTitle.text = title[position]
//        holder.itemDetail.text = details[position]
        holder.itemprofile.setImageResource(image[position])
        holder.cardView.setOnClickListener { listener.itemClick(position) }
        holder.ratingBar.rating = ratings[position] // Set the rating value

        // Set rating color based on the rating value
        val ratingColor = getRatingColor(ratings[position])
        holder.ratingBar.progressTintList = ColorStateList.valueOf(ratingColor)

        val tags = arrayListOf("Tag 1", "Tag 2", "Tag 3") // Replace with your actual data

        // Set up the inner RecyclerView adapter
        val tagAdapter = TagAdapter(tags)
        val layoutManager = LinearLayoutManager(holder.itemView.context, LinearLayoutManager.HORIZONTAL, false)

        // Access innerRecyclerView property from ViewHolder
        holder.innerRecyclerView.layoutManager = layoutManager
        holder.innerRecyclerView.adapter = tagAdapter
    }



    override fun getItemCount(): Int {
        return title.size
    }

    private fun getRatingColor(rating: Float): Int {
        // Customize this function to set color based on your rating thresholds
        return when {
            rating >= 4.0f -> ContextCompat.getColor(context, R.color.yellow)
            rating >= 3.0f -> ContextCompat.getColor(context, R.color.yellow)
            else -> ContextCompat.getColor(context, R.color.yellow)
        }
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView
        var itemprofile: ImageView
        var itemTitle: TextView
        var innerRecyclerView: RecyclerView = itemView.findViewById(R.id.recentSearchRV)
        var ratingBar: RatingBar = itemView.findViewById(R.id.ratingBar)
        var cardView : CardView = itemView.findViewById(R.id.featuredBusinessCV)


        init {
            itemprofile = itemView.findViewById(R.id.imageIV)
            itemImage = itemView.findViewById(R.id.scanIV)
            itemTitle = itemView.findViewById(R.id.bussinessNameTV)
            cardView = itemView.findViewById(R.id.featuredBusinessCV)

            itemImage.setOnClickListener {
                onConnected?.invoke(absoluteAdapterPosition)
            }
//            itemprofile.setOnClickListener {
//                onImage?.invoke(absoluteAdapterPosition)
//            }

        }
    }
    interface OnItemClickListener{
        fun itemClick(position: Int)
    }

}

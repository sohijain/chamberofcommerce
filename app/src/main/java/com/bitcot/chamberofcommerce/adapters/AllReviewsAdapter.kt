package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessListing
import com.bitcot.chamberofcommerce.models.gson.Review
import com.bitcot.chamberofcommerce.models.gson.ReviewsList

class AllReviewsAdapter: RecyclerView.Adapter<AllReviewsAdapter.ViewHolder>() {

    var reviewsList: ArrayList<Review> = ArrayList()
//    private var details = arrayOf("Jonathan Nolan","Jonathan Nolan","Jonathan Nolan","Jonathan Nolan")

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_all_reviews,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemName.text = reviewsList[position].userName
        holder.itemReview.text = reviewsList[position].review
        if (reviewsList[position].rating == null) {
            holder.itemRating.rating = 0.0f
        } else {
            holder.itemRating.rating = (reviewsList[position].rating ?: 0f).toFloat()
        }
    }

    override fun getItemCount(): Int {
        Log.d(ContentValues.TAG, "Myrateand reviewListingSize: ${reviewsList.size}")
        return reviewsList.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemName: TextView
        var itemReview : TextView
        var itemRating : RatingBar


        init {
            itemName = itemView.findViewById(R.id.profileNameTV)
            itemReview = itemView.findViewById(R.id.descpTv)
            itemRating = itemView.findViewById(R.id.ratingBar)



        }
    }

    fun updateReviewList(list: List<Review>) {
        reviewsList.clear()
        reviewsList.addAll(list)
        notifyDataSetChanged()
    }

}

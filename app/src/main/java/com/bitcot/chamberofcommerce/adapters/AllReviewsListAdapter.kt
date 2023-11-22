package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.models.gson.OperatingHoursData
import com.bitcot.chamberofcommerce.models.gson.Review
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Date

class AllReviewsListAdapter(var context: Context): RecyclerView.Adapter<AllReviewsListAdapter.ViewHolder>() {

    val reviewLists: ArrayList<Review> = ArrayList()

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): AllReviewsListAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_reviews_list, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val createdAt = reviewLists[position].created_at
        val timestamp = createdAt?._seconds?.times(1000L)?.plus(createdAt?._nanoseconds?.div(1000000L) ?: 0L) ?: 0L

        val formatter = SimpleDateFormat("MM/dd/yyyy")
        val dateString: String = formatter.format(Date(timestamp))
        holder.date.text = dateString

        holder.name.text = reviewLists[position].userName

        if (reviewLists[position].rating == null) {
            holder.rating.rating = 0.0f
        } else {
            holder.rating.rating = reviewLists[position].rating ?: 0f
        }

        holder.description.text = reviewLists[position].review


    }

    override fun getItemCount(): Int {
        return reviewLists.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.profileNameTV)
        val rating: RatingBar = itemView.findViewById(R.id.ratingBar)
        val description: TextView = itemView.findViewById(R.id.descpTv)
        val date : TextView = itemView.findViewById(R.id.dateTv)
    }
    fun updatePublic(list: List<Review>) {
        reviewLists.clear()
        reviewLists.addAll(list)
        notifyDataSetChanged()

    }

}

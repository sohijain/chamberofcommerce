package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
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
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Listing

class RecentSearchTagAdapter(var context: Context): RecyclerView.Adapter<RecentSearchTagAdapter.ViewHolder>() {
    val businessList: ArrayList<Listing> = ArrayList()
    private val categoryAdapter = TagsListAdapter(context)
    var onConnected: ((Int) -> Unit)? = null
    var onImage: ((Int) -> Unit)? = null

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): RecentSearchTagAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_recent_searches, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        if (businessList[position].companyName != null ){
            holder.name.text = "${businessList[position].companyName}"
        }

        if (businessList[position].portfolio.isEmpty()==true){
//            holder.profileimage.load(R.drawable.avatar)
        }else{
            holder.profileimage.load(businessList[position].portfolio.get(0).url)
        }
        if (businessList[position].averageRating == null){
            holder.rating.rating = 0.0f
        }else{
            holder.rating.rating = businessList[position].averageRating ?: 0f
        }

        val currentBusiness = businessList[position]

        // Set the data for the inner CategoryAdapter
        holder.recyclerView.adapter = categoryAdapter
        categoryAdapter.businessList = currentBusiness.category // Pass the entire ArrayList<Category>
        categoryAdapter.notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        Log.d(ContentValues.TAG, "getItemCount: ${businessList.size}")
        return businessList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val profileimage : ImageView = itemView.findViewById(R.id.imageIV)
        val name : TextView = itemView.findViewById(R.id.bussinessNameTV)
        val scan : ImageView = itemView.findViewById(R.id.scanIV)
        val open : TextView = itemView.findViewById(R.id.openTV)
        val rating : RatingBar = itemView.findViewById(R.id.ratingBar)
        val mainLay : CardView = itemView.findViewById(R.id.recentSearchCV)
        val recyclerView : RecyclerView = itemView.findViewById(R.id.recentSearchRV)

        init {
            mainLay.setOnClickListener {
                onConnected?.invoke(absoluteAdapterPosition)
            }
        }

    }

    fun updateBusinessList(list: List<Listing>) {
       businessList.clear()
        businessList.addAll(list)
        notifyDataSetChanged()
    }


    interface OnItemClickListener{
        fun itemClick(position: Int)
    }
}

package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView.OnItemClickListener
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.ToggleButton
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Listing

class SearchResultsAdapter(var context: Context, var businessList: ArrayList<Listing>, private val listener: OnItemClickListener) :
    RecyclerView.Adapter<SearchResultsAdapter.ViewHolder>() {
    var onConnected: ((Int, String) -> Unit)? = null
    var onDirection: ((Int, String) -> Unit)? = null
    var onCall: ((Int, String) -> Unit)? = null
    var onImage: ((Int, String) -> Unit)? = null
    var isFav: Boolean = false

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): SearchResultsAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_search_results, parent, false)
        )
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        Log.d(ContentValues.TAG, "companyNameeeeeeeeeeeeee: ${businessList[position].name}")
        holder.name.text = "${businessList[position].name}"

        if (businessList[position].portfolio.isEmpty() == true) {
            holder.profileimage.load(R.drawable.comp)
        }else {
            holder.profileimage.load(businessList[position].portfolio.get(0).url)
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
            holder.open.text = "Close"
            holder.open.setTextColor(ContextCompat.getColor(context, R.color.red))
            holder.open.setBackgroundResource(R.drawable.boxredbored) // Replace with your drawable resource
        }

        holder.totalfav.text = "${businessList[position].totalFavorites} others liked this business";

        holder.ivFav.setOnClickListener {
            Log.d("S_TAG", "onBindViewHolder: ${holder.ivFav.isChecked}")
            if (holder.ivFav.isChecked) {
                listener.fav(position, 1)
            } else {
                listener.fav(position, 0)
            }
        }

    }
    override fun getItemCount(): Int {
        Log.d(ContentValues.TAG, "getItemCount: ${businessList.size}")
        return businessList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profileimage: ImageView = itemView.findViewById(R.id.imageIV)
        val name: TextView = itemView.findViewById(R.id.bussinessNameTV)
        val scan: ImageView = itemView.findViewById(R.id.scanIV)
        val open: TextView = itemView.findViewById(R.id.openTV)
        val rating: RatingBar = itemView.findViewById(R.id.ratingBar)
        val totalfav: TextView = itemView.findViewById(R.id.tvDetail)
        val mainLay: ConstraintLayout = itemView.findViewById(R.id.sub1Lay)
        val ivFav: ToggleButton = itemView.findViewById(R.id.ivFav)
        val direction: TextView = itemView.findViewById(R.id.directionTV)
        val call: TextView = itemView.findViewById(R.id.callTV)

        init {
            mainLay.setOnClickListener {
                onConnected?.invoke(
                    absoluteAdapterPosition,
                    businessList[absoluteAdapterPosition]._id!!
                )
            }

            direction.setOnClickListener {
                onDirection?.invoke(
                    absoluteAdapterPosition,
                    businessList[absoluteAdapterPosition].location!!
                )
            }

            call.setOnClickListener {
                onCall?.invoke(
                    absoluteAdapterPosition,
                    businessList[absoluteAdapterPosition].phone!!
                )
            }

            scan.setOnClickListener {
                onImage?.invoke(absoluteAdapterPosition,
                    businessList[absoluteAdapterPosition].name!!
                )
            }

//            ivFav.setOnClickListener {
//                val favImage = if (isFav) R.drawable.baseline_detail_favorite_24 else R.drawable.baseline_detail_two_favorite_24
//                ivFav.setImageResource(favImage)
//            }
        }

    }

    fun updateBusinessList(list: List<Listing>) {
        businessList.clear()
        businessList.addAll(list)
        notifyDataSetChanged()

    }
    interface OnItemClickListener{
        fun fav(position: Int, isSelected : Int)
    }

}


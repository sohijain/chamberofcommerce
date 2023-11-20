package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView.OnItemClickListener
import android.widget.Filter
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

class FavouritesListAdapter(var context: Context, var businessList: ArrayList<Listing>
) :
    RecyclerView.Adapter<FavouritesListAdapter.ViewHolder>() {
    var onConnected: ((Int,  String,String,String,String) -> Unit)? = null
    var onDirection: ((Int, String) -> Unit)? = null
    var onCall: ((Int, String) -> Unit)? = null
    var onImage: ((Int, String, String) -> Unit)? = null
    var onFav: ((Int, String) -> Unit)? = null
    val Listing: List<Listing> = arrayListOf()

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): FavouritesListAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_search_results, parent, false)
        )
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val totalFavorites = businessList[position].totalFavorites ?: 0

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
            holder.open.text = "Closed"
            holder.open.setTextColor(ContextCompat.getColor(context, R.color.red))
            holder.open.setBackgroundResource(R.drawable.boxredbored) // Replace with your drawable resource
        }

        if (totalFavorites > 1) {
            // If there are others who liked the business
            holder.totalfav.text = "You and ${totalFavorites - 1} others liked this business"
        } else {
            // If you are the only one who liked the business
            holder.totalfav.text = "You liked this business"
        }
        holder.ivFav.setBackgroundResource(R.drawable.baseline_detail_two_favorite_24)


    }
    override fun getItemCount(): Int {
        return businessList.size
    }

    var searchFilterList: List<Listing> = Listing

    fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val charSearch = constraint.toString()
                if (charSearch.isEmpty()) {
                    searchFilterList = Listing as ArrayList<Listing>
                } else {
                    val resultList = ArrayList<Listing>()
                    for (row in Listing) {
                        val condition1 = row.name?.toLowerCase()
                            ?.contains(
                                constraint.toString()
                                    .toLowerCase()
                            )
                        val condition2 = row.name?.toLowerCase()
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
                searchFilterList = results?.values as ArrayList<Listing>
                notifyDataSetChanged()

            }
        }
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
                    businessList[absoluteAdapterPosition]._id!!,
                    businessList[absoluteAdapterPosition].userId!!,
                    businessList[absoluteAdapterPosition].qr_url!!,
                    businessList[absoluteAdapterPosition].name!!
                )
            }

            ivFav.setOnClickListener {
                onFav?.invoke(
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
                    businessList[absoluteAdapterPosition].name!!,
                    businessList[absoluteAdapterPosition].qr_url!!

                )
            }
        }

    }

    fun updateBusinessList(list: List<Listing>) {
        businessList.clear()
        businessList.addAll(list)
        notifyDataSetChanged()

    }

    fun removeAt(position: Int){
        businessList.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position,businessList.size)
    }
}


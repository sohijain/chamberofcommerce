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
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class SearchResultsAdapter(
    private val context: Context,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<SearchResultsAdapter.ViewHolder>() {

    var onConnected: ((Int) -> Unit)? = null
    var onImage: ((Int) -> Unit)? = null
    var isFav: Boolean = false

    private var ratings = arrayOf(4.5f, 3.0f, 5.0f, 2.5f)

//    private var title =  arrayOf("One","Two","Three","Four")

//    private var details = arrayOf("open","open","open","open")

    private var image = arrayOf(
        R.drawable.business, R.drawable.comp2, R.drawable.comp,
        R.drawable.businessdetail
    )
    private var title = arrayOf(
        "Business Name 1", "Business Name 2", "Business Name 3",
        "Business Name 4"
    )


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v =
            LayoutInflater.from(parent.context).inflate(R.layout.item_search_results, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemTitle.text = title[position]
        holder.itemDetail.setImageResource(image[position])
        holder.cardView.setOnClickListener { listener.itemClick(position) }
        holder.ivFav.setOnClickListener {
            listener.fav(position)
            isFav = !isFav // Toggle the favorite status
            val favImage = if (isFav) R.drawable.ic_fav else R.drawable.baseline_favorite
            holder.ivFav.setImageResource(favImage)
        }

//        holder.itemImage.setImageResource(image[position])

        holder.ratingBar.rating = ratings[position] // Set the rating value

        // Set rating color based on the rating value
        val ratingColor = getRatingColor(ratings[position])
        holder.ratingBar.progressTintList = ColorStateList.valueOf(ratingColor)


    }

    override fun getItemCount(): Int {
        return image.size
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
        var itemTitle: TextView
        var itemDetail: ImageView
        var ratingBar: RatingBar = itemView.findViewById(R.id.ratingBar)
        var ivFav: ImageView
        var cardView: CardView


        init {
            itemImage = itemView.findViewById(R.id.scanIV)
            itemTitle = itemView.findViewById(R.id.bussinessNameTV)
            itemDetail = itemView.findViewById(R.id.imageIV)
            ivFav = itemView.findViewById(R.id.ivFav)
            cardView = itemView.findViewById(R.id.searchResultCV)


            itemImage.setOnClickListener {
                onConnected?.invoke(absoluteAdapterPosition)
            }
//            itemDetail.setOnClickListener {
//                onImage?.invoke(absoluteAdapterPosition)
//            }
            /* ivFav.setOnClickListener {
                 isFav = !isFav // Toggle the favorite status
                 updateFavImage() // Update the color based on the favorite status
             }*/
        }


    }

    interface OnItemClickListener {
        fun itemClick(position: Int)
        fun fav(position: Int)

    }

}

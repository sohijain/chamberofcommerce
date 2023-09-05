package com.bitcot.chamberofcommerce.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class SearchResultsAdapter: RecyclerView.Adapter<SearchResultsAdapter.ViewHolder>() {

    var onConnected: ((Int) -> Unit)? = null
    var onImage: ((Int) -> Unit)? = null

//    private var title =  arrayOf("One","Two","Three","Four")

//    private var details = arrayOf("open","open","open","open")

    private var image = arrayOf(R.drawable.business, R.drawable.business, R.drawable.business,
        R.drawable.business
    )
    private var title = arrayOf("Business Name 1", "Business Name 2","Business Name 3",
        "Business Name 4"
    )


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_search_results,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemTitle.text = title[position]
        holder.itemDetail.setImageResource(image[position])
//        holder.itemImage.setImageResource(image[position])

    }

    override fun getItemCount(): Int {
        return image.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView
        var itemTitle: TextView
        var itemDetail: ImageView


        init {
            itemImage = itemView.findViewById(R.id.scanIV)
            itemTitle = itemView.findViewById(R.id.bussinessNameTV)
            itemDetail = itemView.findViewById(R.id.imageIV)

            itemImage.setOnClickListener {
                onConnected?.invoke(absoluteAdapterPosition)
            }
            itemDetail.setOnClickListener {
                onImage?.invoke(absoluteAdapterPosition)
            }

        }
    }

}

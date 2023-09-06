package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class RecentSearchAdapter: RecyclerView.Adapter<RecentSearchAdapter.ViewHolder>() {

    var onConnected: ((Int) -> Unit)? = null

    private var title =  arrayOf("Business Name 1","Business Name 2","Business Name 3","Business Name 4")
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
        holder.itemTitle.text = title[position]
//        holder.itemDetail.text = details[position]
        holder.itemprofile.setImageResource(image[position])
        val tags = listOf("Tag 1", "Tag 2", "Tag 3") // Replace with your actual data

        // Set up the inner RecyclerView adapter
        val tagAdapter = TagsListAdapter(tags)
        val layoutManager = LinearLayoutManager(holder.itemView.context, LinearLayoutManager.HORIZONTAL, false)

        // Access innerRecyclerView property from ViewHolder
        holder.innerRecyclerView.layoutManager = layoutManager
        holder.innerRecyclerView.adapter = tagAdapter
    }

    override fun getItemCount(): Int {
        return title.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView
        var itemprofile: ImageView
        var itemTitle: TextView
        var itemDetail: TextView
        var innerRecyclerView: RecyclerView = itemView.findViewById(R.id.recentSearchRV)


        init {
            itemprofile = itemView.findViewById(R.id.imageIV)
            itemImage = itemView.findViewById(R.id.scanIV)
            itemTitle = itemView.findViewById(R.id.bussinessNameTV)
            itemDetail = itemView.findViewById(R.id.openTV)

            itemImage.setOnClickListener {
                onConnected?.invoke(absoluteAdapterPosition)
            }

        }
    }

}

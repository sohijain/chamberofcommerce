package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.OperatingHoursData
import com.bitcot.chamberofcommerce.models.gson.PortfolioData
import com.bumptech.glide.Glide
import java.util.ArrayList

class ImagesAdapter(var context: Context): RecyclerView.Adapter<ImagesAdapter.ViewHolder>() {


    val imageLists: ArrayList<PortfolioData> = ArrayList()
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_businessdetail,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//        Glide.with(context)
//            .load(imageLists[position].name!!)
//            .placeholder(R.drawable.comp) // Add your placeholder image resource here
//            .into(holder.itemImage)

        if (imageLists.isEmpty()) {
//            holder.profileimage.load(R.drawable.comp)
            Glide.with(context)
                .load(R.drawable.placeholder)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(holder.itemImage)

        } else {
//            holder.profileimage.load(businessList[position].portfolio.get(0).url)
            Glide.with(context)
                .load(imageLists.get(0).url)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(holder.itemImage)
        }
    }

    override fun getItemCount(): Int {
        return imageLists.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView


        init {

            itemImage = itemView.findViewById(R.id.companyIV)


        }
    }

    fun updatePublic(list: List<PortfolioData>) {
        imageLists.clear()
        imageLists.addAll(list)
        notifyDataSetChanged()
    }

}

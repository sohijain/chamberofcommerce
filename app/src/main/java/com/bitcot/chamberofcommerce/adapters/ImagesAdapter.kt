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
import java.util.ArrayList

class ImagesAdapter(var context: Context): RecyclerView.Adapter<ImagesAdapter.ViewHolder>() {


    val imageLists: ArrayList<PortfolioData> = ArrayList()
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_businessdetail,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.itemImage.load(imageLists[position].url!!)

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

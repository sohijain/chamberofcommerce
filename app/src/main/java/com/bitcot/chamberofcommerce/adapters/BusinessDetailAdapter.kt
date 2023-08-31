package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class BusinessDetailAdapter(private val businessList : List<businessDetaildata>): RecyclerView.Adapter<BusinessDetailAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_businessdetail, parent, false)

        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val businessDetaildata = businessList[position]

        holder.company.setImageResource(businessDetaildata.image)

    }

    override fun getItemCount(): Int {
        return businessList.size
    }
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val company : ImageView = itemView.findViewById(R.id.companyIV)

    }
}
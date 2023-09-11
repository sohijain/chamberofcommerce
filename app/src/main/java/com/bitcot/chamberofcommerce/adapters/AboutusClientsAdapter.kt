package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class AboutusClientsAdapter(private val clientList : List<businessDetaildata>): RecyclerView.Adapter<AboutusClientsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_aboutus, parent, false)

        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val businessDetaildata = clientList[position]

        holder.company.setImageResource(businessDetaildata.image)

    }

    override fun getItemCount(): Int {
        return clientList.size
    }
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val company : ImageView = itemView.findViewById(R.id.companyIV)

    }
    }
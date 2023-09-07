package com.bitcot.chamberofcommerce.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R

class CategoryListAdapter(private val name: List<String>) : RecyclerView.Adapter<CategoryListAdapter.ViewHolder>() {
//    private var name =  arrayOf("Panda Express","Starbucks","KFC","Burger King")

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryListAdapter.ViewHolder {

        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_category,parent,false)
        return ViewHolder(v)

    }

    override fun onBindViewHolder(holder: CategoryListAdapter.ViewHolder, position: Int) {
        holder.itemName.text = name[position].toString()
    }

    override fun getItemCount(): Int {
       return name.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemName : TextView = itemView.findViewById(R.id.business_listTV)
    }

}
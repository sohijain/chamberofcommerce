package com.bitcot.chamberofcommerce.adapters


import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.Category
import com.bitcot.chamberofcommerce.models.gson.Listing

class TagsListAdapter(var context: Context) : RecyclerView.Adapter<TagsListAdapter.ViewHolder>() {
    var businessList: ArrayList<Category> = arrayListOf()
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): TagsListAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_tag, parent, false)
        )
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (businessList[position].name?.isEmpty() == true){

        }else{
            holder.item.text =" ${businessList[position].name}"
        }
    }

    override fun getItemCount(): Int {
        return businessList.size
    }


    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val item : TextView = itemView.findViewById(R.id.bmiTV)
    }
}


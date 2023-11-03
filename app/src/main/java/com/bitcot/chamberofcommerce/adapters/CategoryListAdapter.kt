package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.bitcot.chamberofcommerce.models.gson.Listing

class CategoryListAdapter(var context: Context, var categoryList: ArrayList<CategoryListData>) :
    RecyclerView.Adapter<CategoryListAdapter.ViewHolder>() {
    var onConnected: ((Int, String) -> Unit)? = null
    private var showAllItems = false
    private val visibleItemCount = 6

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): CategoryListAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_category, parent, false)
        )
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.name.text = "${categoryList[position].name}"

    }

    override fun getItemCount(): Int {
        return if (showAllItems) {
            categoryList.size
        } else {
            Math.min(visibleItemCount, categoryList.size)
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.bmiTV)
        var mainly: CardView = itemView.findViewById(R.id.card_view)

        init {
            mainly.setOnClickListener {
                onConnected?.invoke(
                    absoluteAdapterPosition,
                    categoryList[absoluteAdapterPosition].Id!!
                )
            }
        }

    }

    fun updateCategoryList(list: List<CategoryListData>) {
        categoryList.clear()
        categoryList.addAll(list)
        notifyDataSetChanged()

    }

    fun showAllItems() {
        showAllItems = true
        notifyDataSetChanged()
    }

    fun showOnlySixItems() {
        showAllItems = false
        notifyDataSetChanged()
    }

}

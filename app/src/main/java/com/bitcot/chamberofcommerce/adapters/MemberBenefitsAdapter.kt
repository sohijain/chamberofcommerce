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
import com.bitcot.chamberofcommerce.models.gson.MemberBenefitsDataList
import com.bitcot.chamberofcommerce.models.gson.PlanPointsDataList

class MemberBenefitsAdapter(
    var context: Context,
    var planpointsList: ArrayList<PlanPointsDataList>
) : RecyclerView.Adapter<MemberBenefitsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_memberbenefits, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val planPoints = planpointsList[position].title
        Log.d(ContentValues.TAG, "ListSizee: ${planpointsList.size}")
        if (planPoints?.isNotEmpty() == true) {
            holder.title.text = planPoints

        }
    }

    override fun getItemCount(): Int {
        Log.d(ContentValues.TAG, "MemberBenefitsSize: ${planpointsList.size}")
        return planpointsList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tvWantsAds)
    }

    fun updateBusinessList(list: ArrayList<PlanPointsDataList>) {
        Log.d(ContentValues.TAG, "updateBusinessList: Size before update: ${planpointsList.size}")
        planpointsList.clear()
        planpointsList.addAll(list)
        notifyDataSetChanged()
        Log.d(ContentValues.TAG, "updateBusinessList: Size after update: ${planpointsList.size}")
    }
}

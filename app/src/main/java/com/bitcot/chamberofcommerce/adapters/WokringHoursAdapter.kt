package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.models.gson.OperatingHoursData
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Date

class WokringHoursAdapter(var context: Context) :

    RecyclerView.Adapter<WokringHoursAdapter.ViewHolder>() {
    val workinghoursLists: ArrayList<OperatingHoursData> = ArrayList()

    var onConnected: ((Int) -> Unit)? = null
    var onDay : ((OperatingHoursData) -> Unit)?=null

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): WokringHoursAdapter.ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.item_working_days, parent, false)
        )
    }


    override fun onBindViewHolder(holder: WokringHoursAdapter.ViewHolder, position: Int) {

        try {
            if (workinghoursLists[position].start_time != null) {
                val startTime = Utils.convertTimeTo12HourFormat(workinghoursLists[position].start_time ?: "")
                val endTime = Utils.convertTimeTo12HourFormat(workinghoursLists[position].end_time ?: "")
                val startTimeWithAMPM = "$startTime AM"
                val endTimeWithAMPM = "$endTime PM"
                holder.day_time.text = "$startTimeWithAMPM - $endTimeWithAMPM"
            } else {
                holder.day_time.text = "N/A"
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }


        holder.day.setText(workinghoursLists[position].day.toString().capitalize())

        holder.day.setOnClickListener {
            workinghoursLists[position].let {
                onDay?.invoke(it)
            }
        }
    }

    override fun getItemCount(): Int {
        return workinghoursLists.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val day: TextView = itemView.findViewById(R.id.day)
        val day_time: TextView = itemView.findViewById(R.id.day_time)
        val wroking_time : ConstraintLayout = itemView.findViewById(R.id.work_time)
    }

    fun updatePublic(list: List<OperatingHoursData>) {
        workinghoursLists.clear()
        workinghoursLists.addAll(list)
        notifyDataSetChanged()
    }
}
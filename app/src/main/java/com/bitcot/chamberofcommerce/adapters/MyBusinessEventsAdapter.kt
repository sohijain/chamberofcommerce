package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues.TAG
import android.content.Context
import android.nfc.Tag
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.helpers.DateHelper
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import de.hdodenhof.circleimageview.CircleImageView

class MyBusinessEventsAdapter(private val context: Context, private val listener: OnItemClickListener) :
    RecyclerView.Adapter<MyBusinessEventsAdapter.ViewHolder>() {

    private var title = (arrayListOf<MyActivityListData>())


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mybusinessevents, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemTitle.text =
            title[position].created_at?._seconds?.times(1000L)?.let { Utils.getTimeAgo(it, context) }
        holder.itemEvent.setOnClickListener { listener.itemClick(position, title[position]) }
//        holder.itemDetail.text = title[position].description!!.trim()
        holder.itemDetail.text = title[position].company_name?.trim()
        holder.itemDateNumber.text = title[position].start_date

        val dateNumber = DateHelper.getDateFromString(title[position].start_date ?: "")

        holder.itemDateNumber.text = DateHelper.formatDateToDayWithLeadingZero(dateNumber!!)
        holder.itemDateMonth.text = title[position].start_date
        val dateMonth = DateHelper.getDateFromString(title[position].start_date ?: "")
        holder.itemDateMonth.text = DateHelper.formatMonthToString(dateMonth!!)
        holder.itemDate.text = title[position].start_date + "-" + title[position].end_date
        val fullDate = DateHelper.getDateFromString(title[position].start_date ?: "")
        val fullDate1 = DateHelper.getDateFromString(title[position].end_date ?: "")
        holder.itemDate.text = DateHelper.formatDate(
            title[position].start_date ?: ""
        ) + " " + "-" + " " + DateHelper.formatDate1(title[position].end_date ?: "")

        when (title[position]._status) {
            "approved" -> {
                holder.status.setImageResource(R.drawable.approved)
                holder.view.setBackgroundColor(context.resources.getColor(R.color.green_status))
            }
            "decline" -> {
                holder.status.setImageResource(R.drawable.decline)
                holder.view.setBackgroundColor(context.resources.getColor(R.color.red))
            }
            "panding" -> {
                holder.status.setImageResource(R.drawable.pending)
                holder.view.setBackgroundColor(context.resources.getColor(R.color.yellow_status))
            }
        }
    }

    override fun getItemCount(): Int {
        Log.d(TAG, "MyEventListingSize: ${title.size}")
        return title.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var itemImage: CircleImageView
        var itemTitle: TextView
        var itemDetail: TextView
        var itemEvent: CardView
        var itemDateNumber: TextView
        var itemDateMonth: TextView
        var itemDate: TextView
        var status: ImageView
        var view: View


        init {
            itemImage = itemView.findViewById(R.id.profileIV)
            itemTitle = itemView.findViewById(R.id.profileNameTV)
            itemDetail = itemView.findViewById(R.id.immeriveTV)
            itemEvent = itemView.findViewById(R.id.eventsCV)
            itemDateNumber = itemView.findViewById(R.id.dateNumber)
            itemDateMonth = itemView.findViewById(R.id.dateMonth)
            itemDate = itemView.findViewById(R.id.dateTV)
            status = itemView.findViewById(R.id.statusIV)
            view = itemView.findViewById(R.id.view_events)


        }
    }

    interface OnItemClickListener {
        fun itemClick(position: Int, data: MyActivityListData)

    }

    fun updatePublic(list: List<MyActivityListData>) {
        title.clear()
        title.addAll(list)
        notifyDataSetChanged()
    }

}
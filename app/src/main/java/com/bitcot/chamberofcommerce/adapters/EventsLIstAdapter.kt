package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.text.Layout
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView.OnItemClickListener
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.helpers.DateHelper
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import de.hdodenhof.circleimageview.CircleImageView

class EventsLIstAdapter(private val context: Context,private val listener: OnItemClickListener) :
    RecyclerView.Adapter<EventsLIstAdapter.ViewHolder>() {

    private var title = (arrayListOf<BusinessMarketingListData>())


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_events, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemTitle.text = "Posted " + (title[position].created_at?._seconds?.times(1000L)
            ?.let { Utils.getTimeAgo(it, context) })
        holder.itemEvent.setOnClickListener { listener.itemClick(position, title[position]) }
        holder.itemDetail.text = title[position].title?.trim()
        holder.itemDateNumber.text = title[position].startDate

        val dateNumber = DateHelper.getDateFromString(title[position].startDate ?: "")

        holder.itemDateNumber.text = DateHelper.formatDateToDayWithLeadingZero(dateNumber!!)
        holder.itemDateMonth.text = title[position].startDate
        val dateMonth = DateHelper.getDateFromString(title[position].startDate ?: "")
        holder.itemDateMonth.text = DateHelper.formatMonthToString(dateMonth!!)
        holder.itemDate.text = title[position].startDate + "-" + title[position].endDate
        val fullDate = DateHelper.getDateFromString(title[position].startDate ?: "")
        val fullDate1 = DateHelper.getDateFromString(title[position].endDate ?: "")
        holder.itemDate.text = DateHelper.formatDate(
            title[position].startDate ?: ""
        ) + " " + "-" + " " + DateHelper.formatDate1(title[position].endDate ?: "")


    }

    override fun getItemCount(): Int {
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


        init {
            itemImage = itemView.findViewById(R.id.profileIV)
            itemTitle = itemView.findViewById(R.id.postTimeTV)
            itemDetail = itemView.findViewById(R.id.eventNameTV)
            itemEvent = itemView.findViewById(R.id.eventsCV)
            itemDateNumber = itemView.findViewById(R.id.dateNumber)
            itemDateMonth = itemView.findViewById(R.id.dateMonth)
            itemDate = itemView.findViewById(R.id.dateTV)

        }
    }

    interface OnItemClickListener {
        fun itemClick(position: Int, data: BusinessMarketingListData)

    }

    fun updatePublic(list: List<BusinessMarketingListData>) {
        title.clear()
        title.addAll(list)
        Log.d("PK_TAG", "updatePublic: ${title.size}")
        notifyDataSetChanged()
    }


}


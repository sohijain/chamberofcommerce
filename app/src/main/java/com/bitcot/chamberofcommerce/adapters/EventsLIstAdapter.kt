package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView.OnItemClickListener
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import de.hdodenhof.circleimageview.CircleImageView

class EventsLIstAdapter(private val listener : OnItemClickListener): RecyclerView.Adapter<EventsLIstAdapter.ViewHolder>() {

    private var title =  arrayOf("One","Two","Three","Four","Four","Five","Six","Seven","Eight","Nine","Ten","Eleven","Twelve","Thirteen","Fourteen")

//    private var details = arrayOf("open","open","open","open")
//
//    private var image = arrayOf(R.drawable.jalebi,R.drawable.jalebi,R.drawable.jalebi,R.drawable.jalebi)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v= LayoutInflater.from(parent.context).inflate(R.layout.item_events,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemTitle.text = title[position]
        holder.itemEvent.setOnClickListener { listener.itemClick(position) }
//        holder.itemDetail.text = details[position]
//        holder.itemImage.setImageResource(image[position])

    }

    override fun getItemCount(): Int {
        return title.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: CircleImageView
        var itemTitle: TextView
        var itemDetail: TextView
        var itemEvent : CardView


        init {
            itemImage = itemView.findViewById(R.id.profileIV)
            itemTitle = itemView.findViewById(R.id.profileNameTV)
            itemDetail = itemView.findViewById(R.id.immeriveTV)
            itemEvent = itemView.findViewById(R.id.eventsCV)

        }
    }
    interface OnItemClickListener{
        fun itemClick(position: Int)
    }


}

package com.bitcot.chamberofcommerce.adapters

import android.content.ContentValues
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.Card
import com.bitcot.chamberofcommerce.models.gson.PaymentListing
import java.util.ArrayList

class CardListAdapter (private var cardList: ArrayList<PaymentListing>, var context: Context) :
    RecyclerView.Adapter<CardListAdapter.MyViewHolder>() {

    var onPayClicked: ((String) -> Unit)? = null
    var selected: Boolean? = null

    private var onItemSelectedListener: OnItemSelectedListener? = null
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.partial_card_list, parent, false)
        return MyViewHolder(view)
    }

    var lastSelectedPos = 0
    var afterFirst = true
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {

        val currentItem = cardList[position]
        holder.cardno.text ="Card Number: "+ "XXXX-XXXX-XXXX-" + currentItem.card?.last4
        holder.cardexp.text ="Expiry Date: "+ currentItem.card?.expMonth+"/"+ currentItem.card?.expYear
        holder.cardtype.text ="Card Type:"+currentItem.card?.brand

        holder.btnPay.setOnClickListener(){
            onPayClicked!!.invoke(currentItem.Id.toString())
        }
        /*if (currentItem.default!! && afterFirst) {
            lastSelectedPos = position
            holder.checkbox.isChecked = currentItem.isSelected
            afterFirst = false

        }

        if (lastSelectedPos == position) {
            holder.checkbox.isChecked = currentItem.isSelected
        } else {
            holder.checkbox.isChecked = false
        }

        holder.cardno.text = "xxxx xxx xxxx ${currentItem.last4}"
        if (currentItem.name == null) {
            holder.default.text = context.resources.getString(R.string.defaults)
        } else {
            holder.default.text = context.resources.getString(R.string.defaults)
        }*/

    }

    fun setOnItemSelectedListener(listener: OnItemSelectedListener) {
        onItemSelectedListener = listener
    }

    override fun getItemCount(): Int {
        Log.d(ContentValues.TAG, "getItemCount:${cardList.size} ")
        return cardList.size

    }

    fun updateList(list: List<PaymentListing>) {
        cardList.clear()
        cardList.addAll(list)
        notifyDataSetChanged()
    }

    fun removeAt(position: Int) {
        cardList.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, cardList.size)
    }

    interface OnItemSelectedListener {
        fun onItemSelected(card: PaymentListing)
        fun onItemDeselected(card: Card)
    }


    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var cardno = itemView.findViewById<TextView>(R.id.textCardNumber)
        var cardexp = itemView.findViewById<TextView>(R.id.textExpiryDate)
        var cardtype = itemView.findViewById<TextView>(R.id.textCardType)
        var btnPay = itemView.findViewById<Button>(R.id.btnPay)
        //var default = itemView.findViewById<TextView>(R.id.defaultTV)
       // val checkbox = itemView.findViewById<CheckBox>(R.id.squareimg)
        //val delete: ImageView = itemView.findViewById(R.id.binimg)

/*
        init {
            checkbox.setOnClickListener {
                val currentItem = cardList[position]
                if (lastSelectedPos == position) {
                    lastSelectedPos = -1
                    notifyDataSetChanged()
                } else {
                    lastSelectedPos = position
                    notifyDataSetChanged()
                    onItemSelectedListener?.onItemSelected(currentItem)
                }
            }

        }
*/

        init {
        }
    }
}
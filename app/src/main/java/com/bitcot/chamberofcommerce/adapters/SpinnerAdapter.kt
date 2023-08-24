package com.bitcot.chamberofcommerce.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bitcot.chamberofcommerce.R

class SpinnerAdapter(context: Context, resource: Int, objects: Array<String>) :
    ArrayAdapter<String>(context, resource, objects) {

//    override fun getCount(): Int {
//        return super.getCount() + 1 // Add 1 for the hint item
//    }

    override fun isEnabled(position: Int): Boolean {
        // Disable the hint item so that it's not selectable
        return position != 0
    }

    @SuppressLint("ViewHolder")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
//        val view = super.getView(position, convertView, parent)
        val view = LayoutInflater.from(context).inflate(R.layout.spinner_hint_item, parent, false)
        val textView = view.findViewById<TextView>(android.R.id.text1)

        if (position == 0) {

            textView.setTextColor(ContextCompat.getColor(context, R.color.gray)) // Adjust color if needed
        } else {
            textView.setTextColor(ContextCompat.getColor(context, R.color.black)) // Adjust color if needed
        }

        return view
    }
}

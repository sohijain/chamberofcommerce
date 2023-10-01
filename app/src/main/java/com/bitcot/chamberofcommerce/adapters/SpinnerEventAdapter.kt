package com.bitcot.chamberofcommerce.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.CategoryListData

class SpinnerEventAdapter(context: Context, resource: Int, var objects: ArrayList<CategoryListData>) :
    ArrayAdapter<CategoryListData>(context, resource, objects) {
    override fun isEnabled(position: Int): Boolean {
        return position != 0
    }

    override fun getItem(position: Int): CategoryListData? {
        return objects[position]
    }

    @SuppressLint("MissingInflatedId")
    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = LayoutInflater.from(context).inflate(R.layout.spinner_event, parent, false)
        val textView = view.findViewById<TextView>(android.R.id.text1)
        val ivDropDown = view.findViewById<ImageView>(R.id.ivDropDown)
        textView.text = objects[position].name
        textView.setPadding(5, 5, 5, 5)
        ivDropDown.visibility = View.GONE
        return view
    }

    @SuppressLint("ViewHolder")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = LayoutInflater.from(context).inflate(R.layout.spinner_event, parent, false)
        val textView = view.findViewById<TextView>(android.R.id.text1)

//        val item = getItem(position)
        val item = objects[position].name

        if (item != null) {
            textView.text = item.toString() // Set the text based on the data item
            if (position == 0) {
                textView.setTextColor(
                    ContextCompat.getColor(
                        context,
                        R.color.grey
                    )
                ) // Adjust color if needed
            } else {
                textView.setTextColor(
                    ContextCompat.getColor(
                        context,
                        R.color.black
                    )
                ) // Adjust color if needed
            }
        }
        return view
    }
}
//        if (position == 0) {
//
//            textView.setTextColor(ContextCompat.getColor(context, R.color.gray)) // Adjust color if needed
//        } else {
//            textView.setTextColor(ContextCompat.getColor(context, R.color.black)) // Adjust color if needed
//        }
//
//        return view





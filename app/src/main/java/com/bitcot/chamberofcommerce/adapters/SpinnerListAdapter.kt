package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import kotlin.collections.ArrayList

class SpinnerListAdapter(context: Context, resource: Int, objects: ArrayList<BusinessTypeListData>) :
    ArrayAdapter<BusinessTypeListData>(context, resource, objects) {

    override fun isEnabled(position: Int): Boolean {
        // Disable the hint item so that it's not selectable
        return position != 0
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.spinner_typelisting, parent, false)

        val textView = view.findViewById<TextView>(android.R.id.text1)
        val item = getItem(position)

/*
        if (item != null) {
            textView.text = item.name
            if (position == 0) {
                textView.setTextColor(ContextCompat.getColor(context, R.color.grey))
            } else {
                textView.setTextColor(ContextCompat.getColor(context, R.color.black))
            }
        }
*/

        return view
    }
}

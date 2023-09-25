package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.bitcot.chamberofcommerce.models.gson.CategoryListData

class CustomAdapter(context: Context, private val categoryListData: List<CategoryListData>) :
    BaseAdapter() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    override fun getCount(): Int {
        return categoryListData.size
    }

    override fun getItem(position: Int): Any {
        return categoryListData[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            view = inflater.inflate(android.R.layout.simple_list_item_multiple_choice, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        viewHolder.nameTextView.text = categoryListData[position].name

        return view
    }

    private class ViewHolder(view: View) {
        val nameTextView: TextView = view.findViewById(android.R.id.text1)
    }
}
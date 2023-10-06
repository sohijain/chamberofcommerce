package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.TextView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.CategoryListData

class CustomAdapter(context: Context, private val categoryListData: ArrayList<CategoryListData>, private var onItemSelected : OnItemSelected) :
    BaseAdapter() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)
    private var arrCategoryListData: ArrayList<CategoryListData> = ArrayList()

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
            view = inflater.inflate(R.layout.partial_category_data, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        viewHolder.nameTextView.text = categoryListData[position].name
        viewHolder.checkBox.setOnCheckedChangeListener { p0, p1 ->
            if (p1) {
                categoryListData[position].isSelected = true
                arrCategoryListData.add(categoryListData[position])
            } else{
                categoryListData[position].isSelected = false
                arrCategoryListData.remove(categoryListData[position])
            }
            onItemSelected.onItemClick(arrCategoryListData)
        }

        viewHolder.nameTextView.text = categoryListData[position].name
        if (categoryListData.size > 0) {
            if (categoryListData[position].isSelected == true){
                viewHolder.checkBox.isChecked = true
            } else {
                viewHolder.checkBox.isChecked = false
            }
        }

        return view
    }

    private class ViewHolder(view: View) {
        val nameTextView: TextView = view.findViewById(R.id.tv_category)
        val checkBox: CheckBox = view.findViewById(R.id.checkbox_category)
    }

    interface OnItemSelected{
//        public fun onItemClick(arrCategorySelected : ArrayList<CategoryListData>)
        public fun onItemClick(arrCategorySelected : ArrayList<CategoryListData>)
    }
}
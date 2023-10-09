package com.bitcot.chamberofcommerce.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import java.util.ArrayList

class CategoryDropDownAdapter(val context: Context, var dataSource: ArrayList<CategoryListData>) :
    BaseAdapter() {

    private val inflater: LayoutInflater =
        context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view: View
        val vh: ItemHolder
        if (convertView == null) {
            view = inflater.inflate(R.layout.spinner_typelisting, parent, false)
            vh = ItemHolder(view)
            view?.tag = vh
        } else {
            view = convertView
            vh = view.tag as ItemHolder
        }
        vh.label.text = dataSource.get(position).name
        if (position == 0) {
            vh.img.visibility = View.VISIBLE
        }
        else{
            vh.img.visibility = View.GONE

        }
        // val id = context.resources.getIdentifier(dataSource.get(position).url, "drawable", context.packageName)
        //   vh.img.setBackgroundResource(id)

        return view
    }

    override fun getItem(position: Int): Any? {
        return dataSource[position];
    }

    override fun getCount(): Int {
        return dataSource.size;
    }

    override fun getItemId(position: Int): Long {
        return position.toLong();
    }

    private class ItemHolder(row: View?) {
        val label: TextView
        val img: ImageView

        init {
            label = row?.findViewById(R.id.spinner) as TextView
            img = row?.findViewById(R.id.ivArrow) as ImageView
        }
    }

}
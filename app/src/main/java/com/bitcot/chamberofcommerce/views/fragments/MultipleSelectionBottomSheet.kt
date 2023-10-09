package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.CustomAdapter
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MultipleSelectionBottomSheet(var categoryListData: ArrayList<CategoryListData>) :
    BottomSheetDialogFragment() {

    private lateinit var listView: ListView
    private lateinit var confirmButton: TextView
    private lateinit var listener: MultipleSelectionListener
    private val items = arrayOf(
        "Accountants",
        "Accounting Consultants",
        "Advertising",
        "Advertising Specialties",
        "Architects",
        "Associations",
        "Attorneys",
        "Attorneys-Business Litigation",
        "Attorneys-Labor Law",
        "Attorneys-Securities",
        "Aviation",
        "Bank",
        "Business Consultant",
        "Business Service",
        "Career Coaching",
        "Construction Management",
        "Consultants",
        "Distributors",
        "Event Management",
        "Financial Consultants",
        "Financial Services",
        "Food and Beverage",
        "Food Distributing & Manufacturing",
        "Government Agencies",
        "Hospitals",
        "Insurance",
        "Legal Services",
        "Manufacturers & Distributors",
        "Marketing",
        "Medical Services",
        "Museums",
        "Non-profit Organizations",
        "Organizations",
        "Publishers",
        "Real Estate-Residential",
        "Real Estate Brokers",
        "Resorts",
        "Restaurants",
        "Retail Stores",
        "Schools",
        "Spa",
        "Sports Facilities",
        "Storage",
        "Theme Parks",
        "Transportation"
    )

    private val selectedItems = mutableSetOf<CategoryListData>()
    private var arrSelectedItems = ArrayList<CategoryListData>()

    interface MultipleSelectionListener {
        fun onItemsSelected(selectedItems: ArrayList<CategoryListData>)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.bottom_sheet_layout, container, false)
        listView = view.findViewById(R.id.listView)
        confirmButton = view.findViewById(R.id.confirmButton)

        val customAdapter = CustomAdapter(
            requireContext(),
            categoryListData,
            object : CustomAdapter.OnItemSelected {
                override fun onItemClick(arrCategorySelected: ArrayList<CategoryListData>) {
                    for (i in 0 until categoryListData.size) {
                        if (categoryListData[i].Id == arrCategorySelected[arrCategorySelected.size-1].Id){
                            arrSelectedItems.clear()
                            arrSelectedItems.addAll(arrCategorySelected)
                        }
                    }
                }
            })

        listView.adapter = customAdapter
        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE

        /*listView.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = categoryListData[position]
            if (selectedItems.contains(selectedItem)) {
                selectedItems.remove(selectedItem)
            } else {
                selectedItems.add(selectedItem)
            }
        }*/

        confirmButton.setOnClickListener {
            if (arrSelectedItems.size > 0) {
                listener.onItemsSelected(arrSelectedItems)
                dismiss()
            } else {
                Toast.makeText(activity, "Please select category", Toast.LENGTH_SHORT).show()
            }

        }

        return view
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.AppBottomSheetDialogTheme)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            listener = context as MultipleSelectionListener
        } catch (e: ClassCastException) {
            throw ClassCastException("$context must implement MultipleSelectionListener")
        }
    }
}
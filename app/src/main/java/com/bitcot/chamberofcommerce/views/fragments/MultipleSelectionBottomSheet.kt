package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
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
import com.bitcot.chamberofcommerce.models.gson.CreatedAt
import com.bitcot.chamberofcommerce.models.gson.UpdatedAt
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import okhttp3.internal.notify

class MultipleSelectionBottomSheet(var categoryListData: ArrayList<CategoryListData>) :
    BottomSheetDialogFragment() {

    private lateinit var customAdapter: CustomAdapter
    private lateinit var listView: ListView
    private lateinit var confirmButton: TextView
    private lateinit var listener: MultipleSelectionListener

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

        customAdapter = CustomAdapter(
            requireContext(),
            categoryListData,
            object : CustomAdapter.OnItemSelected {
                override fun onItemClick(arrCategorySelected: ArrayList<CategoryListData>) {
                    if (arrCategorySelected.isNotEmpty()) {
                        for (i in 0 until categoryListData.size) {
                            /*
                                                    if (arrCategorySelected.size == 1) {
                                                        arrCategorySelected.add(arrCategorySelected.size-1,CategoryListData("",0, UpdatedAt(0,0), "", 0, CreatedAt(0,0),"",0,0,false))
                                                    }
                            */
                            if (categoryListData[i].Id == arrCategorySelected[arrCategorySelected.size - 1].Id){
                                arrSelectedItems.clear()
                                arrSelectedItems.addAll(arrCategorySelected)
                            }

                        }
                    }

                }
            })

        listView.adapter = customAdapter
        listView.smoothScrollToPosition(0)
        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE

//        listView.setOnItemClickListener { _, _, position, _ ->
//            val selectedItem = categoryListData[position]
//            if (selectedItems.contains(selectedItem)) {
//                selectedItems.remove(selectedItem)
//            } else {
//                selectedItems.add(selectedItem)
//            }
//        }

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
    override fun onStart() {
        super.onStart()
        val listView = dialog?.findViewById<ListView>(R.id.listView)
        listView?.setSelection(0)  // Scroll to the top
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

    fun updateList(categoryListData1: ArrayList<CategoryListData>){
        categoryListData.clear()
        categoryListData.addAll(categoryListData1)
       // customAdapter.notifyDataSetChanged()
    }

}
package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerListAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding


class CreateBuisnessActivity : AppCompatActivity() {

    val binding by viewBinding(ActivityCreateBuisnessBinding::inflate)

    val listing =
        arrayOf(
          "Type of Listing",  "Accounting", "Advertising", "Business Service", "Construction", "Education",
            "Entertainment", "Finance", "Food and Beverages", "Government", "Health and Beauty",
            "Information & Technology", "Manufacturers and Distributors", "Organizations",
            "Retail and Repair", "Real Estate", "Tourism", "Transportation"
        )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.headerLL.tvTitle.setText("Create a Business")
        val spinner = findViewById<Spinner>(R.id.spinner_typeListing)
        val adapter = SpinnerListAdapter(this, R.layout.spinner_typelisting, listing)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner?.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                spinner.setSelection(position)
            }

        }
        binding.btnSubmit.setOnClickListener {
            intent = Intent(this, BusinessAdditionalDetailActivity::class.java)
            startActivity(intent)
        }

        binding.headerLL.ivBack.setOnClickListener { finish() }


    }

}
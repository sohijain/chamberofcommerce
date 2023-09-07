package com.bitcot.chamberofcommerce.views

import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Spinner
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerAdapter
import com.bitcot.chamberofcommerce.adapters.SpinnerListAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding


class CreateBuisnessActivity : AppCompatActivity() {

    val binding by viewBinding(ActivityCreateBuisnessBinding::inflate)

    val listing =
        arrayOf(
            "Accounting", "Advertising", "Business Service", "Construction", "Education",
            "Entertainment", "Finance", "Food and Beverages", "Government", "Health and Beauty",
            "Information & Technology", "Manufacturers and Distributors", "Organizations",
            "Retail and Repair", "Real Estate", "Tourism", "Transportation"
        )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.headerLL.ivAdd.visibility = View.GONE
        binding.headerLL.tvTitle.setText("Create a Business")
        val spinner = findViewById<Spinner>(R.id.spinner_typeListing)
        val adapter = SpinnerListAdapter(this, R.layout.spinner_typelisting, listing , )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        binding.btnSubmit.setOnClickListener {
            intent = Intent(this, BusinessAdditionalDetailActivity::class.java)
            startActivity(intent)
        }

        binding.headerLL.ivBack.setOnClickListener { finish() }


    }

}
package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.SyncStateContract
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerListAdapter
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity


class CreateBuisnessActivity : MyAppCompatActivity() {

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

        sharedPrefManager.setPreference(KBConstants.BUSINESS_NAME, binding.edtBusinessName.text.toString())
        sharedPrefManager.setPreference(KBConstants.BUSINESS_DESCRIPTION, binding.edtBusinessDescription.text.toString())
        sharedPrefManager.setPreference(KBConstants.BUSINESS_EMAIL, binding.edtBusinessEmail.text.toString())
        sharedPrefManager.setPreference(KBConstants.BUSINESS_PHONENUMBER, binding.edtBusinessPhone.text.toString())
        sharedPrefManager.setPreference(KBConstants.BUSINESS_LOCATION, binding.edtLocations.text.toString())
        sharedPrefManager.setPreference(KBConstants.BUSINESS_WEBSITE, binding.edtBusinessWebsite.text.toString())



    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

}
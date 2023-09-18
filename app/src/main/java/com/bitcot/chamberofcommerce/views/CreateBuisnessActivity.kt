package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerListAdapter
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.android.libraries.places.api.Places


class CreateBuisnessActivity : MyAppCompatActivity() {


    val binding by viewBinding(ActivityCreateBuisnessBinding::inflate)

    val createViewModel: BusinessViewModel by lazy {
        ViewModelProvider(this).get(BusinessViewModel::class.java)
    }


    val businessTYpeList: ArrayList<BusinessTypeListData> = ArrayList()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(createViewModel)
        Places.initialize(applicationContext, "AIzaSyDde_nXhslWQKBZEE7ze6L_vPS0nRA0ww8")

        initViews()

    }

    override fun initObservers() {
        createViewModel.BusniessTypeListLiveData.observe(this, {


        })
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initViews(){

        val spinner = findViewById<Spinner>(R.id.spinner_typeListing)
        val adapter = SpinnerListAdapter(this, R.layout.spinner_typelisting, businessTYpeList)
        adapter.setDropDownViewResource(R.layout.spinner_typelisting) // Set the dropdown item layout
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
                createViewModel.getBusniessTypeLIst()
                spinner.setSelection(position)
            }

        }


        binding.headerLL.tvTitle.setText("Create a Business")


        binding.btnSubmit.setOnClickListener {
            intent = Intent(this, BusinessAdditionalDetailActivity::class.java)
            intent.putExtra(KBConstants.BUSINESS_NAME,binding.edtBusinessName.text.toString())
            intent.putExtra(KBConstants.BUSINESS_DESCRIPTION,binding.edtBusinessDescription.text.toString())
            intent.putExtra(KBConstants.BUSINESS_EMAIL,binding.edtBusinessEmail.text.toString())
            intent.putExtra(KBConstants.BUSINESS_PHONENUMBER,binding.edtBusinessPhone.text.toString())
//            intent.putExtra(KBConstants.BUSINESS_LOCATION,binding.edtLocations.text.toString())
            intent.putExtra(KBConstants.BUSINESS_WEBSITE,binding.edtBusinessWebsite.text.toString())
            startActivity(intent)
        }

        binding.headerLL.ivBack.setOnClickListener { finish() }

    }


}
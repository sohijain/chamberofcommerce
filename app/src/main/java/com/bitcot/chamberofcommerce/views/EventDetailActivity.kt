package com.bitcot.chamberofcommerce.views

import android.content.ContentValues.TAG
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityEventDetailBinding
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import java.util.ArrayList

class EventDetailActivity : MyAppCompatActivity() {
    lateinit var category: String
    lateinit var description : String
    var eventsLIstAdapter : EventsLIstAdapter? = null
    val binding by viewBinding(ActivityEventDetailBinding::inflate)

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(businessMarketingListViewModel)
        val data = intent.getSerializableExtra("businessData") as? BusinessMarketingListData

        if (data != null) {
            Log.i(TAG,"description..."+data.description)
        }
        if (data != null) {
            setupdetails(data)
        }

        category = intent.getStringExtra("category_name").toString()
        description = intent.getStringExtra("description").toString()

    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this, {

        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

 fun setupdetails(data: BusinessMarketingListData ){
     if (data.title != null && data.title != "") {
         binding.companyNameTv.setText(data.title)
     }
     if (data.description != null && data.description != "") {
         binding.aboutEventDetailTv.setText(data.description)
     }
     if (data.startDate != null && data.startDate != "") {
         binding.startDateTv.setText(data.startDate)
     }
     if (data.endDate != null && data.endDate != "") {
         binding.endDateTV.setText(data.endDate)
     }
     if (data.time != null && data.time != "") {
         binding.timeTv.setText(data.time)
     }
     if (data.address != null && data.address != "") {
         binding.venueTv.setText(data.address)
     }
     if (data.category != null && data.category != "") {
         binding.categoryTv.setText(data.category)
     }
     if (data.image != null && data.image!!.isNotEmpty()) {
        binding.companyIV.load(data.image)
     } else {
        binding.companyIV.load(R.drawable.eventdetail)
     }







 }


}
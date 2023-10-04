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
import com.bitcot.chamberofcommerce.models.gson.EventDetailBody
import com.bitcot.chamberofcommerce.models.gson.EventDetailData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.EventDetailViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class EventDetailActivity : MyAppCompatActivity() {
    lateinit var _id: String
    lateinit var listing: String
    val binding by viewBinding(ActivityEventDetailBinding::inflate)

    val eventDetailViewModel: EventDetailViewModel by lazy {
        ViewModelProvider(this).get(EventDetailViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(eventDetailViewModel)

        listing = intent.getSerializableExtra("listing").toString()
    }

    override fun initObservers() {
        eventDetailViewModel.eventDetailLiveData.observe(this, {
            setUpDetals(it)
        })
    }

    fun initViews(){
        eventDetailViewModel.getEventdetail(_id)
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun setUpDetals(obj: EventDetailBody) {
        if (obj.image != null && obj.image != "") {
            binding.companyIV.load(obj.image)
        } else {
            binding.companyIV.load(R.drawable.eventdetail)
        }
        if (obj.companyName != null && obj.companyName != "") {
            binding.companyNameTv.setText(obj.companyName)
        }
    }
}


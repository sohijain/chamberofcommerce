package com.bitcot.chamberofcommerce.views


import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityEventDetailBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessFavViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.bumptech.glide.Glide
import com.google.gson.JsonParser
import org.json.JSONObject
import java.util.ArrayList

class EventDetailActivity : MyAppCompatActivity() {
    lateinit var category: String
    lateinit var description: String
    val binding by viewBinding(ActivityEventDetailBinding::inflate)

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }

    val viewModel: BusinessFavViewModel by lazy {
        ViewModelProvider(this).get(BusinessFavViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(businessMarketingListViewModel)
        setUpLoader(viewModel)
        val data = intent.getParcelableExtra("businessData") as? BusinessMarketingListData
        val eventid = intent.getStringExtra("eventId").toString()
        val eventUserId = intent.getStringExtra("eventUserId").toString()

        if (data != null) {
            Log.i(TAG, "description..." + data.description)
        }
        if (data != null) {
            setupdetails(data)
        }

        binding.btnInterested.setOnClickListener {
            val obj = JSONObject()
            val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
            obj.put("is_interested", 1)
            obj.put("user_id", userId)
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            viewModel.addinterested(eventid, gsonObject)
        }


        val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        Log.d(TAG, "event_UserId: ${userId==eventUserId}")
        if (userId==eventUserId){
            binding.btnInterested.visibility = View.GONE
        } else{
            binding.btnInterested.visibility = View.VISIBLE
            binding.interestedTv.visibility = View.GONE
        }

        binding.shareIV.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            val chooser = Intent.createChooser(shareIntent, "Share via")
            if (shareIntent.resolveActivity(packageManager) != null) {
                startActivity(chooser)
            }
        }
    }
    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this, {

        })
    }
    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun setupdetails(data: BusinessMarketingListData) {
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
        Log.d(TAG, "datetimeeee: ${data.time}")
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
            Glide.with(this)
                .load(data.image)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(binding.companyIV)
        }else{
            Glide.with(this)
                .load(R.drawable.comp2)
                .placeholder(R.drawable.comp2)
                .error(R.drawable.comp2)
                .into(binding.companyIV)
        }
        if (data.total_interested != null && data.total_interested!!.isNotBlank()) {
            val interestedText = "Interested Attendee Total: ${data.total_interested}"
            binding.interestedTv.text = interestedText
        }
 }
}
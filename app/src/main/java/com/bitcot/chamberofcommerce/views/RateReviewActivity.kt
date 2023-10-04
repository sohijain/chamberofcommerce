package com.bitcot.chamberofcommerce.views

import android.media.Rating
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityRateReviewBinding
import com.bitcot.chamberofcommerce.models.gson.RateReview
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.RateReviewViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject
import kotlin.properties.Delegates
import kotlin.time.toDuration

class RateReviewActivity : MyAppCompatActivity() {
//     lateinit var review : String
//     lateinit var rating : String


    val binding by viewBinding(ActivityRateReviewBinding::inflate)

    val rateReviewViewModel: RateReviewViewModel by lazy {
        ViewModelProvider(this).get(RateReviewViewModel::class.java)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(rateReviewViewModel)

//        review = intent.getStringExtra("review").toString()
//        rating = intent.getFloatExtra("ratings", 0.0F).toString()


        binding.ivBack.setOnClickListener { finish() }
        binding.tvPost.setOnClickListener {
            val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
            val obj = JSONObject()
            obj.put("user_id", UserId)
            obj.put("ratings",5)
            obj.put("review","Excellent")
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            rateReviewViewModel.rating("DLtmJhw5xVDh8qby0oj7",gsonObject)
        }
    }
    override fun initObservers() {
       rateReviewViewModel.rateReviewViewModel.observe(this){
          finish()
       }
    }

    override fun onErrorCalled(it: String?) {
      showSnackbar(it)
    }
}


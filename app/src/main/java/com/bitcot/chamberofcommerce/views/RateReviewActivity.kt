package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.media.Rating
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityRateReviewBinding
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.models.gson.RateReview
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.GetUserViewModel
import com.bitcot.chamberofcommerce.viewmodel.RateReviewViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject
import kotlin.properties.Delegates
import kotlin.time.toDuration

class RateReviewActivity : MyAppCompatActivity() {

    lateinit var _id: String
    lateinit var firstName: String
    lateinit var lastName: String

    val binding by viewBinding(ActivityRateReviewBinding::inflate)

    val rateReviewViewModel: RateReviewViewModel by lazy {
        ViewModelProvider(this).get(RateReviewViewModel::class.java)
    }

    val viewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    val getuserviewmodel: GetUserViewModel by lazy {
        ViewModelProvider(this).get(GetUserViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(rateReviewViewModel)
        _id = intent.getStringExtra("_id").toString()

        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        if (UserId != null) {
            getuserviewmodel.getUser(UserId)
        }

        binding.ivBack.setOnClickListener { finish() }
        binding.tvPost.setOnClickListener {
            val intent = Intent(this@RateReviewActivity,BusinessDetailActivity::class.java)
            Log.d("RatingDebug", "ratereviewid: $_id")
            intent.putExtra("_id" , _id)
            setupData()
            startActivity(intent)
        }

        viewModel.getBusinessdetail(_id)

    }

    override fun initObservers() {
        rateReviewViewModel.rateReviewViewModel.observe(this){

        }

        viewModel.businessdetailLiveData.observe(this, {
            setUpDetals(it)
        })

        getuserviewmodel.getUserLiveData.observe(this, {
            getUserData(it)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun setupData() {
        val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val ratingValue = binding.ratingBar.rating.toInt()

        if (ratingValue in 1..5) {
            // Check if the rating is a whole number
            if (ratingValue.toFloat() == binding.ratingBar.rating) {
                val obj = JSONObject()
                obj.put("user_id", userId)
                obj.put("ratings", ratingValue)
                obj.put("review", binding.edtDescription.text.toString())

                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject

                rateReviewViewModel.rating(_id, gsonObject)
            } else {
                Log.d("RatingDebug", "Partial ratings are not allowed.")
            }
        } else {
            Log.d("RatingDebug", "Invalid rating value: $ratingValue")
        }
    }


    fun setUpDetals(obj: BusinessDetailData) {

        if (obj.name != null && obj.name != "") {
            binding.tvTitle.setText(obj.name)
        }
    }

    fun getUserData(obj: GetUserData) {
        if (obj.first_name != null && obj.first_name != "") {
            firstName = obj.first_name!!
        }

        if (obj.last_name != null && obj.last_name != "") {
            lastName = obj.last_name!!
        }

        binding.profileTV.setText(firstName + " " + lastName)
    }

}


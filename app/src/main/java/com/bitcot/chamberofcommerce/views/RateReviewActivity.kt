package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityRateReviewBinding
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.RateReviewViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class RateReviewActivity : MyAppCompatActivity() {
    val binding by viewBinding(ActivityRateReviewBinding::inflate)

    val rateReviewViewModel: RateReviewViewModel by lazy {
        ViewModelProvider(this).get(RateReviewViewModel::class.java)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(rateReviewViewModel)


        binding.ivBack.setOnClickListener { finish() }
        binding.postTV.setOnClickListener {
            rateReviewViewModel.rating()
        }
    }
    override fun initObservers() {
       rateReviewViewModel.rateReviewViewModel.observe(this){
             if (it!=null){

             }
       }
    }

    override fun onErrorCalled(it: String?) {
      showSnackbar(it)
    }
}
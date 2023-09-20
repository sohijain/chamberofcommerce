package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityRateReviewBinding

class RateReviewActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityRateReviewBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.ivBack.setOnClickListener { finish() }
    }
}
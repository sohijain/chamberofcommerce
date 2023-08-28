package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding

class ForgotPasswordActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityForgotPasswordBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.header.backIV.setOnClickListener { finish() }


    }
}
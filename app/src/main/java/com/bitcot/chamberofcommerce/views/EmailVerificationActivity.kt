package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityChangePasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityEmailVerificationBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding

class EmailVerificationActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityEmailVerificationBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)


        binding.txtBackToLogin.setOnClickListener {
            val intent = Intent(this,SignInActivity::class.java)
            startActivity(intent)
        }


    }
}
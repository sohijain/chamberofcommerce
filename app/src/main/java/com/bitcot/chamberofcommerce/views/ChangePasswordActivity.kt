package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityChangePasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding

class ChangePasswordActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityChangePasswordBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnResetPswd.setOnClickListener {
            val intent = Intent(this,PasswordResetActivity::class.java)
            startActivity(intent)
        }
        binding.txtBackToLogin.setOnClickListener {
            val intent = Intent(this,SignInActivity::class.java)
            startActivity(intent)
        }
    }
}
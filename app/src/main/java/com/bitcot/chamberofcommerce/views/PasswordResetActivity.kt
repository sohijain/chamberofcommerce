package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityChangePasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityPasswordResetBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.viewmodel.ChangePasswordViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject

class PasswordResetActivity : MyAppCompatActivity() {
    val binding by viewBinding(ActivityPasswordResetBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()


    }

    override fun initObservers() {

    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews(){

        binding.btnSend.setOnClickListener {
            val intent = Intent(this@PasswordResetActivity, MainActivity::class.java)
            startActivity(intent)
        }

    }


}
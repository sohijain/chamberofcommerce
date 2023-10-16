package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.viewmodel.ForgotPasswordViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.android.material.internal.ViewUtils.hideKeyboard
import com.google.gson.JsonParser
import org.json.JSONObject

class ForgotPasswordActivity : MyAppCompatActivity() {
    val binding by viewBinding(ActivityForgotPasswordBinding::inflate)
    private var errormsg: String? = null

    val viewModel: ForgotPasswordViewModel by lazy {
        ViewModelProvider(this).get(ForgotPasswordViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        initViews()

    }

    override fun initObservers() {
        viewModel.forgotLiveData.observe(this, {
                val intent = Intent(this, EmailVerificationActivity::class.java)
                startActivity(intent)
        })
    }

    override fun onErrorCalled(it: String?) {
//        showSnackbar(it)
    }

    fun initViews() {

        binding.cancelTv.setOnClickListener {
            finish()
        }

        binding.btnSend.setOnClickListener {
            hideKeyboard()
            if (!validate()) {
                Log.d("SnackbarDebug", "initViews: Validation failed")
                showSnackbar(errormsg)
            } else {
                Log.d("SnackbarDebug", "initViews: Validation passed, calling setupData()")
                setupData()
            }
        }

    }

    fun validate(): Boolean {
        if (binding.emailET.text.toString().isEmpty()) {
            binding.enterValidateEmail.text = "Required"
            binding.enterValidateEmail.visibility = View.VISIBLE
            return false
        }else if (!isValidEmail(binding.emailET.text.toString())) {
            binding.enterValidateEmail.text = "Enter Validate Email"
            binding.enterValidateEmail.visibility = View.VISIBLE
            return false
        }else{
            binding.enterValidateEmail.visibility = View.GONE
            return true
        }

    }


    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }


    fun setupData() {
        val obj = JSONObject()
        obj.put("email", binding.emailET.text.toString())
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.viewForgot(gsonObject)
    }
}
package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.viewmodel.ForgotPasswordViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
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

        binding.btnSend.setOnClickListener {
            val intent = Intent(this,EmailVerificationActivity::class.java)
            startActivity(intent)
        }
    }

    override fun initObservers() {
        viewModel.forgotLiveData.observe(this, {
            if (it != null) {
                showToast(it)
                val intent = Intent(this, SignInActivity::class.java)
                startActivity(intent)
                finish()
            }
        })
        viewModel.errorMediatorLiveData.observe(this, {
            showSnackbar(it)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews() {

//        binding.header.backIV.setOnClickListener { finish() }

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
        if (!FormValidator.requiredField(binding.emailET.text.toString(), 1)) {
            errormsg = "Please enter email"
            return false
        }
        if (!FormValidator.validateEmail(binding.emailET.text.toString())) {
            errormsg = "Please enter valid email"
            return false
        }
        return true
    }

    fun setupData() {
        val obj = JSONObject()
        obj.put("email", binding.emailET.text.toString())
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.viewForgot(gsonObject)
    }
}
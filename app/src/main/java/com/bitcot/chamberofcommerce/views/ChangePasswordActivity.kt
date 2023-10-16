package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityChangePasswordBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.viewmodel.ChangePasswordViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject

class ChangePasswordActivity : MyAppCompatActivity() {
    val binding by viewBinding(ActivityChangePasswordBinding::inflate)

    val viewModel by lazy {
        ViewModelProvider(this).get(ChangePasswordViewModel::class.java)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        initViews()


    }

    override fun initObservers() {
        viewModel.changepasswordLiveData.observe(this, {
            val intent = Intent(this, PasswordResetActivity::class.java)
            startActivity(intent)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews(){
        binding.btnResetPswd.setOnClickListener {
            hideKeyboard()
            if (validate()) {
                setPassword()
            }
        }
        binding.txtBackToLogin.setOnClickListener {
            val intent = Intent(this,SignInActivity::class.java)
            startActivity(intent)
        }

        binding.ivEye.setOnClickListener() {
            if (binding.currentpasswordET.transformationMethod == PasswordTransformationMethod.getInstance()) {
                (binding.ivEye).setImageResource(R.drawable.baseline_visibility_24)
                // Show Password
                binding.currentpasswordET.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()

            } else {
                (binding.ivEye).setImageResource(R.drawable.baseline_visibility_off_24)
                // Hide Password
                binding.currentpasswordET.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
            binding.currentpasswordET.setSelection(binding.currentpasswordET.text.length);
        }

        binding.ivEye2.setOnClickListener() {
            if (binding.passwordET.transformationMethod == PasswordTransformationMethod.getInstance()) {
                (binding.ivEye2).setImageResource(R.drawable.baseline_visibility_24)
                // Show Password
                binding.passwordET.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                (binding.ivEye2).setImageResource(R.drawable.baseline_visibility_off_24)
                // Hide Password
                binding.passwordET.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
            binding.passwordET.setSelection(binding.passwordET.text.length);
        }
        binding.ivEye3.setOnClickListener() {
            if (binding.confirmPasswordET.transformationMethod == PasswordTransformationMethod.getInstance()) {
                (binding.ivEye3).setImageResource(R.drawable.baseline_visibility_24)
                // Show Password
                binding.confirmPasswordET.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                (binding.ivEye3).setImageResource(R.drawable.baseline_visibility_off_24)
                // Hide Password
                binding.confirmPasswordET.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
            binding.confirmPasswordET.setSelection(binding.confirmPasswordET.text.length);
        }
    }

    fun validate(): Boolean {
        var formOk = true

        if (!FormValidator.requiredField(binding.currentpasswordET.text.toString(), 6)) {
            formOk = false
            binding.text1.visibility = View.VISIBLE
            binding.text2.visibility = View.VISIBLE
        }

        if (FormValidator.requiredField(binding.currentpasswordET.text.toString(), 6)) {
            binding.text1.visibility = View.INVISIBLE
        }
        if (!formOk)
            return formOk

        if (!FormValidator.requiredField(binding.passwordET.text.toString(), 6)) {
            formOk = false
            binding.text1.visibility = View.VISIBLE
            binding.text2.visibility = View.VISIBLE
        }

        if (FormValidator.requiredField(binding.passwordET.text.toString(), 6)) {
            binding.text1.visibility = View.INVISIBLE
        }
        if (!formOk)
            return formOk


        if (binding.currentpasswordET.text.toString() == binding.passwordET.text.toString()) {
            formOk = false
//            binding.text2.visibility = View.VISIBLE
            showSnackbar("Old and Current Password could not be same")
        }

        if (binding.passwordET.text.toString() != binding.confirmPasswordET.text.toString()) {
//            binding.text2.visibility = View.INVISIBLE
            formOk = false
            showSnackbar("Password and Confirm password should be same")
        }

        if (!formOk)
            return formOk

        return formOk
    }

    fun setPassword() {
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val jsonObject = JSONObject()
        jsonObject.put("user_id", UserId)
        jsonObject.put("old_password", binding.currentpasswordET.text.toString())
        jsonObject.put("new_password", binding.passwordET.text.toString())
        jsonObject.put("new_password", binding.confirmPasswordET.text.toString())
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(jsonObject.toString()).asJsonObject
        viewModel.changepassword(gsonObject)
    }
}
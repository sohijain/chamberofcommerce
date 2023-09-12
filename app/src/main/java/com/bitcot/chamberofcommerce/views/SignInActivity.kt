package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Patterns
import android.view.View
import android.widget.ImageView
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.ActivitySignInBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.LoginViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject


class SignInActivity : MyAppCompatActivity() {


    private val binding by viewBinding(ActivitySignInBinding::inflate)

    val viewModel: LoginViewModel by lazy {
        ViewModelProvider(this).get(LoginViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        intViews()
       // showHidePass(binding.root)

    }

    override fun initObservers() {
        viewModel.loginLiveData.observe(this, {
            val role = ChamberCommerceApp.getUser(this)?.role
            if (role == "user") {
                SharedPrefManager.getInstance(getApplication())
                    .setPreference(Constants.IS_LOGIN, true)
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            } else {
                showSnackbar(resources.getString(R.string.wrongEmail))
            }


        })
    }

    override fun onErrorCalled(it: String?) {
        val message = it?.get(0)?.uppercaseChar()?.plus(it.substring(1))
        showSnackbar(message)
    }

    fun intViews() {

        binding.btnSignin.setOnClickListener {
            hideKeyboard()
            if (!isValidate()) {

            } else {
                setupData()
            }
        }

        binding.ivEye.setOnClickListener() {
            if (binding.edtPassword.transformationMethod == PasswordTransformationMethod.getInstance()) {
                //  (binding.ivEye).setImageResource(R.drawable.myhealth)
                // Show Password
                binding.edtPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()

            } else {
                // (view as ImageView).setImageResource(R.drawable.myhealth)
                // Hide Password
                binding.edtPassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
            binding.edtPassword.setSelection(binding.edtPassword.text.length);

        }
        binding.createAcc.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
        binding.txtForgot.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }

    }

    fun showHidePass(view: View) {
        if (view.id == R.id.ivEye) {
            if (binding.edtPassword.transformationMethod == PasswordTransformationMethod.getInstance()) {
                (view as ImageView).setImageResource(R.drawable.myhealth)
                // Show Password
                binding.edtPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                (view as ImageView).setImageResource(R.drawable.myhealth)
                // Hide Password
                binding.edtPassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
        }
    }

    private fun isValidate(): Boolean {
        if (binding.edtEmail.text.toString().isEmpty()) {
            binding.emailErrorTV.text = "Field is required"
            binding.emailErrorTV.visibility = View.VISIBLE
            return false
        } else if (!isValidEmail(binding.edtEmail.text.toString())) {
            binding.emailErrorTV.text = "Invalidate Email Format"
            binding.emailErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtPassword.text.toString().isEmpty()) {
            binding.passwordErrorTV.text = "Field is required"
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            return false
        } else if (binding.edtPassword.text.toString().length < 6) {
            binding.passwordErrorTV.text = "Password must be of 6 characters"
            binding.passwordErrorTV.visibility = View.VISIBLE
            return false
        } else {
            binding.passwordErrorTV.visibility = View.GONE
            binding.emailErrorTV.visibility = View.GONE
            return true
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun setupData() {
        val obj = JSONObject()
        obj.put("email", binding.edtEmail.text.toString())
        obj.put("password", binding.edtPassword.text.toString())
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.viewLogin(gsonObject)
    }

}
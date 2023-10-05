package com.bitcot.chamberofcommerce.views

import android.app.AlertDialog
import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.util.Patterns
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.ActivitySignUpBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.LoginViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject


class SignUpActivity : MyAppCompatActivity() {

    private val binding by viewBinding(ActivitySignUpBinding::inflate)

    val viewModel: LoginViewModel by lazy {
        ViewModelProvider(this).get(LoginViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        intViews()


    }

    override fun initObservers() {
        viewModel.signUPLiveData.observe(this, {
            Log.d(TAG, "signupsucess: ${showSuccessAlert()}")
            if (it) {
                SharedPrefManager.getInstance(getApplication())
                    .setPreference(Constants.IS_LOGIN, true)
                showSuccessAlert()
            }

        })



        viewModel.errorMediatorLiveData.observe(this, {
            showSnackbar(it)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun showSuccessAlert() {
        val builder: AlertDialog.Builder = AlertDialog.Builder(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.custom_dialog, null)
        builder.setView(dialogView)
        val alertDialog = builder.create()
        alertDialog.setCancelable(false)

        val btn_AddBusiness = dialogView.findViewById<Button>(R.id.btn_AddBusiness)
        val later = dialogView.findViewById<TextView>(R.id.txt_later)

        btn_AddBusiness.setOnClickListener {
            SharedPrefManager.getInstance(getApplication())
                .setPreference(Constants.IS_LOGIN, true)
            val intent = Intent(this, CreateBuisnessActivity::class.java)
            startActivity(intent)

            alertDialog.dismiss()
        }

        later.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            alertDialog.dismiss()
        }


        alertDialog.show() // Show the AlertDialog

    }

    fun intViews() {

        binding.btnSignup.setOnClickListener {
            if (isValidate()) {
                setupData()
            }
        }

        binding.txtLogin.setOnClickListener {
            intent = Intent(this@SignUpActivity, SignInActivity::class.java)
            startActivity(intent)
        }
        binding.ivEye.setOnClickListener() {
            if (binding.edtPassword.transformationMethod == PasswordTransformationMethod.getInstance()) {
                  (binding.ivEye).setImageResource(R.drawable.baseline_visibility_24)
                // Show Password
                binding.edtPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()

            } else {
                 (binding.ivEye).setImageResource(R.drawable.baseline_visibility_off_24)
                // Hide Password
                binding.edtPassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
            binding.edtPassword.setSelection(binding.edtPassword.text.length);


        }
        binding.ivEye1.setOnClickListener() {
            if (binding.edtVerifypassword.transformationMethod == PasswordTransformationMethod.getInstance()) {
                  (binding.ivEye1).setImageResource(R.drawable.baseline_visibility_24)
                // Show Password
                binding.edtVerifypassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()

            } else {
                (binding.ivEye1).setImageResource(R.drawable.baseline_visibility_off_24)
                // Hide Password
                binding.edtVerifypassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
            binding.edtVerifypassword.setSelection(binding.edtVerifypassword.text.length);

        }

    }


    private fun isValidate(): Boolean {
        if (binding.edtName.text.toString().isEmpty()) {
            binding.firstNameErrorTV.text = "Field is required"
            binding.firstNameErrorTV.visibility = View.VISIBLE
            return false
        } else if (!isValidName(binding.edtName.text.toString())) {
            binding.firstNameErrorTV.text = "Invalid Field"
            binding.firstNameErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtLastname.text.toString().isEmpty()) {
            binding.lastNameErrorTV.text = "Field is required"
            binding.lastNameErrorTV.visibility = View.VISIBLE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        } else if (!isValidName(binding.edtLastname.text.toString())) {
            binding.lastNameErrorTV.text = "Invalid Field"
            binding.lastNameErrorTV.visibility = View.VISIBLE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        } else if (binding.edtEmail.text.toString().isEmpty()) {
            binding.emailErrorTV.text = "Field is required"
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        } else if (!isValidEmail(binding.edtEmail.text.toString())) {
            binding.emailErrorTV.text = "Invalidate Email Format"
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE

            return false
        } else if (binding.edtPassword.text.toString().isEmpty()) {
            binding.passwordErrorTV.text = "Field is required"
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false

        } else if (binding.edtPassword.text.toString().length < 6) {
            binding.passwordErrorTV.text = "Password must be of 6 characters"
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        } else if (binding.edtVerifypassword.text.toString().length < 6) {
            binding.verifyPasswordErrorTV.text = "Password must be of 6 characters"
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        } else if (!binding.edtVerifypassword.text.toString().equals(binding.edtPassword.text.toString())) {
            binding.verifyPasswordErrorTV.text = "Password & Verify Password should be same"
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        } else {
            binding.firstNameErrorTV.visibility = View.GONE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.passwordErrorTV.visibility = View.GONE
            binding.emailErrorTV.visibility = View.GONE
            binding.verifyPasswordErrorTV.visibility = View.GONE

            return true
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun isValidName(name: String): Boolean {
        val regex = "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}\$"
        return name.matches(Regex(regex))
    }

    fun setupData() {
        val obj = JSONObject()
        obj.put("email", binding.edtEmail.text.toString())
        obj.put("password", binding.edtPassword.text.toString())
        obj.put("first_name", binding.edtName.text.toString())
        obj.put("last_name", binding.edtLastname.text.toString())
        obj.put("profile", "")
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.viewregister(gsonObject)
    }

    override fun onResume() {
        super.onResume()
        viewModel.signUPLiveData.observe(this, {
            Log.d(TAG, "signupsucess: ${showSuccessAlert()}")
            if (it) {
                SharedPrefManager.getInstance(getApplication())
                    .setPreference(Constants.IS_LOGIN, true)
                showSuccessAlert()
            }

        })

    }
}
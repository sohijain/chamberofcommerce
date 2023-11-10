package com.bitcot.chamberofcommerce.views

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.wifi.WifiInfo
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.ActivitySignUpBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.LoginViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.firebase.messaging.FirebaseMessaging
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
//            Log.d(TAG, "signupsucess: ${showSuccessAlert()}")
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
//        alertDialog.setCancelable(false)

        alertDialog.setCanceledOnTouchOutside(true)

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
                setupData(this)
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
    fun isValidate(): Boolean {
        var formOk = true

        if (!FormValidator.requiredField(binding.edtName.text.toString(), 1)) {
            formOk = false
            binding.firstNameErrorTV.visibility = View.VISIBLE
            binding.lastNameErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
        }

        if (FormValidator.requiredField(binding.edtName.text.toString(), 1)) {
            binding.firstNameErrorTV.visibility = View.INVISIBLE

        }
        if (!formOk)
            return formOk

        if (!FormValidator.requiredField(binding.edtLastname.text.toString(), 1)) {
            formOk = false
            binding.lastNameErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
        }

        if (FormValidator.requiredField(binding.edtLastname.text.toString(), 1)) {
            binding.lastNameErrorTV.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk


        if (!FormValidator.requiredField(binding.edtEmail.text.toString(), 1)) {
            formOk = false
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
        }

        if (FormValidator.requiredField(binding.edtEmail.text.toString(), 1)) {
            binding.emailErrorTV.visibility = View.INVISIBLE
        }
        if (!formOk)
            return formOk



        if (!FormValidator.validateEmail(binding.edtEmail.text.toString())) {
            formOk = false
            binding.enterValidateEmail.visibility = View.VISIBLE

        }

        if (FormValidator.validateEmail(binding.edtEmail.text.toString())) {
            binding.enterValidateEmail.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk



        if (!FormValidator.requiredField(binding.edtPassword.text.toString(), 1)) {
            formOk = false
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE

        }

        if (FormValidator.requiredField(binding.edtPassword.text.toString(), 1)) {
            binding.passwordErrorTV.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk



        if (!FormValidator.requiredField(binding.edtPassword.text.toString(), 6)) {
            formOk = false
            binding.passwordLimitTV.visibility = View.VISIBLE

        }

        if (FormValidator.requiredField(binding.edtPassword.text.toString(), 6)) {
            binding.passwordLimitTV.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk


        if (!FormValidator.requiredField(binding.edtVerifypassword.text.toString(), 1)) {
            formOk = false
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
        }

        if (FormValidator.requiredField(binding.edtVerifypassword.text.toString(), 1)) {
            binding.verifyPasswordErrorTV.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk

        if (binding.edtPassword.text.toString() != binding.edtVerifypassword.text.toString()) {
            formOk = false
            binding.samePasswordV.visibility = View.VISIBLE
        }

        if (binding.edtPassword.text.toString() == binding.edtVerifypassword.text.toString()) {
            binding.samePasswordV.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk

        return formOk
    }

    fun setupData(context: Context) {
        val uniqueId = generateUniqueId()
        val localIpAddress = getLocalIpAddress(context)
        val obj = JSONObject()
        obj.put("email", binding.edtEmail.text.toString())
        obj.put("password", binding.edtPassword.text.toString())
        obj.put("first_name", binding.edtName.text.toString())
        obj.put("last_name", binding.edtLastname.text.toString())
        obj.put("profile", "")
        obj.put("is_platform", 2)
        obj.put("device_unique_id", uniqueId)
        obj.put("ip_address", localIpAddress)
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val fcmToken = task.result
                    obj.put("fcm_token", fcmToken)

                    // Create JSON object and call your viewLogin function
//                    val jsonObject = JsonParser().parse(obj.toString()).asJsonObject
//                    viewModel.viewLogin(jsonObject)
                } else {
                    // Handle token retrieval failure
                }
            }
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
    fun generateUniqueId(): String {
        // Use a combination of device-related information to create a pseudo-unique identifier
        return Build.BOARD + Build.BRAND + Build.DEVICE + Build.DISPLAY + Build.HOST +
                Build.ID + Build.MANUFACTURER + Build.MODEL + Build.PRODUCT + Build.TAGS +
                Build.TYPE + Build.USER
    }

    fun getLocalIpAddress(context: Context): String {
        try {
            val wifiManager = context.getSystemService(Context.WIFI_SERVICE) as WifiManager
            val wifiInfo: WifiInfo = wifiManager.connectionInfo
            val ipAddress = wifiInfo.ipAddress

            // Convert the IP address from integer format to dotted format
            return String.format(
                "%d.%d.%d.%d",
                ipAddress and 0xff,
                ipAddress shr 8 and 0xff,
                ipAddress shr 16 and 0xff,
                ipAddress shr 24 and 0xff
            )
        } catch (e: Exception) {
            // Handle exceptions, return a default value, or log the error
            e.printStackTrace()
            return "0.0.0.0"
        }
    }
}
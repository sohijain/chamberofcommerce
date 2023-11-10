package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiInfo
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivitySignInBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.LoginViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.firebase.messaging.FirebaseMessaging
import com.google.gson.JsonParser
import okhttp3.OkHttpClient
import okhttp3.Request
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

    }

    override fun initObservers() {
        viewModel.loginLiveData.observe(this, {
            Toast.makeText(this,"SignIn Successfully",Toast.LENGTH_SHORT).show()
            val UserId = ChamberCommerceApp.getUser(this)?._id
            val role = ChamberCommerceApp.getUser(this)?.role
            if (role == "user") {
                SharedPrefManager.getInstance(getApplication())
                    .setPreference(Constants.IS_LOGIN, true)
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("UserId",UserId)
                startActivity(intent)
            } else {
                showSnackbar(resources.getString(R.string.wrongEmail))
            }


        })
        viewModel.errorMediatorLiveData.observe(this, {
            showSnackbar(it)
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
                setupData(this)
              //  Toast.makeText(this,"signed successfully",Toast.LENGTH_SHORT).show()

            }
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
        binding.createAcc.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
        binding.txtForgot.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }
    }
    private fun isValidate(): Boolean {
        if (binding.edtEmail.text.toString().isEmpty() && binding.edtPassword.text.toString().isEmpty()) {
            binding.emailErrorTV.text = "required"
            binding.passwordErrorTV.text = "required"
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.passwordErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtEmail.text.toString().isEmpty()) {
            binding.emailErrorTV.text = "required"
            binding.emailErrorTV.visibility = View.VISIBLE
            return false
        } else if (!isValidEmail(binding.edtEmail.text.toString())) {
            binding.emailErrorTV.text = "invalidate"
            binding.emailErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtPassword.text.toString().isEmpty()) {
            binding.passwordErrorTV.text = "required"
            binding.passwordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            return false
        } else if (binding.edtPassword.text.toString().length < 6) {
            binding.passwordErrorTV.text = "invalidate"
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

    fun setupData(context: Context) {
        val uniqueId = generateUniqueId()
        val localIpAddress = getLocalIpAddress(context)

        val obj = JSONObject()
        obj.put("email", binding.edtEmail.text.toString())
        obj.put("password", binding.edtPassword.text.toString())
        obj.put("is_platform", 2)
        obj.put("device_unique_id", uniqueId)
        obj.put("ip_address", localIpAddress)
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val fcmToken = task.result
                    obj.put("fcm_token", fcmToken)

                    // Create JSON object and call your viewLogin function
                    val jsonObject = JsonParser().parse(obj.toString()).asJsonObject
                    viewModel.viewLogin(jsonObject)
                } else {
                    // Handle token retrieval failure
                }
            }

        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.viewLogin(gsonObject)
    }


    fun generateUniqueId(): String {
        // Use a combination of device-related information to create a pseudo-unique identifier
        return Build.BOARD + Build.BRAND + Build.DEVICE + Build.DISPLAY + Build.HOST +
                Build.ID + Build.MANUFACTURER + Build.MODEL + Build.PRODUCT + Build.TAGS +
                Build.TYPE + Build.USER
    }

    fun getLocalIpAddress(context: Context): String {
        try {
            val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val activeNetwork = connectivityManager.activeNetwork
            val wifiManager = context.getSystemService(Context.WIFI_SERVICE) as WifiManager

            if (activeNetwork != null) {
                val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)

                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                        // Get Wi-Fi IP address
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
                    } else if (networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) {
                        // For mobile network, you may need to make an external request to get the public IP address
                        // You can use libraries like OkHttp or Retrofit to make an HTTP request to a service
                        // that provides the public IP address. Here's a simple example using OkHttp:

                        val client = OkHttpClient()
                        val request = Request.Builder()
                            .url("https://api.ipify.org?format=json") // Use an IP retrieval service
                            .build()

                        val response = client.newCall(request).execute()
                        if (response.isSuccessful) {
                            val body = response.body?.string()
                            val json = JSONObject(body)
                            return json.optString("ip")
                        } else {
                            // Handle the request failure
                        }
                    }
                }
            }
        } catch (e: Exception) {
            // Handle exceptions, return a default value, or log the error
            e.printStackTrace()
        }

        return "0.0.0.0" // Default IP address if retrieval fails
    }




}
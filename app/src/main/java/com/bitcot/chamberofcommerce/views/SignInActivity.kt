package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.ActivitySignInBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager

class SignInActivity : AppCompatActivity() {


    private val binding by viewBinding(ActivitySignInBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

//        val email = binding.edtEmail.text.toString()
//        val password = binding.edtPassword.text.toString()
//        var emailValid = true

        binding.btnSignin.setOnClickListener {

            if (isValidate()) {
                SharedPrefManager.getInstance(getApplication())
                    .setPreference(Constants.IS_LOGIN, true)
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                Toast.makeText(this@SignInActivity, "SignIn", Toast.LENGTH_SHORT).show()
            }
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

    private fun isValidate() : Boolean {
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

}
package com.bitcot.chamberofcommerce.views

import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.TextView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants

import com.bitcot.chamberofcommerce.databinding.ActivitySignUpBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager


class SignUpActivity : AppCompatActivity() {
    private val binding by viewBinding(ActivitySignUpBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener {
                  isValidate()
            showCustomDialog()
        }

        binding.txtLogin.setOnClickListener {

            intent = Intent(this@SignUpActivity, SignInActivity::class.java)
            startActivity(intent)
        }
    }

    private fun showCustomDialog() {
        val dialog = Dialog(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.custom_dialog, null)
        dialog.setContentView(dialogView)

        val addbusinessbtn = dialogView.findViewById<Button>(R.id.btn_AddBusiness)

        addbusinessbtn.setOnClickListener {

                SharedPrefManager.getInstance(getApplication())
                    .setPreference(Constants.IS_LOGIN, true)
                val intent = Intent(this, CreateBuisnessActivity::class.java)
                startActivity(intent)

                dialog.dismiss()

            val later = dialogView.findViewById<TextView>(R.id.txt_later)
            later.setOnClickListener {
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)

                dialog.dismiss()
            }

            dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
            val window = dialog.window
            val layoutParams = window?.attributes
            layoutParams?.gravity = Gravity.TOP

            layoutParams?.y = resources.getDimensionPixelSize(R.dimen.dialog_top_margin)

            window?.attributes = layoutParams


            dialog.show()
        }
    }

    private fun isValidate() : Boolean {
        if (binding.edtName.text.toString().isEmpty()){
            binding.firstNameErrorTV.text = "Field is required"
            binding.firstNameErrorTV.visibility = View.VISIBLE
            return false
        }
        else if (!isValidName(binding.edtName.text.toString())){
            binding.firstNameErrorTV.text = "Invalid Field"
            binding.firstNameErrorTV.visibility = View.VISIBLE
            return false
        }

       else if (binding.edtLastname.text.toString().isEmpty()) {
            binding.lastNameErrorTV.text = "Field is required"
            binding.lastNameErrorTV.visibility = View.VISIBLE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        }
        else if (!isValidName(binding.edtLastname.text.toString())){
            binding.lastNameErrorTV.text = "Invalid Field"
            binding.lastNameErrorTV.visibility = View.VISIBLE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        }
        else if (binding.edtEmail.text.toString().isEmpty()) {
            binding.emailErrorTV.text = "Field is required"
            binding.emailErrorTV.visibility = View.VISIBLE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        }
        else if (!isValidEmail(binding.edtEmail.text.toString())) {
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
        }
        else if (binding.edtVerifypass.text.toString().length < 6) {
            binding.verifyPasswordErrorTV.text = "Password must be of 6 characters"
            binding.verifyPasswordErrorTV.visibility = View.VISIBLE
            binding.emailErrorTV.visibility = View.GONE
            binding.lastNameErrorTV.visibility = View.GONE
            binding.firstNameErrorTV.visibility = View.GONE
            return false
        }
        else {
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
}
package com.bitcot.chamberofcommerce.views

import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants

import com.bitcot.chamberofcommerce.databinding.ActivitySignUpBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager


class SignUpActivity : AppCompatActivity() {
    private val binding by viewBinding (ActivitySignUpBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener {
            showCustomDialog()
        }

        binding.txtLogin.setOnClickListener {
            intent = Intent(this@SignUpActivity,SignInActivity::class.java)
            startActivity(intent)
        }
    }
    private fun showCustomDialog(){
        val dialog = Dialog(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.custom_dialog,null)
        dialog.setContentView(dialogView)

        val addbusinessbtn = dialogView.findViewById<Button>(R.id.btn_AddBusiness)

        addbusinessbtn.setOnClickListener {
            SharedPrefManager.getInstance(getApplication())
                .setPreference(Constants.IS_LOGIN, true)
            val intent = Intent(this,CreateBuisnessActivity::class.java)
            startActivity(intent)

            dialog.dismiss()
        }
        val later = dialogView.findViewById<TextView>(R.id.txt_later)
        later.setOnClickListener {
            val intent = Intent(this,MainActivity::class.java)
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
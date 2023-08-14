package com.bitcot.chamberofcommerce.views

import android.app.Dialog
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Message
import android.view.Gravity
import android.view.LayoutInflater
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivitySignInBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySignUpBinding
import com.google.type.Color

class SignUpActivity : AppCompatActivity() {
    private val binding by viewBinding (ActivitySignUpBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnSignup.setOnClickListener {
            showCustomDialog()
        }



        binding.txtLogin.setOnClickListener {
            intent = Intent(this,SignInActivity::class.java)
            startActivity(intent)
        }
    }
    private fun showCustomDialog(){
        val dialog = Dialog(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.custom_dialog,null)
        dialog.setContentView(dialogView)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        val window = dialog.window
        val layoutParams = window?.attributes
        layoutParams?.gravity = Gravity.TOP

        layoutParams?.y = resources.getDimensionPixelSize(R.dimen.dialog_top_margin)

        window?.attributes = layoutParams
        dialog.show()
    }
}
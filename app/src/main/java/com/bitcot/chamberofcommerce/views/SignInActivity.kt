package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySignInBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator

class SignInActivity : AppCompatActivity() {

    private val binding by viewBinding (ActivitySignInBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        validateform()
        initviews()

        binding.btnSignin.setOnClickListener {
             Toast.makeText(this,"signIn",Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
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

    fun initviews(){
        binding.btnSignin.setOnClickListener {
            validateform()
        }
    }
    fun validateform(): Boolean{
        var formOk = true

        val email = binding.edtEmail.text.toString().trim()

        if (!FormValidator.requiredField(binding.edtEmail.text.toString(),1)) {
            formOk = false
            binding.requierdsTV.visibility = View.VISIBLE
        }

        if (!formOk)
            return formOk

        if (!FormValidator.validateEmail(email)) {
            formOk = false
            binding.entervalidateTV.visibility = View.VISIBLE
            binding.requiredTV.visibility = View.INVISIBLE

        }

        if (FormValidator.validateEmail(email)) {
            binding.entervalidateTV.visibility = View.INVISIBLE
        }

        if (!FormValidator.requiredField(binding.edtPassword.text.toString(), 1)) {
            formOk = false
            binding.requierdsTV.visibility = View.VISIBLE

        }

        if (FormValidator.requiredField(binding.edtPassword.text.toString(), 1)) {
            binding.requierdsTV.visibility = View.INVISIBLE
        }

        if (!formOk)
            return formOk


        return formOk
    }


}
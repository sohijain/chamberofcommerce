package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivitySignInBinding

class SignInActivity : AppCompatActivity() {

    private val binding by viewBinding (ActivitySignInBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

//        binding.btnSignin.setOnClickListener {
//             Toast.makeText(this,"signIn",Toast.LENGTH_SHORT).show()
//            val intent = Intent(this, AccountCreatedActivity::class.java)
//            startActivity(intent)
//        }

        binding.createAcc.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}
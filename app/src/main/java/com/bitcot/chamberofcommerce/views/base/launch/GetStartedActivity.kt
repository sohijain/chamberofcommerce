package com.bitcot.chamberofcommerce.views.base.launch

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.databinding.ActivityGetStartedBinding
import com.bitcot.chamberofcommerce.views.ForgotPasswordActivity
import com.bitcot.chamberofcommerce.views.SignInActivity

class GetStartedActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityGetStartedBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnGetstarted.setOnClickListener {
//            Toast.makeText(this, "clicked", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)

        }
    }
}
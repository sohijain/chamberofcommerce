package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityMyProfileBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class MyProfileActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityMyProfileBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initViews() {

        binding.header.tvTitle.text = "My Profile"

        binding.btnEditprofile.setOnClickListener {
            val intent = Intent(this@MyProfileActivity, EditProfileActivity::class.java)
            startActivity(intent)
        }
        binding.cancel.setOnClickListener() {
            finish()
        }
    }
}
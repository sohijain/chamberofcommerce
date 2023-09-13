package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.databinding.ActivityEditProfileBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class EditProfileActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityEditProfileBinding::inflate)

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

    fun initViews(){
        binding.header.tvTitle.text = "Edit Profile"

        binding.btnSaveUpdate.setOnClickListener {
            val intent = Intent(this@EditProfileActivity, MyProfileActivity::class.java)
            startActivity(intent)
        }

        binding.cancel.setOnClickListener() {
            finish()
        }
    }
}
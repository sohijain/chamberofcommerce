package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityCreateEventBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class CreateEventActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityCreateEventBinding::inflate)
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
        binding.header.ivAdd.visibility = View.GONE
        binding.header.ivBack.setOnClickListener { finish() }
    }
}
package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityContactUsBinding
import com.bitcot.chamberofcommerce.databinding.ActivityMyProfileBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class ContactUsActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityContactUsBinding::inflate)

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
        binding.header.tvTitle.text = "Contact Us"
        binding.header.ivBack.setOnClickListener { finish() }

    }
}
package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCheckoutBinding
import com.bitcot.chamberofcommerce.viewmodel.ContactUsViewModel
import com.bitcot.chamberofcommerce.viewmodel.MemberBenefitsViewModel


class CheckOutActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityCheckoutBinding::inflate)
    val viewModel: MemberBenefitsViewModel by lazy {
        ViewModelProvider(this).get(MemberBenefitsViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initView()
    }

    private fun initView() {
        binding.header.profileTV.text="CheckOut"
    }
}
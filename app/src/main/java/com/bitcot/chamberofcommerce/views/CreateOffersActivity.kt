package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCreateOffersBinding

class CreateOffersActivity : AppCompatActivity() {
    val binding by viewBinding(ActivityCreateOffersBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.headerLL.tvTitle.setText("Create Offers")
        binding.headerLL.ivBack.setOnClickListener { finish() }

    }
}
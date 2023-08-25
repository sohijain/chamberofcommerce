package com.bitcot.chamberofcommerce.views

import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding


class CreateBuisnessActivity : AppCompatActivity() {

    val binding by viewBinding(ActivityCreateBuisnessBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            intent = Intent(this,BusinessAdditionalDetailActivity::class.java)
            startActivity(intent)
        }




    }

}
package com.bitcot.chamberofcommerce.views.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.FragmentProfileBinding
import com.bitcot.chamberofcommerce.views.BussinessActivity
import com.bitcot.chamberofcommerce.views.CreateBuisnessActivity
import com.bitcot.chamberofcommerce.views.MyProfileActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class ProfileFragment : MyBaseFragment(R.layout.fragment_profile) {

    private val binding by viewBinding(FragmentProfileBinding::bind)

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()

    }

    fun iniViews(){
        binding.myProfileTv.setOnClickListener {
            val intent = Intent(activity,MyProfileActivity::class.java)
            startActivity(intent)
        }
        binding.myBussinessTv.setOnClickListener {
            val intent = Intent(activity,CreateBuisnessActivity::class.java)
            startActivity(intent)
        }
        binding.myBusninessActivityTV.setOnClickListener {
            val intent = Intent(activity,BussinessActivity::class.java)
            startActivity(intent)
        }

    }

}
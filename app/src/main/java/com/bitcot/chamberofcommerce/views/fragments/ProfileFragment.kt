package com.bitcot.chamberofcommerce.views.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentProfileBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.views.AboutUsActivity
import com.bitcot.chamberofcommerce.views.ContactUsActivity
import com.bitcot.chamberofcommerce.views.MyBussinessActivity
import com.bitcot.chamberofcommerce.views.CreateBuisnessActivity
import com.bitcot.chamberofcommerce.views.MemberBenefitsActivity
import com.bitcot.chamberofcommerce.views.MyProfileActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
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

    fun iniViews() {
        binding.headerLL.tvTitle.setText("Account")
        binding.headerLL.ivBack.visibility = View.GONE
        binding.headerLL.ivAdd.visibility = View.GONE
        if (activity?.let {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
            } == true) {
            binding.myProfileTv.visibility = View.VISIBLE
            binding.myBussinessTv.visibility = View.VISIBLE
            binding.myBusninessActivityTV.visibility = View.VISIBLE
            binding.tvSignIn.visibility = View.GONE
        } else {
            binding.myProfileTv.visibility = View.GONE
            binding.myBussinessTv.visibility = View.GONE
            binding.myBusninessActivityTV.visibility = View.GONE
            binding.tvSignIn.visibility = View.VISIBLE
        }

        binding.myProfileTv.setOnClickListener {
            val intent = Intent(activity, MyProfileActivity::class.java)
            startActivity(intent)
        }
        binding.myBussinessTv.setOnClickListener {
            val intent = Intent(activity, CreateBuisnessActivity::class.java)
            startActivity(intent)
        }
        binding.myBusninessActivityTV.setOnClickListener {
            val intent = Intent(activity, MyBussinessActivity::class.java)
            startActivity(intent)
        }

        binding.tvSignIn.setOnClickListener {
            val intent = Intent(activity, SignInActivity::class.java)
            startActivity(intent)
        }

        binding.logOutTv.setOnClickListener {
            val intent = Intent(activity, SignInActivity::class.java)
            startActivity(intent)
        }

        binding.memberBenefitsTV.setOnClickListener {
            val intent = Intent(activity, MemberBenefitsActivity::class.java)
            startActivity(intent)
        }
        binding.aboutTv.setOnClickListener {
            val intent = Intent(activity, AboutUsActivity::class.java)
            startActivity(intent)
        }
        binding.contactUs.setOnClickListener {
            val intent = Intent(activity, ContactUsActivity::class.java)
            startActivity(intent)
        }


    }

}
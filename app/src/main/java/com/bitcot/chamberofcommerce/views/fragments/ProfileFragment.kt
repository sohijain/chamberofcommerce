package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.OfferAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.FragmentProfileBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.views.AboutUsActivity
import com.bitcot.chamberofcommerce.views.BusinessDetailActivity
import com.bitcot.chamberofcommerce.views.ChangePasswordActivity
import com.bitcot.chamberofcommerce.views.ContactUsActivity
import com.bitcot.chamberofcommerce.views.MyBussinessActivity
import com.bitcot.chamberofcommerce.views.CreateBuisnessActivity
import com.bitcot.chamberofcommerce.views.MainActivity
import com.bitcot.chamberofcommerce.views.MemberBenefitsActivity
import com.bitcot.chamberofcommerce.views.MyProfileActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class ProfileFragment() : MyBaseFragment(R.layout.fragment_profile) {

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
            binding.logOutTv.visibility = View.VISIBLE
        } else {
            binding.myProfileTv.visibility = View.GONE
            binding.myBussinessTv.visibility = View.GONE
            binding.myBusninessActivityTV.visibility = View.GONE
            binding.tvSignIn.visibility = View.VISIBLE
            binding.logOutTv.visibility = View.GONE

        }

        binding.myProfileTv.setOnClickListener {
            val intent = Intent(activity, MyProfileActivity::class.java)
            startActivity(intent)
        }
        binding.myBussinessTv.setOnClickListener {
            val ownBusinessList = ChamberCommerceApp.getUser(requireContext())?.ownBusiness
            Log.d("MyBusiness", "ownBusinessList: $ownBusinessList")
            if (ownBusinessList.isNullOrEmpty()) {
                val intent = Intent(activity, CreateBuisnessActivity::class.java)
                startActivity(intent)
            } else {
                val firstBusinessId = ownBusinessList[0]._id
                val intent = Intent(activity, BusinessDetailActivity::class.java)
                intent.putExtra("edit", true)
                intent.putExtra("_id", firstBusinessId)
                startActivity(intent)
            }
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
          showPopup(requireContext())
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
        binding.changePasswordTv.setOnClickListener {
            val intent = Intent(activity, ChangePasswordActivity::class.java)
            startActivity(intent)
        }
    }

    fun showPopup(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_logout, null)
        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val btnlogout = popupView.findViewById<Button>(R.id.btn_logout)
        val btncancel = popupView.findViewById<Button>(R.id.btn_cancel)
        val alertDialog = alertDialogBuilder.create()
        btnlogout.setOnClickListener {
            SharedPrefManager.getInstance(context).clearPreference(KBConstants.USER)
            requireActivity().finishAffinity()
            val intent = Intent(requireContext(), MainActivity::class.java)
            startActivity(intent)

        }
        btncancel.setOnClickListener {
            alertDialog.dismiss()
//            val transaction = supportFragmentManager.beginTransaction()
//            transaction.replace(R.id.fragment_container, ProfileFragment())
//            transaction.addToBackStack(null) // Optional: Allows you to navigate back to the previous fragment
//            transaction.commit()
        }

        alertDialog.show()
    }





}
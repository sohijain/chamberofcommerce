package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.OfferAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.FragmentProfileBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.LoginData
import com.bitcot.chamberofcommerce.viewmodel.GetUserViewModel
import com.bitcot.chamberofcommerce.viewmodel.LogOutViewModel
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
import com.google.gson.Gson

class ProfileFragment() : MyBaseFragment(R.layout.fragment_profile) {

    private val binding by viewBinding(FragmentProfileBinding::bind)
    val viewModel: GetUserViewModel by lazy {
        ViewModelProvider(this).get(GetUserViewModel::class.java)
    }

    val logOutViewModel: LogOutViewModel by lazy {
        ViewModelProvider(this).get(LogOutViewModel::class.java)
    }

    override fun onErrorCalled(it: String?) {
    }

    override fun onResume() {
        super.onResume()
    }

    override fun initObservers() {
        viewModel.getUserLiveData.observe(this) {
            val gson = Gson()
            val user = gson.toJson(it)
            SharedPrefManager.getInstance(requireActivity()).setPreference(KBConstants.USER, user)
        }

        logOutViewModel.logOutLiveData.observe(this) {
            Log.d(TAG, "initObservers: logOutLiveData")
            SharedPrefManager.getInstance(requireActivity()).removeAll()
            SharedPrefManager.getInstance(requireActivity()).clearPreference(KBConstants.AUTH_TOKEN)
            Log.i(TAG,"token..."+SharedPrefManager.getInstance(requireActivity()).getPreference(KBConstants.AUTH_TOKEN))
            val intent = Intent(requireContext(), MainActivity::class.java)
            startActivity(intent)
            requireActivity().finishAffinity()

        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()
        setUpLoader(logOutViewModel)

    }

    fun iniViews() {
        val UserId =
            SharedPrefManager.getInstance(requireActivity()).getPreference(KBConstants.USER_ID)
        if (UserId != null) {
            viewModel.getUser(UserId)
        }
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
            binding.changePasswordTv.visibility = View.VISIBLE
        } else {
            binding.myProfileTv.visibility = View.GONE
            binding.myBussinessTv.visibility = View.GONE
            binding.myBusninessActivityTV.visibility = View.GONE
            binding.tvSignIn.visibility = View.VISIBLE
            binding.logOutTv.visibility = View.GONE
            binding.changePasswordTv.visibility = View.GONE
        }

        if (activity?.let {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.HAS_OWN_BUSINESS)
            } == true) {

            binding.myBusninessActivityTV.visibility = View.VISIBLE
            binding.memberBenefitsTV.visibility = View.VISIBLE

        }else{
            binding.myBusninessActivityTV.visibility = View.GONE
            binding.memberBenefitsTV.visibility = View.GONE

        }

        binding.myProfileTv.setOnClickListener {
            val intent = Intent(activity, MyProfileActivity::class.java)
            startActivity(intent)
        }
        binding.myBussinessTv.setOnClickListener {
            val intent = Intent(activity, CreateBuisnessActivity::class.java)
            startActivity(intent)
            /*if (SharedPrefManager.getInstance(requireActivity())
                    .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
            ) {
                val intent = Intent(activity, BusinessDetailActivity::class.java)
                intent.putExtra("edit", true)
                intent.putExtra("_id",
                    SharedPrefManager.getInstance(requireActivity())
                        .getPreference(KBConstants.BUSINESS_ID)
                )
                startActivity(intent)
            } else {
                val intent = Intent(activity, CreateBuisnessActivity::class.java)
                startActivity(intent)
            }*/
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
            logOutViewModel.logOut()
        }
        btncancel.setOnClickListener {
            alertDialog.dismiss()
        }

        alertDialog.show()
    }


}
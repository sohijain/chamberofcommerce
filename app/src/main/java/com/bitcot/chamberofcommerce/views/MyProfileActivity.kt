package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityMyProfileBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.viewmodel.GetUserViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.android.material.bottomsheet.BottomSheetDialog

class MyProfileActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityMyProfileBinding::inflate)

    val viewModel: GetUserViewModel by lazy {
        ViewModelProvider(this).get(GetUserViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        if (UserId != null) {
            viewModel.getUser(UserId)
        }
        initViews()
    }

    override fun initObservers() {
        viewModel.getUserLiveData.observe(this, {
            setUpDetals(it)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews() {

        binding.header.tvTitle.text = "My Profile"

        binding.btnEditprofile.setOnClickListener {
            val intent = Intent(this@MyProfileActivity, EditProfileActivity::class.java)
            startActivity(intent)
        }
        binding.cancel.setOnClickListener() {
            finish()
        }

        binding.edtEmail.isEnabled = false
        binding.edtFirstname.isEnabled = false
        binding.edtLastname.isEnabled = false
    }
    fun setUpDetals(obj: GetUserData){
        if (obj.first_name != null && obj.first_name != "") {
            binding.edtFirstname.setText(obj.first_name)
        }
        if (obj.last_name != null && obj.last_name != "") {
            binding.edtLastname.setText(obj.last_name)
        }
        if (obj.email != null && obj.email != "") {
            binding.edtEmail.setText(obj.email)
        }
        if (!obj.profile.isNullOrEmpty() && obj.profile != null && obj.profile!!.isNotEmpty()) {
            binding.profileIV.load(obj.profile)
        } else {
            binding.profileIV.load(R.drawable.imageprofile)
        }
    }

}
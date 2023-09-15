package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityEditProfileBinding
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.viewmodel.GetUserViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject

class EditProfileActivity : MyAppCompatActivity() {



    val binding by viewBinding(ActivityEditProfileBinding::inflate)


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
        viewModel.updateUserLiveData.observe(this, {
            setUpDetals(it)
            showSnackbar("Profile Updated")
        })

        viewModel.getUserLiveData.observe(this, {
            setUpDetals(it)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews(){
        binding.header.tvTitle.text = "Edit Profile"

        binding.btnSaveUpdate.setOnClickListener {
            setupData()
            val intent = Intent(this@EditProfileActivity, MainActivity::class.java)
            startActivity(intent)
        }

        binding.cancel.setOnClickListener() {
            finish()
        }
        binding.edtEmail.isEnabled = false
    }

    fun setupData() {
        val obj = JSONObject()
        obj.put("first_name", binding.edtFirstname.text.toString())
        obj.put("last_name", binding.edtLastname.text.toString())
        obj.put("email", binding.edtEmail.text.toString())
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        if (UserId != null) {
            viewModel.updateUser(UserId,gsonObject)
        }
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
    }
}
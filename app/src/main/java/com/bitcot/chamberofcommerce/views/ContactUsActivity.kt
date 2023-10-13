package com.bitcot.chamberofcommerce.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityContactUsBinding
import com.bitcot.chamberofcommerce.databinding.ActivityMyProfileBinding
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.viewmodel.ContactUsViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject

class ContactUsActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityContactUsBinding::inflate)

    val viewModel: ContactUsViewModel by lazy {
        ViewModelProvider(this).get(ContactUsViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        initViews()
    }
    override fun initObservers() {
        viewModel.contactListLiveData.observe(this) {
            Toast.makeText(this, getString(R.string.success), Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finishAffinity()
        }
    }
    override fun onErrorCalled(it: String?) {
    }
    fun initViews(){
        binding.header.tvTitle.text = "Contact Us"
        binding.header.ivBack.setOnClickListener { finish() }

        binding.btnSaveContinue.setOnClickListener {
            setupData()
        }
    }
    private fun setupData(){
        val obj = JSONObject()
        obj.put("first_name",binding.etNameValue.text.toString())
        obj.put("last_name",binding.edtLastname.text.toString())
        obj.put("email",binding.etEmail.text.toString())
        obj.put("description",binding.edtDescription.text.toString())
        if (binding.chechbox.isChecked){
           obj.put("accept_policy",1)
        } else{
            obj.put("accept_policy",0)
        }
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.getContactDetail(gsonObject)
    }
}
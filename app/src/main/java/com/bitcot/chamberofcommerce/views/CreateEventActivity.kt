package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Spinner
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerEventAdapter
import com.bitcot.chamberofcommerce.adapters.SpinnerListAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityCreateEventBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class CreateEventActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityCreateEventBinding::inflate)

    val listing =
        arrayOf(
            "Cultural and Arts Events","Recreational and Sporting Events","Educational and Workshops",
            "Community Service and Volunteering","Social and Networking Events","Health and Wellness Events",
            "Community Planning and Engagement","Women Welfare Event"
        )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        val spinner = findViewById<Spinner>(R.id.spinner_event)

        val adapter = SpinnerEventAdapter(this, R.layout.spinner_event, listing)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        initViews()
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initViews(){
        binding.header.ivAdd.visibility = View.GONE
        binding.header.ivBack.setOnClickListener { finish() }
    }
}
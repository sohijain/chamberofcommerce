package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SelectedItemsAdapter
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
        spinner?.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                spinner.setSelection(position)
            }

        }
        initViews()

        binding.btnSaveContinue.setOnClickListener {
            isValidate()
        }

    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initViews(){
        binding.header.ivBack.setOnClickListener { finish() }
    }
    private fun isValidate(): Boolean {
        if (binding.etEventName.text.toString().isEmpty()) {
            binding.eventNameErrorTV.text = "Field is required"
            binding.eventNameErrorTV.visibility = View.VISIBLE
            return false
        } else if (!isValidName(binding.etEventName.text.toString())) {
            binding.eventNameErrorTV.text = "Invalid Field"
            binding.eventNameErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtDescription.text.toString().isEmpty()) {
            binding.descriptionErrorTV.text = "Field is required"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.eventNameErrorTV.visibility = View.GONE
            return false
        } else if (!isValidName(binding.edtDescription.text.toString())) {
            binding.descriptionErrorTV.text = "Invalid Field"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.eventNameErrorTV.visibility = View.GONE
            return false
        }
       return true
    }
    private fun isValidName(name: String): Boolean {
        val regex = "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}\$"
        return name.matches(Regex(regex))
    }

}
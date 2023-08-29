package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityCreateEventBinding
import com.bitcot.chamberofcommerce.databinding.ActivityForgotPasswordBinding
import com.bitcot.chamberofcommerce.databinding.MyActivityBussinessBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class MyBussinessActivity : MyAppCompatActivity() {

    val binding by viewBinding(MyActivityBussinessBinding::inflate)

    private var adapters: RecyclerView.Adapter<AllReviewsAdapter.ViewHolder>? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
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
        binding.header.ivBack.visibility = View.GONE
        binding.header.tvTitle.text = "My Business Activity "

        binding.allReviewsRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
        adapters = AllReviewsAdapter()
        binding.allReviewsRV.adapter = adapters
    }
}
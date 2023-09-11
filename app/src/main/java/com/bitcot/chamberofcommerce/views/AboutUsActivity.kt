package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AboutusClientsAdapter
import com.bitcot.chamberofcommerce.adapters.AllReviewsListAdapter
import com.bitcot.chamberofcommerce.adapters.BusinessDetailAdapter
import com.bitcot.chamberofcommerce.adapters.businessDetaildata
import com.bitcot.chamberofcommerce.databinding.ActivityAboutUsBinding
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding

class AboutUsActivity : AppCompatActivity() {
    private var adapter: RecyclerView.Adapter<AboutusClientsAdapter.ViewHolder>? = null
    private lateinit var clientList : ArrayList<businessDetaildata>
    val binding by viewBinding(ActivityAboutUsBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.header.profileTV.text = "About Us"
        binding.header.backIV.visibility = View.GONE
        datainitialize()
    }
    private fun datainitialize(){
        clientList = mutableListOf<businessDetaildata>() as ArrayList<businessDetaildata>
        clientList.add(
            businessDetaildata(R.drawable.officebuilding))
        clientList.add(businessDetaildata(R.drawable.modernbuilding))
        clientList.add(businessDetaildata(R.drawable.officebuilding))

        binding.ourClientsRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.HORIZONTAL,false)
        adapter = AboutusClientsAdapter(clientList)
        binding.ourClientsRV.adapter = adapter
    }

}
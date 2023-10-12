package com.bitcot.chamberofcommerce.views.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MyBusinessEventsAdapter
import com.bitcot.chamberofcommerce.adapters.MyBusinessOffersAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentMyOffersBinding
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import com.google.gson.JsonParser
import org.json.JSONObject


class MyOffersFragment : MyBaseFragment(R.layout.fragment_my_offers) {

    private var adapter: MyBusinessOffersAdapter? = null
    var businessMarketingList: ArrayList<MyActivityListData> = ArrayList()

    private val binding by viewBinding(FragmentMyOffersBinding::bind)

    val myActivityViewModel: MyBusinessViewModel by lazy {
        ViewModelProvider(this).get(MyBusinessViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpLoader(myActivityViewModel)
        initViews()
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        myActivityViewModel.myofferLiveData.observe(this, {
            adapter?.updatePublic(it)
            businessMarketingList = it as ArrayList<MyActivityListData>
        })
    }


    private fun initViews() {


        binding.myOfferRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )



        adapter = MyBusinessOffersAdapter(object : MyBusinessOffersAdapter.OnItemClickListener {
            override fun itemClick(position: Int, data: MyActivityListData) {
                val intent = Intent(activity, EventDetailActivity::class.java)
                // intent.putExtra("businessData",data)
                startActivity(intent)
            }
        })

        binding.myOfferRV.adapter = adapter

    }



    override fun onResume() {
        super.onResume()
        // Make the API call here when the fragment is visible
        myActivityViewModel.getofferList()
    }

}
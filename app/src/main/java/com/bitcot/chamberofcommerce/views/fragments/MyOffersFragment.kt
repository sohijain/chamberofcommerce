package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MyBusinessOffersAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentMyOffersBinding
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class MyOffersFragment(private val offerList: java.util.ArrayList<MyActivityListData>) : MyBaseFragment(R.layout.fragment_my_offers) {

    private lateinit var mCtx : Context
    private var adapter: MyBusinessOffersAdapter? = null
    var businessMarketingList: ArrayList<MyActivityListData> = ArrayList()

    private val binding by viewBinding(FragmentMyOffersBinding::bind)

    val myActivityViewModel: MyBusinessViewModel by lazy {
        ViewModelProvider(this).get(MyBusinessViewModel::class.java)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            mCtx = context
        } catch (e : Exception){
            e.printStackTrace()
        }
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
        myActivityViewModel.myofferLiveData.observe(this) {
            //adapter?.updatePublic(it)
            //businessMarketingList = it as ArrayList<MyActivityListData>
        }
    }

    private fun initViews() {
        adapter = MyBusinessOffersAdapter(mCtx, object : MyBusinessOffersAdapter.OnItemClickListener {
            override fun itemClick(position: Int, data: MyActivityListData) {
                val intent = Intent(activity, EventDetailActivity::class.java)
                // intent.putExtra("businessData",data)
                startActivity(intent)
            }
        })
        adapter?.updatePublic(offerList)

        binding.myOfferRV.adapter = adapter

    }



    override fun onResume() {
        super.onResume()
        // Make the API call here when the fragment is visible
      //  myActivityViewModel.getofferList()
    }

}
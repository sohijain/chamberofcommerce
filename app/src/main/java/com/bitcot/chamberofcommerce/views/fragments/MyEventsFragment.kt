package com.bitcot.chamberofcommerce.views.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MyBusinessEventsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentMyEventsBinding
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class MyEventsFragment(val eventList: java.util.ArrayList<MyActivityListData>) :
    MyBaseFragment(R.layout.fragment_my_events) {

    private var adapter: MyBusinessEventsAdapter? = null
    var businessMarketingList: ArrayList<MyActivityListData> = ArrayList()

    private val binding by viewBinding(FragmentMyEventsBinding::bind)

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
/*
        myActivityViewModel.myeventLiveData.observe(this, {
            adapter?.updatePublic(it)
            businessMarketingList = it as ArrayList<MyActivityListData>
        })
*/
    }

    private fun initViews() {

        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )



        adapter = MyBusinessEventsAdapter(object : MyBusinessEventsAdapter.OnItemClickListener {
            override fun itemClick(position: Int, data: MyActivityListData) {
                val intent = Intent(activity, EventDetailActivity::class.java)
                // intent.putExtra("businessData",data)
                startActivity(intent)
            }
        })
        adapter!!.updatePublic(eventList)

        binding.recentSearchRV.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        // Make the API call here when the fragment is visible
       // myActivityViewModel.geteventList()
    }
}

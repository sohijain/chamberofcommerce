package com.bitcot.chamberofcommerce.views.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentMyEventsBinding
import com.bitcot.chamberofcommerce.databinding.FragmentReviewsRatingsBinding
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class MyEventsFragment() : MyBaseFragment(R.layout.fragment_my_events) {

    private var adapter: EventsLIstAdapter? = null

    private var adapters: RecyclerView.Adapter<AllReviewsAdapter.ViewHolder>? = null

    private val binding by viewBinding(FragmentMyEventsBinding::bind)

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()

    }

    fun iniViews() {

        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )
        adapter = EventsLIstAdapter(object : EventsLIstAdapter.OnItemClickListener {
            override fun itemClick(position: Int, data: BusinessMarketingListData) {
                val intent = Intent(activity, EventDetailActivity::class.java)
                startActivity(intent)
            }

        })
        binding.recentSearchRV.adapter = adapter

    }


}
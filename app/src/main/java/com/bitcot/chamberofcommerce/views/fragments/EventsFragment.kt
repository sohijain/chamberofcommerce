package com.bitcot.chamberofcommerce.views.fragments

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentEventsBinding
import com.bitcot.chamberofcommerce.databinding.FragmentSearchBinding
import com.bitcot.chamberofcommerce.views.CreateEventActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class EventsFragment : MyBaseFragment(R.layout.fragment_events) {

    private var adapters: RecyclerView.Adapter<EventsLIstAdapter.ViewHolder>? = null

    private val binding by viewBinding(FragmentEventsBinding::bind)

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

    fun iniViews(){

        binding.recentSearchRV.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        adapters = EventsLIstAdapter()
        binding.recentSearchRV.adapter = adapters

        binding.eventsTV.setOnClickListener {
            val builder: AlertDialog.Builder = AlertDialog.Builder(requireContext())
            val viewcreatevent = LayoutInflater.from(requireContext()).inflate(R.layout.activity_create_event, null)
            builder.setView(viewcreatevent)

            val alertDialog = builder.create()
            alertDialog.setCancelable(false)

            val ivCross = viewcreatevent.findViewById<ImageButton>(R.id.iv_cross)

            ivCross.setOnClickListener { alertDialog.dismiss() }

            alertDialog.show() // Show the AlertDialog
        }


    }

}
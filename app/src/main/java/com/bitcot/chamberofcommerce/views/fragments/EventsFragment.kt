package com.bitcot.chamberofcommerce.views.fragments

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Spinner
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.adapters.OfferAdapter
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.adapters.SpinnerAllCategories
import com.bitcot.chamberofcommerce.adapters.SpinnerListAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentEventsBinding
import com.bitcot.chamberofcommerce.databinding.FragmentSearchBinding
import com.bitcot.chamberofcommerce.views.CreateEventActivity
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.MainActivity
import com.bitcot.chamberofcommerce.views.MyProfileActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class EventsFragment(private val onItemClick :onItemClickListener ) : MyBaseFragment(R.layout.fragment_events) {

    private var mCtx : Context ?= null
    private var adapters: RecyclerView.Adapter<EventsLIstAdapter.ViewHolder>? = null

    private val binding by viewBinding(FragmentEventsBinding::bind)

    val listing =
        arrayOf(
           "Show All Categories" ,"Cultural and Arts Events","Recreational and Sporting Events","Educational and Workshops",
            "Community Service and Volunteering","Social and Networking Events","Health and Wellness Events",
            "Community Planning and Engagement","Women Welfare Event"
        )

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        mCtx = context
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//        val spinner = findViewById<Spinner>(R.id.spinner_event)

        val adapter = mCtx?.let { SpinnerAllCategories(it, R.layout.spinner_allcategories, listing) }
        adapter?.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
         binding.spinnerAllCategories.adapter = adapter
        iniViews()
    }

    fun iniViews(){

        binding.headerLL.tvTitle.text = "Events"
binding.headerLL.ivAdd.visibility= View.VISIBLE
        binding.recentSearchRV.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        adapters = EventsLIstAdapter(object :EventsLIstAdapter.OnItemClickListener{
            override fun itemClick(position: Int) {
              val intent = Intent(activity,EventDetailActivity::class.java)
              startActivity(intent)
            }

        })
        binding.recentSearchRV.adapter = adapters

        binding.headerLL.ivAdd.setOnClickListener {
            val intent = Intent(activity, CreateEventActivity::class.java)
            startActivity(intent)
        }

        binding.headerLL.ivBack.setOnClickListener {
          onItemClick.onBackClick()
        }
        binding.headerLL.ivBack.visibility = View.GONE

    }
    public interface onItemClickListener{
        fun onBackClick()

    }


}
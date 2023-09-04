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
import com.bitcot.chamberofcommerce.databinding.FragmentFreeTierBinding
import com.bitcot.chamberofcommerce.databinding.FragmentSearchBinding
import com.bitcot.chamberofcommerce.views.CreateEventActivity
import com.bitcot.chamberofcommerce.views.MyProfileActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class FreeTierFragment : MyBaseFragment(R.layout.fragment_free_tier) {


    private val binding by viewBinding(FragmentFreeTierBinding::bind)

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




    }

}
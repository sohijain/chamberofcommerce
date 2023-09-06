package com.bitcot.chamberofcommerce.views.fragments

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Recycler
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.adapters.RecentSearchTagAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentSearchBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.views.FavouritesListActivity
import com.bitcot.chamberofcommerce.views.SearchRecentActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class SearchFragment : MyBaseFragment(R.layout.fragment_search) {

    private val binding by viewBinding(FragmentSearchBinding::bind)

    private var layoutManager: RecyclerView.LayoutManager? = null
    private var adapter: RecyclerView.Adapter<RecentSearchAdapter.ViewHolder>? = null
    private var adapters: RecyclerView.Adapter<RecentSearchTagAdapter.ViewHolder>? = null
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()
    }


    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    fun iniViews() {

        binding.filterIcon.setOnClickListener {
            val intent = Intent(activity, SearchRecentActivity::class.java)
            startActivity(intent)
        }

        binding.searchView.setOnClickListener {

            val intent = Intent(activity, SearchRecentActivity::class.java)
            startActivity(intent)
        }

        binding.recentSearchRV.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        adapter = RecentSearchAdapter()
        binding.recentSearchRV.adapter = adapter

        binding.recentSearchRV.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

            }
        })

        binding.basedRecentSearchTagRV.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        adapters = RecentSearchTagAdapter()
        binding.basedRecentSearchTagRV.adapter = adapters

        binding.basedRecentSearchTagRV.addOnScrollListener(object :
            RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

            }
        })
        if (activity?.let {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
            } == true) {
            binding.companyIV.ivFav.visibility = View.VISIBLE
            binding.companyIV.ivFav.setImageResource(R.drawable.baseline_favorite)

        } else {
            binding.companyIV.ivFav.visibility = View.VISIBLE
            binding.companyIV.ivFav.setImageResource(R.drawable.fav_border)

        }
        binding.companyIV.ivFav.setOnClickListener {
            if (activity?.let {
                    SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
                } == true) {
                val intent = Intent(activity, FavouritesListActivity::class.java)
                startActivity(intent)
            } else {
                val intent = Intent(activity, SignInActivity::class.java)
                startActivity(intent)
            }
        }


    }

}
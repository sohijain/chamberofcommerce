package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.adapters.RecentSearchTagAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentSearchBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.views.BusinessDetailActivity
import com.bitcot.chamberofcommerce.views.FavouritesListActivity
import com.bitcot.chamberofcommerce.views.SearchRecentActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class SearchFragment : MyBaseFragment(R.layout.fragment_search) {

    var filterSortByName : String = ""
    var filterByCategories: String = ""

    private val binding by viewBinding(FragmentSearchBinding::bind)

    val businessListingViewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    var businessdetail: ArrayList<Listing> = ArrayList()
    var adapter: RecentSearchAdapter? = null
    var businessListAdapter: RecentSearchTagAdapter? = null
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()
        setUpLoader(businessListingViewModel)
    }


    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        businessListingViewModel.businessListingLiveData.observe(this) {
            if (it != null) {
                businessListAdapter?.updateBusinessList(it)
            }
            businessdetail = it as ArrayList<Listing>
        }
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
        adapter =
            RecentSearchAdapter(requireContext(), object : RecentSearchAdapter.OnItemClickListener {
                override fun itemClick(position: Int) {
                    val intent = Intent(activity, BusinessDetailActivity::class.java)
                    startActivity(intent)
                }

            })
        binding.recentSearchRV.adapter = adapter

//        adapter?.onConnected = {
//            showPopup(requireContext())
//        }
        adapter?.onImage = {
            val intent = Intent(activity, BusinessDetailActivity::class.java)
            startActivity(intent)
        }

        businessListAdapter = RecentSearchTagAdapter(requireContext(),businessdetail)
        binding.basedRecentSearchTagRV.adapter = businessListAdapter
        binding.basedRecentSearchTagRV.apply {
            layoutManager = GridLayoutManager(activity, 2)
        }
        businessListingViewModel.getBusinessListing(filterSortByName,filterByCategories,"0")
        businessListAdapter?.onConnected = { position, id ->
            val intent = Intent(activity, BusinessDetailActivity::class.java)
            intent.putExtra("_id", id)
            Log.d(TAG, "businessdetailid: ${id}")
            startActivity(intent)
        }

        businessListAdapter?.onImage = { position, name ->
            showPopup(requireContext(), name)
        }




        if (activity?.let {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
            } == true) {
            binding.companyIV.ivFav.visibility = View.VISIBLE
            binding.companyIV.ivFav.setImageResource(R.drawable.baseline_detail_two_favorite_24)

        } else {
            binding.companyIV.ivFav.visibility = View.VISIBLE
            binding.companyIV.ivFav.setImageResource(R.drawable.baseline_detail_favorite_24)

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

    fun showPopup(context: Context, businessName: String) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val businessNameTextView: TextView = popupView.findViewById(R.id.bussinessNameTV)
        businessNameTextView.text = businessName

        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }


}
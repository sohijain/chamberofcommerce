package com.bitcot.chamberofcommerce.views.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MyBusinessOffersAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentMyOffersBinding
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import com.google.gson.JsonParser
import org.json.JSONObject


class MyOffersFragment : MyBaseFragment(R.layout.fragment_my_offers) {

    private var adapter: MyBusinessOffersAdapter? = null
    var businessMarketingList: ArrayList<BusinessMarketingListData> = ArrayList()

    private val binding by viewBinding(FragmentMyOffersBinding::bind)

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this) {
            adapter?.updatePublic(it)
            businessMarketingList = it as ArrayList<BusinessMarketingListData>
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        setUpLoader(businessMarketingListViewModel)
        return super.onCreateView(inflater, container, savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViews()

    }

    private fun initViews() {
        val obj = JSONObject()
        obj.put("limit", 10)
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        businessMarketingListViewModel.getBusinessMarketingList(10,0,0,)

        adapter = MyBusinessOffersAdapter(this)

        binding.myOfferRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )

        binding.myOfferRV.adapter = adapter


    }




}
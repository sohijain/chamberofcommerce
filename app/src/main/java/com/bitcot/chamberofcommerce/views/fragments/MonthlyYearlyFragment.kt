package com.bitcot.chamberofcommerce.views.fragments

import android.content.ContentValues
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MemberBenefitsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentMonthlyYearlyBinding
import com.bitcot.chamberofcommerce.models.gson.PlanPointsDataList
import com.bitcot.chamberofcommerce.viewmodel.MemberBenefitsViewModel
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class MonthlyYearlyFragment : MyBaseFragment(R.layout.fragment_monthly_yearly) {

    var planPoints: ArrayList<PlanPointsDataList> = ArrayList()
    var adapter: MemberBenefitsAdapter? = null


    private val binding by viewBinding(FragmentMonthlyYearlyBinding::bind)

    val ViewModel: MemberBenefitsViewModel by lazy {
        ViewModelProvider(this).get(MemberBenefitsViewModel::class.java)
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {

        ViewModel.memberBenefitsListingLiveData.observe(this) { memberBenefitsList ->
            val communityBusinessTierPlan =
                memberBenefitsList.filter { it.title == "Premium Business Advantage" }
            Log.d(ContentValues.TAG, "Received ${memberBenefitsList.size} items")
            adapter?.updateBusinessList(memberBenefitsList.get(0).plan_points)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpLoader(ViewModel)
        iniViews()

    }

    fun iniViews(){

        ViewModel.getMemberBenefitsListing()

        adapter = MemberBenefitsAdapter(requireContext(), planPoints)
        binding.recyclerview.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.recyclerview.adapter = adapter




    }

}
package com.bitcot.chamberofcommerce.views.fragments


import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentReviewsRatingsBinding
import com.bitcot.chamberofcommerce.models.gson.BusinessListing
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.models.gson.Review
import com.bitcot.chamberofcommerce.models.gson.ReviewsList
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class ReviewsRatingsFragment() : MyBaseFragment(R.layout.fragment_reviews_ratings) {

//    private var adapters: RecyclerView.Adapter<AllReviewsAdapter.ViewHolder>? = null
//    var reviewsList: ArrayList<Review> = ArrayList()
//
//    private var allReviewsAdapter : AllReviewsAdapter? = null

    private val binding by viewBinding(FragmentReviewsRatingsBinding::bind)

    val myBusinessViewModel: MyBusinessViewModel by lazy {
        ViewModelProvider(this).get(MyBusinessViewModel::class.java)
    }
//    val myBusinessViewModel: MyBusinessViewModel by lazy {
//        ViewModelProvider(this).get(MyBusinessViewModel::class.java)
//    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
//        myBusinessViewModel.myBusinessLiveData.observe(this){
//             allReviewsAdapter?.updateReviewList(it)
//             reviewsList = it as ArrayList<Review>
//        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//        setUpLoader(myBusinessViewModel)
        iniViews()

//        myBusinessViewModel.getReviewList()
    }

    fun iniViews() {
//        binding.allReviewsRV.layoutManager = LinearLayoutManager(requireContext(),
//            LinearLayoutManager.VERTICAL,false)
//        allReviewsAdapter = AllReviewsAdapter()
//        binding.allReviewsRV.adapter = allReviewsAdapter
    }




}
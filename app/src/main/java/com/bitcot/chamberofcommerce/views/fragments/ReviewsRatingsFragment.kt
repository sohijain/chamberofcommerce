package com.bitcot.chamberofcommerce.views.fragments


import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentReviewsRatingsBinding
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.models.gson.Review
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class ReviewsRatingsFragment(val businessList: java.util.ArrayList<MyActivityListData>) : MyBaseFragment(R.layout.fragment_reviews_ratings) {

    var reviewsList: ArrayList<Review> = ArrayList()

    private var allReviewsAdapter : AllReviewsAdapter? = null

    private val binding by viewBinding(FragmentReviewsRatingsBinding::bind)

    val myBusinessViewModel: MyBusinessViewModel by lazy {
        ViewModelProvider(this).get(MyBusinessViewModel::class.java)
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        myBusinessViewModel.myBusinessLiveData.observe(this) {
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpLoader(myBusinessViewModel)
        iniViews()

    }

    fun iniViews() {


        binding.allReviewsRV.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        allReviewsAdapter = AllReviewsAdapter()
        if(businessList.get(0).review!=null)
        allReviewsAdapter?.updateReviewList(businessList.get(0).review)

        binding.allReviewsRV.adapter = allReviewsAdapter
    }


    override fun onResume() {
        super.onResume()
        // Make the API call here when the fragment is visible
      //  myBusinessViewModel.getReviewList()
    }


}
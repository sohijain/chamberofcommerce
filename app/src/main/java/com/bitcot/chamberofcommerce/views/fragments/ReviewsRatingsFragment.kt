package com.bitcot.chamberofcommerce.views.fragments


import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentReviewsRatingsBinding
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.models.gson.Review
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import org.junit.rules.Timeout.seconds
import java.text.SimpleDateFormat
import java.util.Date


class ReviewsRatingsFragment(val businessList: java.util.ArrayList<MyActivityListData>) :
    MyBaseFragment(R.layout.fragment_reviews_ratings) {

    var reviewsList: ArrayList<Review> = ArrayList()

    private var allReviewsAdapter: AllReviewsAdapter? = null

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
        allReviewsAdapter = AllReviewsAdapter()
        if (businessList.size > 0) {
            binding.profileNameTV.text = businessList[0].company_name
            val formatter = SimpleDateFormat("dd/MM/yyyy hh:mm a")
            val dateString: String = formatter.format(
                Date((businessList[0].created_at?._seconds?.times(1000L))?.toLong() ?: 0L)
            )
            binding.dateTv.text = dateString

            binding.ratingBar.rating = businessList[0].average_rating ?: 0f
            if (businessList[0].review != null && businessList[0].review.size > 0) {
                binding.allReviewsTv.visibility = View.VISIBLE
                allReviewsAdapter?.updateReviewList(businessList[0].review)
            }
        }

        binding.allReviewsRV.adapter = allReviewsAdapter
    }


    override fun onResume() {
        super.onResume()
        // Make the API call here when the fragment is visible
        //  myBusinessViewModel.getReviewList()
    }


}
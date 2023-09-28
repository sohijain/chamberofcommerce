package com.bitcot.chamberofcommerce.views.fragments


import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentReviewsRatingsBinding
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment

class ReviewsRatingsFragment() : MyBaseFragment(R.layout.fragment_reviews_ratings) {

    private var adapters: RecyclerView.Adapter<AllReviewsAdapter.ViewHolder>? = null

    private val binding by viewBinding(FragmentReviewsRatingsBinding::bind)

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

    fun iniViews() {
        binding.allReviewsRV.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)
        adapters = AllReviewsAdapter()
        binding.allReviewsRV.adapter = adapters
    }


}
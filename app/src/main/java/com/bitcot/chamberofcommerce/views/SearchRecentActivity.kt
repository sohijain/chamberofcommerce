package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.RecentSearchTagAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySplashBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class SearchRecentActivity : MyAppCompatActivity() {
    val binding by viewBinding(ActivitySearchRecentBinding::inflate)

    private var adapters: RecyclerView.Adapter<SearchResultsAdapter.ViewHolder>? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initViews(){

        binding.header.ivFav.visibility = View.VISIBLE

        binding.recentSearchRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
        adapters = SearchResultsAdapter()
        binding.recentSearchRV.adapter = adapters


        binding.recentSearchTV.setOnClickListener {
            binding.showfiltersCC.visibility = View.VISIBLE
        }

        binding.sortbyTV.setOnClickListener {
            if (binding.sortbyCC.isVisible) {
                binding.sortbyCC.visibility = View.GONE
                binding.sortbyTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.baseline_keyboard_arrow_down_24,
                    0
                )

            } else {
                binding.sortbyTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.baseline_keyboard_arrow_up_24,
                        0
                    )

                binding.sortbyCC.visibility = View.VISIBLE
            }
        }

        binding.distanceTitleTV.setOnClickListener {
            if (binding.distanceCC.isVisible) {
                binding.distanceCC.visibility = View.GONE
                binding.distanceTitleTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.baseline_keyboard_arrow_down_24,
                    0
                )

            } else {
                binding.distanceTitleTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.baseline_keyboard_arrow_up_24,
                        0
                    )

                binding.distanceCC.visibility = View.VISIBLE
            }
        }

        binding.dateTitleTV.setOnClickListener {
            if (binding.dateCC.isVisible) {
                binding.dateCC.visibility = View.GONE
                binding.dateTitleTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.baseline_keyboard_arrow_down_24,
                    0
                )

            } else {
                binding.dateTitleTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.baseline_keyboard_arrow_up_24,
                        0
                    )

                binding.dateCC.visibility = View.VISIBLE
            }
        }
    }
}
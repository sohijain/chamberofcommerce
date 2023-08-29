package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityFavouritesListBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class FavouritesListActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityFavouritesListBinding::inflate)

    private var adapters: RecyclerView.Adapter<SearchResultsAdapter.ViewHolder>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initView()
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initView(){

        binding.header.tvTitle.text = "Favourites List"
        binding.header.ivAdd.setImageResource(R.drawable.baseline_favorite)

        binding.recentSearchRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
        adapters = SearchResultsAdapter()
        binding.recentSearchRV.adapter = adapters

    }
}
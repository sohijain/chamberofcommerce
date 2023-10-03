package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.CategoryListAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityFavouritesListBinding
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class FavouritesListActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityFavouritesListBinding::inflate)
    var filterSortByName : String = ""
    var filterByCategories: String = ""
    var adapters: SearchResultsAdapter? = null
    var adapter: CategoryListAdapter?= null
    var businessdetail: ArrayList<Listing> = ArrayList()

    val businessListingViewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initView()
        setUpLoader(businessListingViewModel)

    }

    override fun initObservers() {

        businessListingViewModel.businessListingLiveData.observe(this) {
            if (it != null) {
                adapters?.updateBusinessList(it)
            }
            businessdetail = it as ArrayList<Listing>
        }

    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initView(){
        businessListingViewModel.getBusinessListing(filterSortByName,filterByCategories,"1")
        binding.header.tvTitle.text = "Favourites"
        binding.recentSearchRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
//        adapters = SearchResultsAdapter(this, object : SearchResultsAdapter.OnItemClickListener{
//            override fun itemClick(position: Int) {
//                val intent = Intent(this@FavouritesListActivity,BusinessDetailActivity::class.java)
//                startActivity(intent)
//            }
//
//            override fun fav(position: Int, isSelected: Int) {
//
//            }
//
//
//        })
//        binding.recentSearchRV.adapter = adapters
//
//        adapters?.onConnected = {
//            showPopup(this)
//        }
        binding.ivFilter.setOnClickListener {
            if (binding.showfiltersCC.visibility == View.VISIBLE) {
                binding.showfiltersCC.visibility = View.GONE
                binding.ivFilter.setImageResource(R.drawable.filters)

            } else {
                binding.ivFilter.setImageResource(R.drawable.filterdown)
                binding.showfiltersCC.visibility = View.VISIBLE

            }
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

        binding.categoriesTitleTV.setOnClickListener {
            if (binding.tagRV.isVisible){
                binding.tagRV.visibility = View.GONE

                binding.categoriesTitleTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.baseline_keyboard_arrow_down_24,
                    0
                )

            } else {
                binding.categoriesTitleTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.baseline_keyboard_arrow_up_24,
                        0
                    )

                binding.tagRV.visibility = View.VISIBLE
            }
//            var name : ArrayList<String> =  ArrayList()
//            name.add("Architecture")
//            name.add("Aviation")
//            name.add("Accounts")
//            name.add("Attorneys")
//            name.add("Event Management")
//            name.add("Advertising")
//            name.add("Food and Beverage")
//            adapter = CategoryListAdapter(name)
//
//            binding.tagRV.adapter = adapter


        }

        binding.alphabeticalAtoZTV.setOnClickListener {
            if (binding.alphabeticalAtoZTV.isChecked) {
                binding.alphabeticalZtoATV.isChecked = false
            }
        }

        binding.alphabeticalZtoATV.setOnClickListener {
            if (binding.alphabeticalZtoATV.isChecked) {
                binding.alphabeticalAtoZTV.isChecked = false
            }
        }

    }

    fun showPopup(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        // You can customize the dialog further using alertDialogBuilder methods

        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }
}
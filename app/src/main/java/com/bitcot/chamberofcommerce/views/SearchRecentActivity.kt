package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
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
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.BusinessFavViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject

class SearchRecentActivity : MyAppCompatActivity() {
    lateinit var listingId: String
    val binding by viewBinding(ActivitySearchRecentBinding::inflate)

    val businessFavViewModel: BusinessFavViewModel by lazy {
        ViewModelProvider(this).get(BusinessFavViewModel::class.java)

    }

    var adapter: CategoryListAdapter?= null

    //    private var adapters: RecyclerView.Adapter<SearchResultsAdapter.ViewHolder>? = null
    var adapters: SearchResultsAdapter? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()
        listingId = intent.getStringExtra(KBConstants.BUSINESS_TYPE_LISTING).toString()
    }

    override fun initObservers() {
      businessFavViewModel.businessFavViewModel.observe(this){

      }
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }
//    fun setupData(){
//        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
//        val obj = JSONObject()
//        obj.put("user_id", UserId)
//        obj.put("business_type_id", listingId)
//        val gsonParser = JsonParser()
//        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
//        businessFavViewModel.isFavourite(gsonObject)
//    }

    fun initViews() {

        binding.header.ivFav.visibility = View.VISIBLE
        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.VERTICAL, false
        )
        adapters = SearchResultsAdapter(this,object : SearchResultsAdapter.OnItemClickListener{
            override fun itemClick(position: Int) {
              val intent = Intent(this@SearchRecentActivity,BusinessDetailActivity::class.java)
              startActivity(intent)
            }

            override fun fav(position: Int, isSelected : Int) {
                val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
                val obj = JSONObject()
                obj.put("user_id", UserId)
                obj.put("is_favorite", isSelected)
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                businessFavViewModel.isFavourite("DLtmJhw5xVDh8qby0oj7", gsonObject)
            }

        })
        binding.recentSearchRV.adapter = adapters

        adapters?.onConnected = {
            showPopup(this)
        }
        adapters?.onImage = {
            val intent = Intent(this, BusinessDetailActivity::class.java)
            startActivity(intent)
        }
        if (this.let {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
            }) {
            binding.header.ivFav.visibility = View.VISIBLE
            binding.header.ivFav.setImageResource(R.drawable.baseline_favorite)

        } else {
            binding.header.ivFav.visibility = View.VISIBLE
            binding.header.ivFav.setImageResource(R.drawable.fav_border)
        }


        binding.header.ivFav.setOnClickListener {
            if (this.let {
                    SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
                }) {
                val intent = Intent(this, FavouritesListActivity::class.java)
                startActivity(intent)
            }
            else{
                val intent = Intent(this, SignInActivity::class.java)
                startActivity(intent)
            }
        }

        binding.ivFilter.setOnClickListener {
            if (binding.showfiltersCC.visibility == View.VISIBLE) {
                binding.showfiltersCC.visibility = View.GONE
                binding.ivFilter.setImageResource(R.drawable.filters)

            } else {
                binding.ivFilter.setImageResource(R.drawable.filterdown)
                binding.showfiltersCC.visibility = View.VISIBLE

            }
        }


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
            val name : ArrayList<String> =  ArrayList()
            name.add("Architecture")
            name.add("Aviation")
            name.add("Accounts")
            name.add("Attorneys")
            name.add("Event Management")
            name.add("Advertising")
            name.add("Food and Beverage")
            adapter = CategoryListAdapter(name)

            binding.tagRV.adapter = adapter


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



//        binding.distanceTitleTV.setOnClickListener {
//            if (binding.distanceCC.isVisible) {
//                binding.distanceCC.visibility = View.GONE
//                binding.distanceTitleTV.setCompoundDrawablesWithIntrinsicBounds(
//                    0,
//                    0,
//                    R.drawable.baseline_keyboard_arrow_down_24,
//                    0
//                )
//
//            } else {
//                binding.distanceTitleTV
//                    .setCompoundDrawablesWithIntrinsicBounds(
//                        0,
//                        0,
//                        R.drawable.baseline_keyboard_arrow_up_24,
//                        0
//                    )
//
//                binding.distanceCC.visibility = View.VISIBLE
//            }
//        }
//
//        binding.dateTitleTV.setOnClickListener {
//            if (binding.dateCC.isVisible) {
//                binding.dateCC.visibility = View.GONE
//                binding.dateTitleTV.setCompoundDrawablesWithIntrinsicBounds(
//                    0,
//                    0,
//                    R.drawable.baseline_keyboard_arrow_down_24,
//                    0
//                )
//
//            } else {
//                binding.dateTitleTV
//                    .setCompoundDrawablesWithIntrinsicBounds(
//                        0,
//                        0,
//                        R.drawable.baseline_keyboard_arrow_up_24,
//                        0
//                    )
//
//                binding.dateCC.visibility = View.VISIBLE
//            }
//        }
    }




    private fun showPopup(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        // You can customize the dialog further using alertDialogBuilder methods

        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }
}
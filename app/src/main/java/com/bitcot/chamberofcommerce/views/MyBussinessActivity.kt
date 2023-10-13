package com.bitcot.chamberofcommerce.views

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.adapters.MyBusinessActivityViewPagerAdapter
import com.bitcot.chamberofcommerce.databinding.MyActivityBussinessBinding
import com.bitcot.chamberofcommerce.helpers.JsonUtils
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.models.gson.Review
import com.bitcot.chamberofcommerce.viewmodel.MyBusinessViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.android.material.tabs.TabLayout
import com.google.gson.JsonObject

class MyBussinessActivity : MyAppCompatActivity() {

    private val myBusinessList1:  ArrayList<MyActivityListData> = ArrayList()
    private val myeventList1:  ArrayList<MyActivityListData> = ArrayList()
    private val myofferList1:  ArrayList<MyActivityListData> = ArrayList()
    val binding by viewBinding(MyActivityBussinessBinding::inflate)
    val myBusinessViewModel: MyBusinessViewModel by lazy {
        ViewModelProvider(this).get(MyBusinessViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()
        setUpLoader(myBusinessViewModel)
        myBusinessViewModel.getReviewList()
        setupTabLayout()
        // setupViewPager()
    }

    override fun initObservers() {
        myBusinessViewModel.myBusinessLiveDataObject.observe(this) {
            setupViewPager(it)
        }
    }

    override fun onErrorCalled(it: String?) {
    }

    fun initViews(){
        binding.header.tvTitle.text = "My Business Activity"
        binding.header.ivBack.visibility = View.GONE
    }
    private fun setupViewPager(myActivityListData: JsonObject) {
        binding.viewPager.apply {
            if(myActivityListData.has("BusinessListing")){
                val obj = myActivityListData.get("BusinessListing").asJsonArray
                for (i in obj) {
                    val myBusinessList: MyActivityListData =
                        JsonUtils.parseJson<MyActivityListData>(i.toString())
                    myBusinessList1.add(myBusinessList)
                }
                Log.i(TAG,"myBusinessList1..."+myBusinessList1.size)

            }
            if(myActivityListData.has("eventsListing")){
                val obj = myActivityListData.get("eventsListing").asJsonArray
                for (i in obj) {
                    val myBusinessList: MyActivityListData =
                        JsonUtils.parseJson<MyActivityListData>(i.toString())
                    myeventList1.add(myBusinessList)
                }
                Log.i(TAG,"myeventList1..."+myeventList1.size)

            }
            if(myActivityListData.has("BusinessListing")){
                val obj = myActivityListData.get("BusinessListing").asJsonArray
                for (i in obj) {
                    val myBusinessList: MyActivityListData =
                        JsonUtils.parseJson<MyActivityListData>(i.toString())
                    myofferList1.add(myBusinessList)
                }
                Log.i(TAG,"myofferList1..."+myofferList1.size)
            }
            adapter = MyBusinessActivityViewPagerAdapter(myBusinessList1,myofferList1,myeventList1,supportFragmentManager, binding.tabLayout.tabCount)
            addOnPageChangeListener(TabLayout.TabLayoutOnPageChangeListener(binding.tabLayout))
        }

    }


    private fun setupTabLayout() {
        binding.tabLayout.apply {
            addTab(this.newTab().setText("Reviews & Ratings"))
            addTab(this.newTab().setText("My Events"))
            addTab(this.newTab().setText("My Offers"))

            addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: TabLayout.Tab?) {
                    tab?.position?.let {
                        binding.viewPager.currentItem = it
                    }
                }

                override fun onTabUnselected(tab: TabLayout.Tab?) {


                    }


                override fun onTabReselected(tab: TabLayout.Tab?) {
                }
            })
        }
    }
}


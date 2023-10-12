package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MyBusinessActivityViewPagerAdapter
import com.bitcot.chamberofcommerce.adapters.ViewPagerAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityEditProfileBinding
import com.bitcot.chamberofcommerce.databinding.ActivityMemberBenefitsBinding
import com.bitcot.chamberofcommerce.databinding.MyActivityBussinessBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.android.material.tabs.TabLayout

class MyBussinessActivity : MyAppCompatActivity() {

    val binding by viewBinding(MyActivityBussinessBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()
        setupTabLayout()
        setupViewPager()
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initViews(){
        binding.header.tvTitle.text = "My Business Activity"
        binding.header.ivBack.visibility = View.GONE
    }
    private fun setupViewPager() {
        binding.viewPager.apply {
            adapter = MyBusinessActivityViewPagerAdapter(supportFragmentManager, binding.tabLayout.tabCount)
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


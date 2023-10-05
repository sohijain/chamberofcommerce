package com.bitcot.chamberofcommerce.views

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bitcot.chamberofcommerce.databinding.ActivityMainBinding
import com.bitcot.chamberofcommerce.viewmodel.MainViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.ChamberCommerceApp
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.GetUserViewModel
import com.bitcot.chamberofcommerce.views.fragments.EventsFragment
import com.bitcot.chamberofcommerce.views.fragments.OffersFragment
import com.bitcot.chamberofcommerce.views.fragments.ProfileFragment
import com.bitcot.chamberofcommerce.views.fragments.SearchFragment


class MainActivity : MyAppCompatActivity() {


    private val binding: ActivityMainBinding by viewBinding(
        ActivityMainBinding::inflate
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        //loadFragment(SearchFragment())
        initViews()


    }

    override fun initObservers() {

    }

    override fun onErrorCalled(it: String?) {
    }

//    override fun initObservers() {
//    }
//
//    override fun onErrorCalled(it: String?) {
//    }

    fun initViews() {
        val searchFragment = SearchFragment()
        supportFragmentManager.beginTransaction().replace(R.id.main_fragment, searchFragment)
            .commit()


        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_search -> {
                    loadFragment(SearchFragment())
                    true
                }
                R.id.navigation_offers -> {
                    loadFragment(OffersFragment(object : OffersFragment.onItemClickListener {
                        override fun onBackClick() {
                            loadFragment(SearchFragment())
                        }
                    }))
                    true
                }
                R.id.navigation_events -> {
                    loadFragment(EventsFragment(object : EventsFragment.onItemClickListener {
                        override fun onBackClick() {
                            loadFragment(SearchFragment())
                        }

                    }))
                    true
                }
/*
                R.id.navigation_liked -> {
                    loadFragment(LikedFragment())
                    true
                }
*/
                R.id.navigation_profile -> {
                    loadFragment(ProfileFragment())
                    true
                }
                else -> {
                    loadFragment(SearchFragment())
                    true
                }

            }

        }
//        loadFragment(searchFragment)
    }


    fun loadFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.main_fragment, fragment)
        transaction.addToBackStack(null)
        transaction.commit()

    }

}
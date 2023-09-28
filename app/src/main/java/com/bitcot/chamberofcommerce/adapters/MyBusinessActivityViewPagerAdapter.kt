package com.bitcot.chamberofcommerce.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.bitcot.chamberofcommerce.views.fragments.FreeTierFragment
import com.bitcot.chamberofcommerce.views.fragments.MonthlyYearlyFragment
import com.bitcot.chamberofcommerce.views.fragments.MyEventsFragment
import com.bitcot.chamberofcommerce.views.fragments.MyOffersFragment
import com.bitcot.chamberofcommerce.views.fragments.ReviewsRatingsFragment

class MyBusinessActivityViewPagerAdapter(fm: FragmentManager, var tabCount: Int) : FragmentPagerAdapter(fm) {

    override fun getItem(position: Int): Fragment {
        return when (position) {
            0 -> ReviewsRatingsFragment()
            1 -> MyEventsFragment()
            2 -> MyOffersFragment()
            else -> ReviewsRatingsFragment()
        }
    }

    override fun getCount(): Int {
        return tabCount
    }

    override fun getPageTitle(position: Int): CharSequence {
        return "Tab " + (position + 1)
    }


}
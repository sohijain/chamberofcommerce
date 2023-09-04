package com.bitcot.chamberofcommerce.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.bitcot.chamberofcommerce.views.fragments.FreeTierFragment
import com.bitcot.chamberofcommerce.views.fragments.MonthlyYearlyFragment

class ViewPagerAdapter(fm: FragmentManager, var tabCount: Int) : FragmentPagerAdapter(fm) {

    override fun getItem(position: Int): Fragment {
        return when (position) {
            0 -> FreeTierFragment()
            1 -> MonthlyYearlyFragment()
            else -> FreeTierFragment()
        }
    }

    override fun getCount(): Int {
        return tabCount
    }

    override fun getPageTitle(position: Int): CharSequence {
        return "Tab " + (position + 1)
    }


}

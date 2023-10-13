package com.bitcot.chamberofcommerce.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.bitcot.chamberofcommerce.models.gson.MyActivityListData
import com.bitcot.chamberofcommerce.views.fragments.MyEventsFragment
import com.bitcot.chamberofcommerce.views.fragments.MyOffersFragment
import com.bitcot.chamberofcommerce.views.fragments.ReviewsRatingsFragment

/*    private fun MyBusinessActivityViewPagerAdapter(
        fm: java.util.ArrayList<MyActivityListData>,
        tabCount: java.util.ArrayList<MyActivityListData>,
        myeventList1: java.util.ArrayList<MyActivityListData>,
        supportFragmentManager: FragmentManager,
        tabCount1: Int
    ): MyBusinessActivityViewPagerAdapter {
        TODO("Not yet implemented")
    }
*/
class MyBusinessActivityViewPagerAdapter(
     val businessList: java.util.ArrayList<MyActivityListData>,
     val offerList: java.util.ArrayList<MyActivityListData>,
     val eventList: java.util.ArrayList<MyActivityListData>,
    fm: FragmentManager,
    var tabCount: Int
) : FragmentPagerAdapter(fm) {

    override fun getItem(position: Int): Fragment {
        return when (position) {
            0 -> ReviewsRatingsFragment(businessList)
            1 -> MyEventsFragment(eventList)
            2 -> MyOffersFragment(offerList)
            else -> ReviewsRatingsFragment(businessList)
        }
    }

    override fun getCount(): Int {
        return tabCount
    }

    override fun getPageTitle(position: Int): CharSequence {
        return "Tab " + (position + 1)
    }


}
package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsAdapter
import com.bitcot.chamberofcommerce.adapters.AllReviewsListAdapter
import com.bitcot.chamberofcommerce.adapters.BusinessDetailAdapter
import com.bitcot.chamberofcommerce.adapters.Offersdata
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.adapters.RecentSearchTagAdapter
import com.bitcot.chamberofcommerce.adapters.businessDetaildata
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment

class BusinessDetailActivity : AppCompatActivity() {
    private var layoutManager: RecyclerView.LayoutManager? = null
    private var adapter: RecyclerView.Adapter<BusinessDetailAdapter.ViewHolder>? = null
    private var adapters: RecyclerView.Adapter<AllReviewsListAdapter.ViewHolder>? = null
    private lateinit var businessList : ArrayList<businessDetaildata>

    val binding by viewBinding(ActivityBusinessDetailBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        datainitialize()

        binding.downarrowIV.setOnClickListener {
            if (binding.timeTV.isVisible) {
                binding.timeTV.visibility = View.GONE
                binding.timeTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.downarrows,
                    0
                )

            } else {
                binding.timeTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.downarrows,
                        0
                    )

                binding.timeTV.visibility = View.VISIBLE
            }
        }

        binding.businessDetailRV.layoutManager = LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false)
        binding.businessDetailRV.adapter = adapter



    }
    private fun datainitialize(){
        businessList = mutableListOf<businessDetaildata>() as ArrayList<businessDetaildata>
        businessList.add(
            businessDetaildata(R.drawable.comp))
        businessList.add(businessDetaildata(R.drawable.comp2))
        businessList.add(businessDetaildata(R.drawable.comp3))

        adapter = BusinessDetailAdapter(businessList)


        binding.allReviewsRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
        adapters = AllReviewsListAdapter()
        binding.allReviewsRV.adapter = adapters
    }


}
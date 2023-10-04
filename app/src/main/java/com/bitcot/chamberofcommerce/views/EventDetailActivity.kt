package com.bitcot.chamberofcommerce.views

import android.content.ContentValues.TAG
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.databinding.ActivityEventDetailBinding
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class EventDetailActivity : MyAppCompatActivity() {
    lateinit var category: String
    lateinit var description : String
    var eventsLIstAdapter : EventsLIstAdapter? = null
    val binding by viewBinding(ActivityEventDetailBinding::inflate)

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(businessMarketingListViewModel)
        val data = intent.getSerializableExtra("businessData") as? BusinessMarketingListData

        if (data != null) {
            Log.i(TAG,"description..."+data.description)
        }

        category = intent.getStringExtra("category_name").toString()
        description = intent.getStringExtra("description").toString()

    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this, {
//            eventsLIstAdapter?.updatePublic(it.)
//

        })
    }



    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }
}
package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.CategoryDropDownAdapter
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.adapters.SpinnerAllCategories
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentEventsBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.CreateEventActivity
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import com.google.gson.JsonParser
import org.json.JSONObject
import java.util.*
import kotlin.collections.ArrayList
import com.whiteelephant.monthpicker.MonthPickerDialog


class EventsFragment(private val onItemClick: onItemClickListener) :
    MyBaseFragment(R.layout.fragment_events) {
    private var selectedItemId: String? = null
    private var mCtx: Context? = null
    private var adapter: EventsLIstAdapter? = null
    var businessMarketingList: ArrayList<BusinessMarketingListData> = ArrayList()
    var category: String? = null
    var description: String? = null


    private val binding by viewBinding(FragmentEventsBinding::bind)

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }
    val viewModel by lazy {
        ViewModelProvider(this).get(CategoryViewModel::class.java)
    }
    private var categoryListData = ArrayList<CategoryListData>()


    val listing =
        arrayOf(
            "Show All Categories",
            "Cultural and Arts Events",
            "Recreational and Sporting Events",
            "Educational and Workshops",
            "Community Service and Volunteering",
            "Social and Networking Events",
            "Health and Wellness Events",
            "Community Planning and Engagement",
            "Women Welfare Event"
        )

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this) {
            adapter?.updatePublic(it)
            businessMarketingList = it as ArrayList<BusinessMarketingListData>
        }
        viewModel.categoryListLiveData.observe(this) {
            if (it != null)
                setUpCategoryList(it)
        }

    }


    private fun setUpCategoryList(it: java.util.ArrayList<CategoryListData>) {

        val category = CategoryListData()
        category.name = "Show All Categories"
        it.add(0, category)
        val customDropDownAdapter = CategoryDropDownAdapter(requireActivity(), it)

        /*  val adapter = SpinnerListAdapter(this,android.R.layout.simple_spinner_item, it)
          adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) */// Set the dropdown item layout
        binding.spinnerAllCategories.adapter = customDropDownAdapter
        binding.spinnerAllCategories.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (position != 0) {
                        val selectedItem = it[position]
                        selectedItemId =
                            selectedItem.Id.toString() // Replace '_id' with the actual property name if needed
                        businessMarketingList.clear()
                        adapter?.updatePublic(businessMarketingList)
                        businessMarketingListViewModel.getBusinessMarketingList(
                            100,
                            0,
                            1,
                            selectedItemId
                        )

                    }
                    else{
                        businessMarketingList.clear()
                        adapter?.updatePublic(businessMarketingList)
                        businessMarketingListViewModel.getBusinessMarketingList(
                            100,
                            0,
                            1
                        )

                    }

                    // Now, 'selectedItemId' contains the ID of the selected item.
                    // You can use it as needed.
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    // This method is called when nothing is selected. You can handle this case as needed.
                }
            }

    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        mCtx = context
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        setUpLoader(businessMarketingListViewModel)
        return super.onCreateView(inflater, container, savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        val spinner = findViewById<Spinner>(R.id.spinner_event)

        /* val adapter =
             mCtx?.let { SpinnerAllCategories(it, R.layout.spinner_allcategories, listing) }
         adapter?.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
         binding.spinnerAllCategories.adapter = adapter*/
        iniViews()
        viewModel.getCategoryList("1")

    }

    private fun iniViews() {
        val obj = JSONObject()
        obj.put("limit", 10)
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        businessMarketingListViewModel.getBusinessMarketingList(100, 0, 1)

        binding.headerLL.tvTitle.text = "Events"
        binding.headerLL.ivAdd.visibility = View.VISIBLE
        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.VERTICAL, false
        )
        adapter = EventsLIstAdapter(object : EventsLIstAdapter.OnItemClickListener {

            override fun itemClick(position: Int, data: BusinessMarketingListData) {
                val intent = Intent(activity, EventDetailActivity::class.java)
                intent.putExtra("category_name", category)
                intent.putExtra("description", description)
                intent.putExtra("businessData", data)
                startActivity(intent)
            }

        })
        binding.recentSearchRV.adapter = adapter

        binding.headerLL.ivAdd.setOnClickListener {
            if (SharedPrefManager.getInstance(requireActivity())
                    .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
            ) {
                val intent = Intent(activity, CreateEventActivity::class.java)
                startActivity(intent)
            } else {
                showSnackbar("Add a Business to create an Offer")
            }

        }

/*
        binding.headerLL.ivBack.setOnClickListener {
            onItemClick.onBackClick()
        }
*/
        binding.headerLL.ivBack.visibility = View.VISIBLE
        binding.headerLL.ivBack.setOnClickListener {
            val calendar = Calendar.getInstance()
            val currentYear = calendar.get(Calendar.YEAR)
            val currentMonth = calendar.get(Calendar.MONTH)
            val builder = MonthPickerDialog.Builder(
                requireActivity(),
                MonthPickerDialog.OnDateSetListener { selectedMonth, selectedYear ->
                    Log.i(TAG,"selectedYear..."+selectedYear+"...selectedMonth..."+selectedMonth)

                    // Handle the selected year and month
                    // Do something with selectedYear and selectedMonth
                },
                currentYear,
                currentMonth
            )

            builder.setActivatedMonth(currentMonth)
                .setMinYear(1900)
                .setMaxYear(2100)
                .setMonthRange(Calendar.JANUARY, Calendar.DECEMBER)
               // .showMonthOnly()
                .build()
                .show()
        }
    }


    public interface onItemClickListener {
        fun onBackClick()

    }


}
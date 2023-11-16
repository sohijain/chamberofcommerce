package com.bitcot.chamberofcommerce.views.fragments

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.CategoryDropDownAdapter
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentEventsBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.CreateEventActivity
import com.bitcot.chamberofcommerce.views.EventDetailActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import com.google.gson.JsonParser
import com.stripe.param.SubscriptionScheduleUpdateParams.Phase.EndDate
import org.json.JSONObject
import java.util.*
import kotlin.collections.ArrayList
import com.whiteelephant.monthpicker.MonthPickerDialog
import java.text.SimpleDateFormat


class EventsFragment(private val onItemClick: onItemClickListener) :
    MyBaseFragment(R.layout.fragment_events) {
    private val calendar = Calendar.getInstance()
    lateinit var textView: TextView
    private var selectedItemId: String? = null
    private var mCtx: Context? = null
    private var date = ""
    private var adapter: EventsLIstAdapter? = null
    var businessMarketingList: ArrayList<BusinessMarketingListData> = ArrayList()
    var categoryList : ArrayList<CategoryListData> = ArrayList()
    var category: String? = null
    var description: String? = null


    private val binding by viewBinding(FragmentEventsBinding::bind)

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this)[BusinessMarketingViewModel::class.java]
    }
    val viewModel by lazy {
        ViewModelProvider(this)[CategoryViewModel::class.java]
    }
    private var categoryListData = ArrayList<CategoryListData>()

    private var arrEventList: ArrayList<BusinessMarketingListData>? = ArrayList()
    private var page: Int = 1
    private var offset: Int = 0
    private var isLoading: Boolean = false

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this) {
            if (it.isEmpty()) {
                binding.noDataTextView.visibility = View.VISIBLE
                // Hide the RecyclerView
                binding.eventsRV.visibility = View.GONE
            } else {
                isLoading = false
                binding.noDataTextView.visibility = View.GONE
                binding.eventsRV.visibility = View.VISIBLE
                arrEventList?.addAll(it)
                arrEventList?.let { it1 -> adapter?.updatePublic(it1) }
                businessMarketingList = it as ArrayList<BusinessMarketingListData>
                adapter?.notifyDataSetChanged()
            }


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
        binding.spinnerAllCategories.adapter = customDropDownAdapter
        binding.spinnerAllCategories.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    if (position == 0) {
                        businessMarketingList.clear()
                        arrEventList?.clear()
                        businessMarketingListViewModel.getBusinessMarketingList(
                            100, offset,
                            1,"","","",""
                        )
                        adapter?.updatePublic(businessMarketingList)
                    } else if (position != 0) {
                        val selectedItem = it[position]
                        selectedItemId = selectedItem.Id.toString()
                        businessMarketingList.clear()
                        arrEventList?.clear()
                        adapter?.updatePublic(businessMarketingList)
                        businessMarketingListViewModel.getBusinessMarketingList(
                            100, offset,
                            1,
                            selectedItemId,"","",""
                        )
                        isLoading = true
                    } else {
                        businessMarketingList.clear()
                        adapter?.updatePublic(businessMarketingList)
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
        iniViews()
        viewModel.getCategoryList("1")

    }

    private fun iniViews() {
        binding.headerLL.tvTitle.text = "Events"
        val layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.eventsRV.layoutManager = layoutManager

        binding.eventsRV.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()
                Log.d(TAG, "EventListApi ::: onScrolled: isLoading :: $isLoading")
                if (!isLoading) {
                    val layoutManagerNew = recyclerView.layoutManager as LinearLayoutManager
                    val totalItemCount = layoutManagerNew.itemCount
                    val lastVisibleItem = layoutManagerNew.findLastVisibleItemPosition()
                    Log.d(
                        TAG,
                        "EventListApi ::: onScrolled: totalItemCount :: $totalItemCount :: lastVisibleItem :: $lastVisibleItem lastVisibleItemPosition :: $lastVisibleItemPosition"
                    )
                    if (lastVisibleItem == totalItemCount - 1) {
                        Log.d(TAG, "EventListApi ::: onScrolled: scroll")
                    }

                    /*if (lastVisibleItemPosition == (arrEventList?.size?.minus(1) ?: 0)){
                        offset = (page-1)*20x
                        businessMarketingListViewModel.getBusinessMarketingList(100,offset, 1)
                        isLoading = true
                        page += 1
                    }*/
                }
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                Log.d(TAG, "EventListApi ::: onScrollStateChanged: newState :: $newState")
            }
        })

        adapter = context?.let { it ->
            EventsLIstAdapter(it, object : EventsLIstAdapter.OnItemClickListener {
                override fun itemClick(position: Int, data: BusinessMarketingListData) {
                    if (SharedPrefManager.getInstance(requireActivity())
                            .getBooleanPreference(Constants.IS_LOGIN)
                    ) {
                        val intent = Intent(activity, EventDetailActivity::class.java)
                        intent.putExtra("category_name", category)
                        intent.putExtra("description", description)
                        intent.putExtra("businessData", data)
                        intent.putExtra("eventId", data.id)
                        intent.putExtra("eventUserId", data.userId)
                        startActivity(intent)
                    }
                    else{
                        showEventDetailDialog(requireContext())
                    }
                }
            })
        }
          binding.eventsRV.adapter = adapter

        if (SharedPrefManager.getInstance(requireActivity()).getBooleanPreference(Constants.HAS_OWN_BUSINESS)) {
            binding.headerLL.ivAdd.visibility = View.VISIBLE
            binding.headerLL.ivAdd.setOnClickListener {
                val intent = Intent(activity, CreateEventActivity::class.java)
                startActivity(intent)
            }
        }else{
            binding.headerLL.ivAdd.visibility = View.GONE
        }
        binding.headerLL.ivCalendar.visibility = View.VISIBLE

        binding.headerLL.ivCalendar.setOnClickListener {
            showSelectEndDateDialog(requireContext())
        }

    }
    public interface onItemClickListener {
        fun onBackClick()
    }
    override fun onResume() {
        super.onResume()
       if (isLoading){
         refreshData()
       }
    // Other logic to refresh data
    }
    private fun refreshData(){
        businessMarketingList.clear()
        arrEventList?.clear()
        adapter?.updatePublic(businessMarketingList)
        if (selectedItemId == null) {
            businessMarketingListViewModel.getBusinessMarketingList(100, offset, 1,"","","","")
        } else {
            businessMarketingListViewModel.getBusinessMarketingList(100, offset, 1, selectedItemId,"","","")
        }
        isLoading = true
        businessMarketingListViewModel.getBusinessMarketingList(100, offset, 1, "","", "", "")
        // Other logic to refresh data
    }

    private fun getCurrentDateString(): String {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return dateFormat.format(Date())
    }
    fun showSelectEndDateDialog(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_calendar, null)
        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val btnReset = popupView.findViewById<Button>(R.id.btn_reset)
        val btnSaveUpdate = popupView.findViewById<Button>(R.id.btn_saveUpdate)
        val selectEndDate = popupView.findViewById<TextView>(R.id.txt_selectEndDate)
        val alertDialog = alertDialogBuilder.create()

        selectEndDate.setOnClickListener {
           showDatePickerDialog(selectEndDate)
        }

        btnSaveUpdate.setOnClickListener {
            businessMarketingList.clear()
            arrEventList?.clear()
            Log.d(TAG, "showPopup: selectEndDate :: ${selectEndDate.text.toString().trim()}")

            // Log the size of the list before filtering
            Log.d(TAG, "Total items before filtering: ${arrEventList?.size}")
            val startDate = getCurrentDateString() // Current date as the start date
            val endDate = selectEndDate.text.toString().trim()
                adapter?.updatePublic(businessMarketingList)
                businessMarketingListViewModel.getBusinessMarketingList(
                    100, offset, 1,
                    selectedItemId, startDate, endDate, "daterange"
                )
                alertDialog.dismiss()
        }

        btnReset.setOnClickListener {
            businessMarketingList.clear()
            adapter?.updatePublic(businessMarketingList)
            businessMarketingListViewModel.getBusinessMarketingList(100,offset, 1,"","","","")
            alertDialog.dismiss()
        }
        alertDialog.show()
    }

    private fun showDatePickerDialog(selectEndDate: TextView) {
        val currentDate = Calendar.getInstance()
        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _: DatePicker, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, monthOfYear)
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                selectEndDate.text = dateFormat.format(calendar.time)
            }

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            dateSetListener,
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Set the minimum date to the current date
        datePickerDialog.datePicker.minDate = currentDate.timeInMillis

        datePickerDialog.show()
    }

    private fun showEventDetailDialog(context: Context){
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dilog_showeventdetail, null)
        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val btnCancel = popupView.findViewById<Button>(R.id.btn_cancel)
        val btnLogin = popupView.findViewById<Button>(R.id.btn_login)
        val alertDialog = alertDialogBuilder.create()

        btnCancel.setOnClickListener {
            alertDialog.dismiss()
        }
        btnLogin.setOnClickListener {
            val intent = Intent(activity,SignInActivity::class.java)
            startActivity(intent)
        }
        alertDialog.show()
    }
}
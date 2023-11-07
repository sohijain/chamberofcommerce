package com.bitcot.chamberofcommerce.views.fragments


import android.app.AlertDialog
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat.getSystemService
import androidx.core.content.getSystemService
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.OfferAdapter
import com.bitcot.chamberofcommerce.adapters.OffersListAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentOffersBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.BusinessMarketingListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.FeauturedBusinessViewModel
import com.bitcot.chamberofcommerce.views.CreateOffersActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class OffersFragment(private val onItemClick: onItemClickListener) :
    MyBaseFragment(R.layout.fragment_offers) {


    private val binding by viewBinding(FragmentOffersBinding::bind)
    var businessMarketingList: ArrayList<BusinessMarketingListData> = ArrayList()

    private var adapter: OfferAdapter? = null

    private var offerListAdapter: OffersListAdapter? = null
    var isShow = false

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }

    val feauturedListingViewModel: FeauturedBusinessViewModel by lazy {
        ViewModelProvider(this).get(FeauturedBusinessViewModel::class.java)
    }

    private var arrOfferList: ArrayList<BusinessMarketingListData>? = ArrayList()
    private var page: Int = 1
    private var offset: Int = 0

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this) {
            if (it.isEmpty()) {
                binding.noDataTextView.visibility = View.VISIBLE
                // Hide the RecyclerView
                binding.offersListRV.visibility = View.GONE
            } else {
                binding.noDataTextView.visibility = View.GONE
                binding.offersListRV.visibility = View.VISIBLE
                offerListAdapter?.updatePublic(it)
                businessMarketingList = it as ArrayList<BusinessMarketingListData>
            }
        }

        feauturedListingViewModel.businessfeaturedLiveData.observe(this) {
            adapter?.updatePublic(it)
            businessMarketingList = it as ArrayList<BusinessMarketingListData>
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()
        setUpLoader(businessMarketingListViewModel)
        setUpLoader(feauturedListingViewModel)

        businessMarketingListViewModel.getBusinessMarketingList(10, offset, 0,"","","")

    }

    fun iniViews() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                businessMarketingListViewModel.viewsearch(0, query!!)
                setUpLoader(businessMarketingListViewModel)
                offerListAdapter?.getFilter()?.filter(query)
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                Log.d(TAG, "onQueryTextChange: $newText")
                offerListAdapter?.getFilter()?.filter(newText)
                offerListAdapter?.notifyDataSetChanged()
                return true
            }
        })

        binding.searchicon.setOnClickListener {
            val query = binding.searchView.query.toString()
            businessMarketingListViewModel.viewsearch(0, query)
            binding.recentSearchTV.visibility = View.VISIBLE
            setUpLoader(businessMarketingListViewModel)
            offerListAdapter?.getFilter()?.filter(query)
        }

        binding.header.tvTitle.text = "Offers"

        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )

        feauturedListingViewModel.getofferfeaturedList(20, 1, 0)
        adapter = OfferAdapter(object : OfferAdapter.OnItemClickListener {

            override fun itemClick(position: Int, data: BusinessMarketingListData) {
                if (SharedPrefManager.getInstance(requireActivity())
                        .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
                ) {
                    val builder: AlertDialog.Builder = AlertDialog.Builder(activity)
                    val dialogView =
                        LayoutInflater.from(activity).inflate(R.layout.dialog_offer, null)
                    builder.setView(dialogView)
                    val alertDialog = builder.create()
                    alertDialog.setCancelable(true)
                    val txtShow = dialogView.findViewById<TextView>(R.id.txt_show)
                    val txtCopy = dialogView.findViewById<TextView>(R.id.txt_copy)
                    val txtCode = dialogView.findViewById<TextView>(R.id.txt_code)
                    val offer_text = dialogView.findViewById<TextView>(R.id.offer_text)
                    val txt_percentoff = dialogView.findViewById<TextView>(R.id.txt_percentoff)
                    val tvBusinessName = dialogView.findViewById<TextView>(R.id.tvBusinessName)
                    val txt_terms_conditions1 =
                        dialogView.findViewById<TextView>(R.id.txt_terms_conditions1)
                    if (!data.promoCode.isNullOrEmpty()) {
                        txtCode.text = data.promoCode
                    }
                    if (!data.description.isNullOrEmpty()) {
                        offer_text.text = data.description
                    }
                    if (!data.termsAndConditions.isNullOrEmpty()) {
                        txt_terms_conditions1.text = data.termsAndConditions
                    }
                    if (!data.title.isNullOrEmpty()) {
                        tvBusinessName.text = data.title
                        txt_percentoff.text = "Win " + data.title
                    }
                    txtShow.setOnClickListener {
                        Log.d(TAG, "itemClick:::isShow::: $isShow")
                        if (!isShow) {
                            txtCode.inputType = InputType.TYPE_CLASS_TEXT
                            txtShow.text = "Hide"
                            isShow = true
                        } else {
                            txtCode.inputType =
                                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                            txtShow.text = "Show"
                            isShow = false
                        }
                    }
                    txtCopy.setOnClickListener {
                        val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Copied Text", txtCode.text)
                        clipboard.setPrimaryClip(clip)

                        Toast.makeText(requireContext(), "Text copied to clipboard", Toast.LENGTH_SHORT).show()
                    }

                    val ivClose = dialogView.findViewById<ImageView>(R.id.ivClose)
                    ivClose.setOnClickListener() {
                        alertDialog.dismiss()
                    }

                    alertDialog.show()
                }
                else{
                    showOfferDialog(requireContext())
                }
            }
        })

        binding.recentSearchRV.adapter = adapter

        if (SharedPrefManager.getInstance(requireActivity())
                .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
        ) {
            binding.header.ivAdd.visibility = View.VISIBLE
            binding.header.ivAdd.setOnClickListener {
                val intent = Intent(activity, CreateOffersActivity::class.java)
                startActivity(intent)
            }

        } else {
            binding.header.ivAdd.visibility = View.GONE
        }

        binding.offersListRV.apply {
            layoutManager = GridLayoutManager(activity, 2)
            offerListAdapter = OffersListAdapter(object : OffersListAdapter.onItemClickListener {

                override fun itemClick(position: Int, data: BusinessMarketingListData) {
                    if (SharedPrefManager.getInstance(requireActivity())
                            .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
                    ) {
                        val builder: AlertDialog.Builder = AlertDialog.Builder(activity)
                        val dialogView =
                            LayoutInflater.from(activity).inflate(R.layout.dialog_offer, null)
                        builder.setView(dialogView)
                        val alertDialog = builder.create()
                        alertDialog.setCancelable(true)
                        val txtShow = dialogView.findViewById<TextView>(R.id.txt_show)
                        val txtCode = dialogView.findViewById<TextView>(R.id.txt_code)
                        val txtCopy = dialogView.findViewById<TextView>(R.id.txt_copy)
                        val offer_text = dialogView.findViewById<TextView>(R.id.offer_text)
                        val txt_percentoff = dialogView.findViewById<TextView>(R.id.txt_percentoff)
                        val tvBusinessName = dialogView.findViewById<TextView>(R.id.tvBusinessName)
                        val txt_terms_conditions1 =
                            dialogView.findViewById<TextView>(R.id.txt_terms_conditions1)
                        if (!data.promoCode.isNullOrEmpty()) {
                            txtCode.text = data.promoCode
                        }
                        if (!data.description.isNullOrEmpty()) {
                            offer_text.text = data.description
                        }
                        if (!data.termsAndConditions.isNullOrEmpty()) {
                            txt_terms_conditions1.text = data.termsAndConditions
                        }
                        if (!data.title.isNullOrEmpty()) {
                            tvBusinessName.text = data.title
                            txt_percentoff.text = "Win " + data.title
                        }
                        txtCopy.setOnClickListener {
                            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = ClipData.newPlainText("Copied Text", txtCode.text)
                            clipboard.setPrimaryClip(clip)

                            Toast.makeText(requireContext(), "Text copied to clipboard", Toast.LENGTH_SHORT).show()
                        }

                        txtShow.setOnClickListener {
                            Log.d(TAG, "itemClick:::isShow::: $isShow")
                            if (!isShow) {
                                txtCode.inputType = InputType.TYPE_CLASS_TEXT
                                txtShow.text = "Hide"
                                isShow = true
                            } else {
                                txtCode.inputType =
                                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                                txtShow.text = "Show"
                                isShow = false
                            }
                        }

                        val ivClose = dialogView.findViewById<ImageView>(R.id.ivClose)
                        ivClose.setOnClickListener() {
                            alertDialog.dismiss()
                        }

                        alertDialog.show()
                    }
                    else{
                        showOfferDialog(requireContext())
                    }
                }
            })

            binding.offersListRV.adapter = offerListAdapter
        }
        val layoutManager = GridLayoutManager(activity, 2, GridLayoutManager.VERTICAL, false)
        binding.offersListRV.layoutManager = layoutManager
//        binding.offersListRV.addOnScrollListener(object : RecyclerView.OnScrollListener(){
//            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
//                super.onScrolled(recyclerView, dx, dy)
//                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()
//                if (lastVisibleItemPosition == (arrOfferList?.size?.minus(1) ?: 0)){
//                    page += 1
//                    offset = (page-1)*20
//                    businessMarketingListViewModel.getBusinessMarketingList(100,offset, 0)
//                }
//            }
//        })
    }

    public interface onItemClickListener {
        fun onBackClick()
    }

    override fun onResume() {
        super.onResume()
        businessMarketingListViewModel.getBusinessMarketingList(100, offset, 0,"","","")
        // Other logic to refresh data
    }

    private fun showOfferDialog(context: Context){
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dilog_showeventdetail, null)
        val alertDialogBuilder = androidx.appcompat.app.AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val textdesc = popupView.findViewById<TextView>(R.id.txt_loginDetail)
        val btnCancel = popupView.findViewById<Button>(R.id.btn_cancel)
        val btnLogin = popupView.findViewById<Button>(R.id.btn_login)
        val alertDialog = alertDialogBuilder.create()

        textdesc.text = "You Have to login first to see Offer details"
        btnCancel.setOnClickListener {
            alertDialog.dismiss()
        }
        btnLogin.setOnClickListener {
            val intent = Intent(activity, SignInActivity::class.java)
            startActivity(intent)
        }
        alertDialog.show()
    }


}
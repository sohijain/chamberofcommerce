package com.bitcot.chamberofcommerce.views.fragments


import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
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
import com.bitcot.chamberofcommerce.views.CreateOffersActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class OffersFragment(private val onItemClick: onItemClickListener) :
    MyBaseFragment(R.layout.fragment_offers) {


    private val binding by viewBinding(FragmentOffersBinding::bind)
    var businessMarketingList: ArrayList<BusinessMarketingListData> = ArrayList()

    private var adapter: RecyclerView.Adapter<OfferAdapter.ViewHolder>? = null
    private var offerListAdapter: OffersListAdapter? = null
    var isShow = false

    val businessMarketingListViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this).get(BusinessMarketingViewModel::class.java)
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    override fun initObservers() {
        businessMarketingListViewModel.businessMarketingLiveData.observe(this) {
            offerListAdapter?.updatePublic(it)
            businessMarketingList = it as ArrayList<BusinessMarketingListData>
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()
        setUpLoader(businessMarketingListViewModel)
        businessMarketingListViewModel.getBusinessMarketingList(10, 0, 0)

    }

    fun iniViews() {

        binding.header.tvTitle.text = "Offers"

        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )
        adapter = OfferAdapter(object : OfferAdapter.OnItemClickListener {
            override fun itemClick(position: Int) {
                val builder: AlertDialog.Builder = AlertDialog.Builder(activity)
                val dialogView = LayoutInflater.from(activity).inflate(R.layout.dialog_offer, null)
                builder.setView(dialogView)
                val alertDialog = builder.create()
                alertDialog.setCancelable(true)
                val txtShow = dialogView.findViewById<TextView>(R.id.txt_show)
                val txtCode = dialogView.findViewById<TextView>(R.id.txt_code)
                txtShow.setOnClickListener {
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

        })

        binding.recentSearchRV.adapter = adapter
        binding.header.ivAdd.visibility = View.VISIBLE

        binding.header.ivAdd.setOnClickListener {
            if (SharedPrefManager.getInstance(requireActivity())
                    .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
            ) {
                val intent = Intent(activity, CreateOffersActivity::class.java)
                startActivity(intent)
            } else {
                showSnackbar("Add a Business to create an Offer")
            }
        }
        binding.offersListRV.setOnClickListener {

        }

        binding.offersListRV.apply {
            layoutManager = GridLayoutManager(activity, 2)
            offerListAdapter = OffersListAdapter(object : OffersListAdapter.onItemClickListener {

                override fun itemClick(position: Int, data: BusinessMarketingListData) {
                    val builder: AlertDialog.Builder = AlertDialog.Builder(activity)
                    val dialogView =
                        LayoutInflater.from(activity).inflate(R.layout.dialog_offer, null)
                    builder.setView(dialogView)
                    val alertDialog = builder.create()
                    alertDialog.setCancelable(true)
                    val txtShow = dialogView.findViewById<TextView>(R.id.txt_show)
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
                        txt_percentoff.text = "Win "+data.title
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


            })
            binding.offersListRV.adapter = offerListAdapter
        }

//        binding.header.ivBack.setOnClickListener {
//            onItemClick.onBackClick()
//        }

    }

    public interface onItemClickListener {
        fun onBackClick()
    }


}
package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.adapters.RecentSearchTagAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.FragmentSearchBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.viewmodel.FeauturedBusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.LoginViewModel
import com.bitcot.chamberofcommerce.views.BusinessDetailActivity
import com.bitcot.chamberofcommerce.views.FavouritesListActivity
import com.bitcot.chamberofcommerce.views.SearchRecentActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

class SearchFragment : MyBaseFragment(R.layout.fragment_search) {

    var filterSortByName: String = ""
    var filterByCategories: String = ""
    var isLoading = false  // Add this variable to your class

    private val binding by viewBinding(FragmentSearchBinding::bind)
    val viewModel: LoginViewModel by lazy {
        ViewModelProvider(this).get(LoginViewModel::class.java)
    }

    val businessListingViewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    val feauturedListingViewModel: FeauturedBusinessViewModel by lazy {
        ViewModelProvider(this).get(FeauturedBusinessViewModel::class.java)
    }

    var businessdetail: ArrayList<Listing> = ArrayList()
    var adapter: RecentSearchAdapter? = null
    var businessListAdapter: RecentSearchTagAdapter? = null

    private var businessList: ArrayList<Listing>? = ArrayList()
    private var page: Int = 1

    private var loading = true
    private var pastVisibleItems = 0
    private var visibleItemCount = 0
    private var totalItemCountApi: kotlin.Int = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()
        setUpLoader(businessListingViewModel)
        //  setUpLoader(viewModel)
        /* val authToken = SharedPrefManager.getInstance(requireActivity())
             .getPreferenceDefNull(KBConstants.AUTH_TOKEN)
         Log.i(TAG,"Old token..."+authToken)
         val obj = JSONObject()
         obj.put("token",authToken)
         val gsonParser = JsonParser()
         val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
         viewModel.generateToken(gsonObject)*/
        //setUpLoader(feauturedListingViewModel)

        binding.searchIV.setOnClickListener {
            val query = binding.searchView.text.toString()
            performSearch(query)
        }
    }


    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
/*
        if(it.equals("unauthorized access")){
            SharedPrefManager.getInstance(requireActivity()).clearPreference()
            requireActivity().finishAffinity()
            val intent = Intent(activity, SignInActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
*/
    }

    override fun initObservers() {
        businessListingViewModel.businessListingLiveData.observe(this) {
            if (it != null) {
                //businessList = it
                businessList?.addAll(it)
                businessListAdapter?.updateBusinessList(businessList!!)
               // isLoading = true
                //businessListAdapter!!.setLoaded()
            }
        }
        businessListingViewModel.totalCount.observe(this) {
            if (it != null) {
                //businessList = it
                totalItemCountApi = it
            }
        }

        feauturedListingViewModel.featuredListingLiveData.observe(this) {
            if (it != null) {
                businessdetail = it
                adapter!!.updateBusinessList(businessdetail)
            }
        }
        viewModel.getUserLiveData.observe(this, {
            if (it != null) {
                Log.i(TAG, "token.." + it.access_token)
                SharedPrefManager.getInstance(requireActivity())
                    .setPreference(KBConstants.AUTH_TOKEN, it.access_token)
            }
        })

    }

    fun iniViews() {
        feauturedListingViewModel.viewfeautured("1")
        businessListingViewModel.getBusinessListing(filterSortByName, filterByCategories, "0", 100)
        binding.filterIcon.setOnClickListener {
            val intent = Intent(activity, SearchRecentActivity::class.java)
            startActivity(intent)
        }

        binding.searchView.setOnClickListener {
            val intent = Intent(activity, SearchRecentActivity::class.java)
            startActivity(intent)
        }


        adapter = RecentSearchAdapter(requireContext(), businessdetail)
        businessListAdapter = RecentSearchTagAdapter(requireContext(), businessdetail)

        val featuredLayoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recentSearchRV.layoutManager = featuredLayoutManager
        binding.recentSearchRV.adapter = adapter

/*
        binding.recentSearchRV.addOnScrollListener(object :
            RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                val lastVisibleItemPosition = featuredLayoutManager.findLastVisibleItemPosition()
                if (lastVisibleItemPosition == (businessdetail?.size?.minus(1) ?: 0)) {
                    page += 1
                    val offset = (page - 1) * 20
                    feauturedListingViewModel.viewfeautured("1")
                }
            }
        })
*/

        // binding.basedRecentSearchTagRV.adapter = businessListAdapter
        val layoutManager = GridLayoutManager(activity, 2, GridLayoutManager.VERTICAL, false)
/*
        layoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return if (businessListAdapter!!.getItemViewType(position) == businessListAdapter!!.LOADING) {
                    2 // span for loading item, adjust as needed
                } else {
                    1 // span for regular items
                }
            }
        }
*/
        binding.basedRecentSearchTagRV.layoutManager = layoutManager
        binding.basedRecentSearchTagRV.adapter = businessListAdapter
    //    binding.basedRecentSearchTagRV.isNestedScrollingEnabled = false

/*
        binding.basedRecentSearchTagRV.addOnScrollListener(object :
            RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()
*/
/*
                if (lastVisibleItemPosition == (businessList?.size?.minus(1) ?: 0)) {
                    page += 1
                    val offset = (page - 1) * 20
                    businessListingViewModel.getBusinessListing(
                        filterSortByName,
                        filterByCategories,
                        "0",
                        500
                    )
                }
*//*

            }

            */
/*override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                Log.d(TAG, "onScrollStateChanged: 1 :: dy :: $dy")
                if (dy > 0) {
                    visibleItemCount = layoutManager.childCount
                    totalItemCount = layoutManager.itemCount
                    pastVisibleItems = layoutManager.findFirstVisibleItemPosition()
                    Log.d(TAG, "onScrollStateChanged: 2 :: visibleItemCount :: $visibleItemCount :: firstVisibleItemPosition :: $pastVisibleItems :: totalItemCount :: $totalItemCount")
                    if (!loading) {
                        if ((visibleItemCount + pastVisibleItems) >= totalItemCount) {
                            businessListingViewModel.getBusinessListing(filterSortByName, filterByCategories, "0", 0)
                            loading = true
                        }
                    }
                }
            }*//*

        })
*/

        feauturedListingViewModel.viewfeautured("1")
//        businessListingViewModel.getBusinessListing(filterSortByName, filterByCategories, "0")


        businessListAdapter?.onConnected =
            { position, id, userId, qr, name ->
                val intent = Intent(activity, BusinessDetailActivity::class.java)
                intent.putExtra("_id", id)
                intent.putExtra("userid", userId)
                intent.putExtra("qr_code", qr)
                intent.putExtra("name", name)
                startActivity(intent)
            }
        adapter?.onConnected =
            { position, id, userId, qr, name ->
                val intent = Intent(activity, BusinessDetailActivity::class.java)
                intent.putExtra("_id", id)
                intent.putExtra("userid", userId)
                intent.putExtra("qr_code", qr)
                intent.putExtra("name", name)
                Log.d(TAG, "businessdetailid: ${id}")
                startActivity(intent)
            }
        adapter?.onImage =
            { position, name, qr ->
                showPopup(requireContext(), name, qr)
            }

        businessListAdapter?.onImage =
            { position, name, qr ->
                showPopup(requireContext(), name, qr)
            }

        if (activity?.let
            {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
            } == true
        ) {
            binding.companyIV.ivFav.visibility = View.VISIBLE
            binding.companyIV.ivFav.setImageResource(R.drawable.baseline_detail_two_favorite_24)

        } else {
            binding.companyIV.ivFav.visibility = View.VISIBLE
            binding.companyIV.ivFav.setImageResource(R.drawable.baseline_detail_favorite_24)

        }
        binding.companyIV.ivFav.setOnClickListener()
        {
            if (activity?.let {
                    SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
                } == true) {
                val intent = Intent(activity, FavouritesListActivity::class.java)
                startActivity(intent)
            } else {
                showFavouriteListDialog(requireContext())
            }
        }
    }

    private fun performSearch(query: String) {

    }

    fun showPopup(context: Context, businessName: String, qrImageUrl: String) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val businessNameTextView: TextView = popupView.findViewById(R.id.bussinessNameTV)
        val imageView_qrcode: ImageView = popupView.findViewById(R.id.imageView_qrcode)
        val btnDownload: Button = popupView.findViewById(R.id.tv_referral)

        businessNameTextView.text = businessName

        // Load QR image using Coil library
        imageView_qrcode.load(qrImageUrl)

        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        val alertDialog = alertDialogBuilder.create()

        btnDownload.setOnClickListener {
            // Download and save the image to the gallery
            saveImageToGallery(context, imageView_qrcode.drawable.toBitmap(), "qr_image")
            Toast.makeText(context, "QR Image downloaded and saved to gallery", Toast.LENGTH_SHORT)
                .show()
            alertDialog.dismiss()
        }
        alertDialog.show()
    }

    private fun saveImageToGallery(context: Context, bitmap: Bitmap, title: String) {
        GlobalScope.launch(Dispatchers.IO) {
            // Save image to external storage
            val wrapper = ContextWrapper(context)
            val directory = wrapper.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
            val file = File(directory, "$title.jpg")

            try {
                val stream: OutputStream = FileOutputStream(file)
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)
                stream.flush()
                stream.close()

                // Trigger MediaScanner to add the file to the media database
                MediaStore.Images.Media.insertImage(
                    context.contentResolver,
                    file.absolutePath,
                    title,
                    "Image saved from ImageView"
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onResume() {

        super.onResume()
    }

    override fun onStart() {
        Log.d(TAG, "onStart: ")
        super.onStart()
    }

    private fun showFavouriteListDialog(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_favouritelist, null)
        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val btnCancel = popupView.findViewById<Button>(R.id.btn_cancel)
        val btnLogin = popupView.findViewById<Button>(R.id.btn_login)
        val alertDialog = alertDialogBuilder.create()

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